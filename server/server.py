from flask import Flask, jsonify, request
from pymongo import MongoClient
from bson.objectid import ObjectId
from bson import json_util
from datetime import datetime, timedelta
from dotenv import load_dotenv
from functools import wraps
import jwt
import os

load_dotenv()

app = Flask(__name__)
SECRET_KEY = os.getenv("SECRET_KEY")
if not SECRET_KEY:
    raise ValueError(
        "Missing SECRET_KEY! Please ensure SECRET_KEY is available as an environment variable"
    )
app.config['SECRET_KEY'] = SECRET_KEY

MONGO_URI = "mongodb://localhost:27017"
client = MongoClient(MONGO_URI)
db = client["cs446"]
user_collection = db["users"]
workout_collection = db["workouts"]
user_workouts = db["user_workouts"]
user_kpis_collection = db["user_kpis"]
workout_types_collection = db["workout_types"]
requests_collection = db["requests"]
friends_collection = db["friends"]

def extract_username(func):
    @wraps(func)
    def decorated(*args, **kwargs):
        # Format is assumed to be Authorization: Bearer TOKEN
        auth_header = request.headers.get("Authorization", None)
        if auth_header and auth_header.startswith("Bearer "):
            token = auth_header.split(" ")[1]
        else:
            token = None

        if not token:
            return jsonify({"error": "Token is missing"})

        try:
            decoded_token = jwt.decode(token, app.config["SECRET_KEY"], algorithms=["HS256"])
            username = decoded_token["user"]
            request.username = username
        except jwt.ExpiredSignatureError:
            return jsonify({"error": "Token has expired", "expired": True}), 401
        except jwt.InvalidTokenError:
            return jsonify({"error": "Token is invalid"}), 401
        except Exception as e:
            return jsonify({"error": "An error occurred: {str(e)}"})

        return func(*args, **kwargs)

    return decorated

def generateToken(username):
    expiration_time = datetime.utcnow() + timedelta(hours=10)
    payload = {
        "user": username,
        "exp": expiration_time
    }
    token = jwt.encode(payload, app.config["SECRET_KEY"], algorithm = "HS256")
    return token

def generateUsername():
    lastid = user_collection.count_documents({}) + 1
    username = "user" + str(lastid)
    return username

@app.route("/login", methods= ["GET","POST"])
def login():
    data = request.get_json()

    username = data.get("username")
    password = data["password"]["password"]

    user_account = user_collection.find_one({"username":username})
    if not user_account:
        user = user_collection.find_one({"email":username})
        if user:
            username = user.get("username")

    if not isinstance(password, str):
        password = ''.join(password)
    user_account = user_collection.find_one({"username":username, "password":password})
    if not user_account:
        return jsonify({"token": None, "authenticated":False})

    token = generateToken(username)
    return jsonify({"token": token, "authenticated":True})

@app.route("/register", methods= ["GET","POST"])
def add_user():
    data = request.get_json()

    username = generateUsername()
    email = data.get("username")
    password = data["password"]["password"]
    if not isinstance(password, str):
        password = ''.join(password)
    user_account = user_collection.find_one({"username":username})
    if user_account:
        return jsonify({"token": None, "authenticated":False})

    token = generateToken(username)

    user_account = user_collection.insert_one({"email":email, "username":username, "password":password})

    user_kpi = user_kpis_collection.insert_one({"username":username, "kpi": {"kpiType1": "kpi1", "kpiType2": "kpi2","kpiType3": "kpi3","kpiType4": "kpi4"}})

    return jsonify({"token": token if user_account and user_kpi else None, "authenticated":True})

@app.route("/auth", methods=["GET"])
@extract_username
def auth():
    username = request.username
    return jsonify({"authenticated": True if username else False})

@app.route("/test", methods=["GET"])
def test():
    return jsonify({"success": True})


@app.route("/add_workout", methods=["GET","POST"])
@extract_username
def add_workout():
    data = request.get_json()
    workout_doc = workout_collection.insert_one(data)
    username = request.username
    user_workout_doc = user_workouts.find_one({"user":username})

    if user_workout_doc:
        user_workouts.update_one({"user": username}, {"$push":{"workout_ids": workout_doc.inserted_id}})
    else:
        user_workouts.insert_one({"user":username, "workout_ids":[workout_doc.inserted_id]})
    tabulate_kpis(username)
    return jsonify({"success": True, "_id": str(workout_doc.inserted_id)})

