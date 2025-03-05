from flask import Flask, jsonify, request
from pymongo import MongoClient
from bson.objectid import ObjectId
from bson import json_util

app = Flask(__name__)

MONGO_URI = "mongodb://localhost:27017"
client = MongoClient(MONGO_URI)
db = client["cs446"]
user_collection = db["users"]
workout_collection = db["workouts"]
user_workouts = db["user_workouts"]
user_kpis_collection = db["user_kpis"]
workout_types_collection = db["workout_types"]



@app.route("/login", methods= ["GET","POST"])
def login():
    data = request.get_json()
    
    username = data.get("username")
    password = data.get("password") 
    if not isinstance(password, str):
        password = ''.join(password)
    user_account = user_collection.find_one({"username":username, "password":password})
    return jsonify({"success": True if user_account else False})

@app.route("/register", methods= ["GET","POST"])
def add_user():
    data = request.get_json()
    
    username = data.get("username")
    password = data.get("password")
    if not isinstance(password, str):
        password = ''.join(password)
    user_account = user_collection.find_one({"username":username})
    if user_account:
        return jsonify({"success": False})
    
    user_account = user_collection.insert_one({"username":username, "password":password})

    user_kpi = user_kpis_collection.insert_one({"username":username, "kpi": {"kpiType1": "kpi1", "kpiType2": "kpi2","kpiType3": "kpi3","kpiType4": "kpi4"}})

    return jsonify({"success": True if user_account and user_kpi else False})


@app.route("/test", methods=["GET"])
def test():
    return jsonify({"success": True})


@app.route("/add_workout", methods=["GET","POST"])
def add_workout():
    data = request.get_json()
    workout_doc = workout_collection.insert_one(data)
    username = data.get("user")
    user_workout_doc = user_workouts.find_one({"user":username})
    
    if user_workout_doc:
        user_workouts.update_one({"user": username}, {"$push":{"workout_ids": workout_doc.inserted_id}})
    else:
        user_workouts.insert_one({"user":username, "workout_ids":[workout_doc.inserted_id]})
    tabulate_kpis(username)
    return jsonify({"success": True, "_id": str(workout_doc.inserted_id)})

@app.route("/get_user_workouts", methods=["GET","POST"])
def get_all_user_workouts():
    data = request.get_json()
    username = data.get("user")
    user_workout_doc = user_workouts.find_one({"user":username})
    
    if not user_workout_doc:
        return jsonify({"success": False })

    workout_ids = user_workout_doc["workout_ids"]
    workouts = []
    
    for id in workout_ids:
        workout = workout_collection.find_one({"_id":ObjectId(id)})
        if workout is not None:
            workout["_id"] = str(workout["_id"])
            workouts.append(workout)
        
    return jsonify({"success": True, "workouts": workouts})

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

@app.route("/get_workout_by_month", methods=["GET","POST"])
def get_workout_by_month():
    data = request.get_json()
    user = data.get("user")
    year_month_str = data.get("yearMonth")
    query = workout_collection.find({"user": user, "yearMonth": year_month_str})
    workouts = []
    for doc in query:
        doc["_id"] = str(doc["_id"])
        workouts.append(doc)
        
    return jsonify({"success": True, "workouts": workouts})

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
def get_user_kpis():
    data = request.get_json()
    username = data.get("username")
    user_kpi_doc = user_kpis_collection.find_one({"username":username}) 
    
    if not user_kpi_doc:
        return jsonify({"success": False })

    return json_util.dumps({"success": True, "kpis": user_kpi_doc["kpi"]})


@app.route("/get_workout_types", methods=["GET","POST"])
def get_workout_types():
    data = request.get_json()
    # exercise = data.get("exercise_data")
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

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000, debug=True)
