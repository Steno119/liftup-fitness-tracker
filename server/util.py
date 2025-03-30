import jwt
from datetime import datetime, timedelta
from db_collections import *
from flask import Blueprint, Flask, jsonify, request, current_app
from bson.objectid import ObjectId
from functools import wraps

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
            decoded_token = jwt.decode(token, current_app.config["SECRET_KEY"], algorithms=["HS256"])
            username = decoded_token["user"]
            request.username = username
        except jwt.ExpiredSignatureError:
            return jsonify({"error": "Token has expired", "expired": True}), 401
        except jwt.InvalidTokenError:
            return jsonify({"error": "Token is invalid"}), 401
        except Exception as e:
            return jsonify({"error": f"An error occurred: {str(e)}"})

        return func(*args, **kwargs)

    return decorated

def generateToken(username):
    expiration_time = datetime.utcnow() + timedelta(hours=10)
    payload = {
        "user": username,
        "exp": expiration_time
    }
    token = jwt.encode(payload, current_app.config["SECRET_KEY"], algorithm = "HS256")
    return token

def generateUsername():
    lastid = user_collection.count_documents({}) + 1
    username = "user" + str(lastid)
    return username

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

def get_all_user_workout_templates_internal(user, sort=True):
    user_workout_doc = user_workout_templates.find_one({"user":user})
    if not user_workout_doc:
        return False

    workout_ids = user_workout_doc["workout_ids"]
    workouts = []
    for id in workout_ids:
        workout = workout_template_collection.find_one({"_id":ObjectId(id)})
        if workout is not None:
            workout["_id"] = str(workout["_id"])
            workouts.append(workout)
    if sort:
        workouts = sort_workout_list(workouts)
    return workouts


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