@app.route("/get_user_workouts", methods=["GET","POST"])
@extract_username
def get_all_user_workouts():
    data = request.get_json()
    username = data.get("user")
    workouts = get_all_user_workouts_internal(username)
    if workouts is False:
        return jsonify({"success": False})
    return jsonify({"success": True, "workouts": workouts})

def get_all_user_workouts_internal(user, sort=True):
    user_workout_doc = user_workouts.find_one({"user":user})
    if not user_workout_doc:
        return False

    workout_ids = user_workout_doc["workout_ids"]
    workouts = []
    for id in workout_ids:
        workout = workout_collection.find_one({"_id":ObjectId(id)})
        if workout is not None:
            workout["_id"] = str(workout["_id"])
            workouts.append(workout)
    if sort:
        workouts = sort_workout_list(workouts)
    return workouts

@app.route("/get_workout_by_id", methods=["GET","POST"])
def get_workout_by_id():
    data = request.get_json()
    _id = data.get("_id")
    workout_doc = workout_collection.find_one({"_id":ObjectId(_id)})
    if not workout_doc:
        print("no workout found")
        return jsonify({"success": False })
    workout_doc["_id"] = str(workout_doc["_id"])

    return jsonify({"success": True, "workout": workout_doc})

@app.route("/delete_workout_by_id", methods=["GET","POST"])
def delete_workout_by_id():
    data = request.get_json()
    _id = data["_id"]
    
    try:
        result = workout_collection.delete_one({"_id": ObjectId(_id)})
    except:
        return jsonify({"success": False})
    
    return jsonify({"success": True})


@app.route("/get_workout_by_month", methods=["GET","POST"])
@extract_username
def get_workout_by_month():
    data = request.get_json()
    user = request.username
    year_month_str = data.get("yearMonth")
    query = workout_collection.find({"user": user, "yearMonth": year_month_str})
    workouts = []
    for doc in query:
        doc["_id"] = str(doc["_id"])
        workouts.append(doc)
 
    sorted_workouts = sort_workout_list(workouts)
    return jsonify({"success": True, "workouts": sorted_workouts})

@app.route("/update_workout_by_id", methods=["GET","POST"])
def update_workout_by_id():
    data = request.get_json()
    _id = data.get("_id")
    payload = data
    del data["_id"]
    try:
        update = workout_collection.update_one({"_id": ObjectId(_id)}, {"$set": payload})
    except:
        return jsonify({"success": False})
    user = workout_collection.find_one({"_id": ObjectId(_id)})["user"]
    tabulate_kpis(user)

    return jsonify({"success": True if update else False})

@app.route("/get_user_kpis", methods=["GET","POST"])
@extract_username
def get_user_kpis():
    username = request.username
    user_kpi_doc = user_kpis_collection.find_one({"username":username})

    if not user_kpi_doc:
        return jsonify({"success": False })

    return jsonify({"success": True, "kpis": user_kpi_doc["kpis"]})


@app.route("/get_workout_types", methods=["GET","POST"])
def get_workout_types():
    data = request.get_json()
    types_doc = workout_types_collection.find_one({})
    del types_doc["_id"]
    return jsonify(types_doc)

@app.route("/add_workout_type", methods=["GET","POST"])
def add_workout_type():
    data = request.get_json()
    name = data.get("title")
    metrics = data.get("metrics")

    types_doc = workout_types_collection.find_one({})
    _id = types_doc["_id"]
    exercises = types_doc["workout_types"]
    if name not in [(key.lower() for key in list(exercises.keys()))]:
        exercises[name] = {"metrics": metrics}
    update = workout_types_collection.update_one({"_id": ObjectId(_id)}, {"$set": {"workout_types": exercises}})
    types_doc = workout_types_collection.find_one({})
    del types_doc["_id"]
    return jsonify(types_doc)

@app.route("/find_user", methods=["GET","POST"])
def get_user():
    data = request.get_json()
    user = data.get("user")
    
    user = user_collection.find_one({"username":user})
    if user:
        del user["password"]
        user["_id"] = str(user["_id"])
        return jsonify({"success": True, "user":user})
    else:
        return jsonify({"success": False, "user":{}})

@app.route("/find_users", methods=["GET","POST"])
def get_users():
    data = request.get_json()
    prefix = data.get("prefix")
    matching_users = user_collection.find({"username": {"$regex": f"^{prefix}", "$options": "i"}})
    usernames = [document["username"] for document in matching_users]
    # user = user_collection.find_one({"username":user})
    return jsonify({"users":usernames})


@app.route("/check_friend_status", methods=["GET","POST"])
@extract_username
def check_friend_status():
    data = request.get_json()
    from_user = data.get("from_user")
    to_user = data.get("to_user")
    request_doc = requests_collection.find_one({"user": to_user})
    friend_doc = friends_collection.find_one({"user": from_user})
    is_requested = from_user in request_doc["requests"]
    is_friend = to_user in friend_doc["friends"]
    
    return jsonify({"is_requested":is_requested, "is_friend": is_friend})


@app.route("/check_friend_status_list", methods=["GET","POST"])
@extract_username
def check_friend_status_list():
    data = request.get_json()
    from_user = data.get("from_user")
    to_users = data.get("to_users")
    status = {}
    for to_user in to_users:
        request_doc = requests_collection.find_one({"user": to_user})
        friend_doc = friends_collection.find_one({"user": from_user})
        is_requested = from_user in request_doc["requests"]
        is_friend = to_user in friend_doc["friends"]
        status[to_user] = {"is_requested":is_requested, "is_friend": is_friend}
    
    return jsonify({"status":status})

@app.route("/send_request", methods=["GET","POST"])
@extract_username
def send_request():
    data = request.get_json()
    from_user = data.get("from_user")
    to_user = data.get("to_user")
    to_request_doc = requests_collection.find_one({"user": to_user})
    from_request_doc = requests_collection.find_one({"user": from_user})

    if from_user not in to_request_doc["requests"] and to_user not in from_request_doc["requests"]:
        new_request_list = to_request_doc["requests"]
        new_request_list.append(from_user)
        update = requests_collection.update_one({"user": to_user}, {"$set": {"requests": new_request_list}})
        if update:
            return jsonify({"success": True})
    return jsonify({"success": False})


@app.route("/get_friend_requests", methods=["GET","POST"])
@extract_username
def get_friend_requests():
    data = request.get_json()
    user = data.get("user")
    request_doc = requests_collection.find_one({"user": user})
    if request_doc:
        return jsonify({"success": True, "requests": request_doc["requests"]})

    return jsonify({"success": False})

@app.route("/get_friends", methods=["GET","POST"])
@extract_username
def get_friends():
    data = request.get_json()
    user = data.get("user")
    friend_doc = friends_collection.find_one({"user": user})
    if friend_doc:
        return jsonify({"success": True, "friends": friend_doc["friends"]})
    return jsonify({"success": False})


@app.route("/accept_request", methods=["GET","POST"])
@extract_username
def accept_request():
    data = request.get_json()
    from_user = data.get("from_user")
    to_user = data.get("to_user")
    request_doc = requests_collection.find_one({"user": from_user})
    from_friend_doc = friends_collection.find_one({"user": from_user})
    to_friend_doc = friends_collection.find_one({"user": to_user})
    if from_user not in to_friend_doc["friends"] and to_user in request_doc["requests"]:
        new_request_list = request_doc["requests"]
        new_request_list.remove(to_user)
        update = requests_collection.update_one({"user": from_user}, {"$set": {"requests": new_request_list}})
        new_from_list = from_friend_doc["friends"]
        new_from_list.append(to_user)
        update1 = friends_collection.update_one({"user": from_user}, {"$set": {"friends": new_from_list}})
        new_to_list = to_friend_doc["friends"]
        new_to_list.append(from_user)
        update2 = friends_collection.update_one({"user": to_user}, {"$set": {"friends": new_to_list}})
        if update and update1 and update2:
            return jsonify({"success": True})
    return jsonify({"success": False})

@app.route("/decline_request", methods=["GET","POST"])
@extract_username
def decline_request():
    data = request.get_json()
    from_user = data.get("from_user")
    to_user = data.get("to_user")
    request_doc = requests_collection.find_one({"user": from_user})
    if to_user in request_doc["requests"]:
        new_request_list = request_doc["requests"]
        new_request_list.remove(to_user)
        update = requests_collection.update_one({"user": from_user}, {"$set": {"requests": new_request_list}})
        if update:
            return jsonify({"success": True})
    return jsonify({"success": False})

@app.route("/remove_request", methods=["GET","POST"])
@extract_username
def remove_request():
    data = request.get_json()
    from_user = data.get("from_user")
    to_user = data.get("to_user")
    request_doc = requests_collection.find_one({"user": to_user})
    if from_user in request_doc["requests"]:
        new_request_list = request_doc["requests"]
        new_request_list.remove(from_user)
        update = requests_collection.update_one({"user": to_user}, {"$set": {"requests": new_request_list}})
        if update:
            return jsonify({"success": True})
    return jsonify({"success": False})

@app.route("/get_feed", methods=["GET","POST"])
@extract_username
def get_feed():
    username = request.username
    data = request.get_json()
    start_idx = data.get("startIdx")
    end_idx = data.get("endIdx")

    friend_doc = friends_collection.find_one({"user": username})
    workouts = []
    print(friend_doc["friends"])
    for friend in friend_doc["friends"]:
        print(friend)
        friend_workout = get_all_user_workouts_internal(friend, sort=False)
        if friend_workout is not False:
            workouts += get_all_user_workouts_internal(friend, sort=False)
    
    workouts = sort_workout_list(workouts)
    workouts.reverse()
    if start_idx >= len(workouts):
        start_idx = len(workouts)
        end_idx = len(workouts)
    elif end_idx > len(workouts):
        end_idx = len(workouts)

    return jsonify({"workouts": workouts[start_idx:end_idx]})

@app.route("/save_profile", methods=["POST"])
@extract_username
def save_profile():
    username = request.username
    data = request.get_json()
    new_name = data.get("name")
    new_email = data.get("email")
    new_username = data.get("username")

    orig_user_account = user_collection.find_one({"username": username})
    if not orig_user_account:
        return jsonify({"error": "User not found."})

    user_account = user_collection.find_one({"username": new_username})
    if user_account and user_account != orig_user_account:
        return jsonify({"error": "Username already exists!"})

    user_account = user_collection.find_one({"email": new_email})
    if user_account and user_account != orig_user_account:
        return jsonify({"error": "Email already registered to another user!"})

    update_result = user_collection.update_one(
        {"username": username},
        {"$set": {"username": new_username, "email": new_email, "name": new_name}}
    )

    if update_result.matched_count > 0:
        token = generateToken(new_username)
        return jsonify({"success": True, "token": token})
    else:
        return jsonify({"error": "User not updated successfully."})


def tabulate_kpis(user):
    kpi_doc = user_kpis_collection.find_one({"username": user})
    kpis = {}
    if not kpi_doc:
        doc = {"username": user, "kpis":kpis}
        user_kpis_collection.insert_one(doc)
    all_workouts_cursor = workout_collection.find({"user": user})
    all_workouts = []
    for workout in all_workouts_cursor:
        all_workouts.append(workout)
    kpis["total_workouts"] = len(all_workouts)
    all_exercises = []
    workouts_by_month = {}
    for workout in all_workouts:
        try:
            exercises = workout["workout"]["exercises"]
            for exercise in exercises:
                all_exercises.append(list(exercise.keys())[0])
            ym_string = workout["yearMonth"]
            if ym_string not in list(workouts_by_month.keys()):
                workouts_by_month[ym_string] = 1
            else:
                workouts_by_month[ym_string]+=1
        except:
            print("issue with keys")
            continue
    kpis["workouts_by_month"] = workouts_by_month

    if len(all_exercises) > 0:
        most_common = max(set(all_exercises), key=all_exercises.count)
        kpis["most_common"] = most_common

    update = user_kpis_collection.update_one({"username": user}, {"$set": {"kpis":kpis}})

    return True

def sort_workout_list(workout_list):
    month_list = []
    for workout in workout_list:
        if workout["yearMonth"] not in month_list:
            month_list.append(workout["yearMonth"])
    month_list = sorted(month_list)
    sorted_list = []
    print(month_list)
    # for month in month_list:
    for month in month_list:
        day_dict = {}
        appended = []
        for workout in workout_list:
            if workout["yearMonth"] == month:
                if workout["workout"]["day"] not in list(day_dict.keys()):
                    day_dict[workout["workout"]["day"]] = [workout]
                else:
                    day_dict[workout["workout"]["day"]].append(workout)
                appended.append(workout)
 
        for day in list(day_dict.keys()):
            day_list = day_dict[day]
            day_dict[day] = sorted(day_list, key=parse_workout_time, reverse=False)
        sorted_keys = sorted(list(day_dict.keys()))

        for key in sorted_keys:
            sorted_list = sorted_list + day_dict[key]
        for workout in appended:
            workout_list.remove(workout)

    return sorted_list
        
def parse_workout_time(workout, key = "startTime"):
    time = workout["workout"][key]
    offset = time.split(" ")[1]
    time_str = time.split(" ")[0]
    hours = int(time_str.split(":")[0])
    minutes = int(time_str.split(":")[1])
    time = hours * 100 + minutes
    if offset == "PM":
        time += 1200
    return time


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000, debug=True)
