from datetime import datetime, timedelta
from flask import Blueprint, Flask, jsonify, request, current_app
from db_collections import *
from routes.auth import extract_username
from util import *
from bson.objectid import ObjectId

workout_bp = Blueprint("workout", __name__)

@workout_bp.route("/add_workout", methods=["GET","POST"])
@extract_username
def add_workout():
    data = request.get_json()
    username = request.username
    data["user"] = username
    workout_doc = workout_collection.insert_one(data)
    user_workout_doc = user_workouts.find_one({"user":username})

    if user_workout_doc:
        user_workouts.update_one({"user": username}, {"$push":{"workout_ids": workout_doc.inserted_id}})
    else:
        user_workouts.insert_one({"user":username, "workout_ids":[workout_doc.inserted_id]})
    tabulate_kpis(username)
    return jsonify({"success": True, "_id": str(workout_doc.inserted_id)})

@workout_bp.route("/add_workout_template", methods=["GET","POST"])
@extract_username
def add_workout_template():
    data = request.get_json()
    workout_doc = workout_template_collection.insert_one(data)
    username = request.username
    user_workout_doc = user_workout_templates.find_one({"user":username})

    if user_workout_doc:
        user_workout_templates.update_one({"user": username}, {"$push":{"workout_ids": workout_doc.inserted_id}})
    else:
        user_workout_templates.insert_one({"user":username, "workout_ids":[workout_doc.inserted_id]})
    return jsonify({"success": True, "_id": str(workout_doc.inserted_id)})

@workout_bp.route("/get_user_workouts", methods=["GET","POST"])
@extract_username
def get_all_user_workouts():
    data = request.get_json()
    username = request.username
    workouts = get_all_user_workouts_internal(username)
    if workouts is False:
        return jsonify({"success": False})
    return jsonify({"success": True, "workouts": sort_workout_list(workouts)})

@workout_bp.route("/get_next_user_workout", methods=["GET","POST"])
@extract_username
def get_next_user_workout():
    data = request.get_json()
    username = request.username
    workouts = get_all_user_workouts_internal(username)
    if not workouts:
        return jsonify({"success": False})

    req_year_month = data["yearMonth"]
    req_day = data["day"]
    req_start_time = parse_time(data["startTime"])

    req_time_string = req_year_month + str(req_day) + str(req_start_time)

    sorted_workouts = sort_workout_list(workouts)
    for workout in sorted_workouts:
        year_month = workout["yearMonth"]
        day = workout["workout"]["day"]
        start_time = parse_workout_time(workout)
        time_string = year_month + str(day) + str(start_time)
        if (time_string >= req_time_string):
            return jsonify({"success": True, "workout": workout})
    
    return jsonify({"success": False})

@workout_bp.route("/get_user_workout_templates", methods=["GET","POST"])
@extract_username
def get_user_workout_templates():
    data = request.get_json()
    username = request.username
    workouts = get_all_user_workout_templates_internal(username)
    if workouts is False:
        return jsonify({"success": True, "workouts":[]})
    return jsonify({"success": True, "workouts": workouts})


@workout_bp.route("/get_workout_by_id", methods=["GET","POST"])
@extract_username
def get_workout_by_id():
    data = request.get_json()
    user = request.username
    _id = data.get("_id")
    try:
        workout_doc = workout_collection.find_one({"_id":ObjectId(_id)})
        if not workout_doc:
            print("no workout found")
            return jsonify({"success": False })
    except:
        print("id format error")
        return jsonify({"success": False})
    workout_doc["_id"] = str(workout_doc["_id"])
    if workout_doc["user"] == user or workout_doc["workout"]["isPublic"]:
        return jsonify({"success": True, "workout": workout_doc})
    else:
        return jsonify({"success": False, "workout": {}})


@workout_bp.route("/delete_workout_by_id", methods=["GET","POST"])
@extract_username
def delete_workout_by_id():
    data = request.get_json()
    _id = data["_id"]
    username = request.username
    try:
        result = workout_collection.delete_one({"_id": ObjectId(_id)})
        user_workout = user_workouts.find_one({"user":username})
        workout_list = user_workout["workout_ids"]
        workout_list.remove(ObjectId(_id))
        updated_doc = user_workouts.update_one({"user": username}, {"$set": {"workout_ids": workout_list}})
        
    except:
        return jsonify({"success": False})
    
    return jsonify({"success": True})


@workout_bp.route("/get_workout_template_by_id", methods=["GET","POST"])
def get_workout_template_by_id():
    data = request.get_json()
    _id = data.get("_id")
    workout_doc = workout_template_collection.find_one({"_id":ObjectId(_id)})
    if not workout_doc:
        print("no workout found")
        return jsonify({"success": False })
    workout_doc["_id"] = str(workout_doc["_id"])

    return jsonify({"success": True, "workout": workout_doc})

@workout_bp.route("/delete_workout_template_by_id", methods=["GET","POST"])
@extract_username
def delete_workout_template_by_id():
    username = request.username
    data = request.get_json()
    _id = data["_id"]
    
    try:
        result = workout_template_collection.delete_one({"_id": ObjectId(_id)})
        user_workout_template = user_workout_templates.find_one({"user":username})
        workout_template_list = user_workout_template["workout_ids"]
        workout_template_list.remove(ObjectId(_id))
        updated_doc = user_workout_templates.update_one({"user": username}, {"$set": {"workout_ids": workout_template_list}})
    except:
        return jsonify({"success": False})

    return jsonify({"success": True})


@workout_bp.route("/get_workout_by_month", methods=["GET","POST"])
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

@workout_bp.route("/update_workout_by_id", methods=["GET","POST"])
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

@workout_bp.route("/update_workout_template_by_id", methods=["GET","POST"])
def update_workout_template_by_id():
    data = request.get_json()
    _id = data.get("_id")
    payload = data
    del data["_id"]
    try:
        update = workout_template_collection.update_one({"_id": ObjectId(_id)}, {"$set": payload})
    except:
        return jsonify({"success": False})

    return jsonify({"success": True if update else False})

@workout_bp.route("/create_workout_plan", methods=["GET","POST"])
@extract_username
def create_workout_plan():
    username = request.username
    data = request.get_json()
    user = data.get("user")
    workout_ids = data.get("workout_ids")
    title = data.get("title")

    doc = workout_plan_collection.insert_one({"title":title, "user":user, "workout_ids":workout_ids})
    return jsonify({"success": True if doc else False, "_id": str(doc.inserted_id)})


@workout_bp.route("/get_workout_plan", methods=["GET","POST"])
@extract_username
def get_workout_plan():
    username = request.username
    data = request.get_json()
    plan_id = data["_id"]

    workout_plan_doc = workout_plan_collection.find_one({"_id": ObjectId(plan_id)})
    if not workout_plan_doc:
        return jsonify({"success": False, "workout_plan":{}})
    workouts = []
    for workout_id in workout_plan_doc["workout_ids"]:
        workout = workout_collection.find_one({"_id": ObjectId(workout_id)})
        workout_doc["_id"] = str(workout_doc.inserted_id)
        workouts.append(workout)
    workout_plan_doc["_id"] = str(workout_plan_doc.inserted_id)
    workout_plan_doc["workouts"] = workouts

    return jsonify({"success": True, "workout_plan":workout_plan_doc})

@workout_bp.route("/get_all_user_workout_plans", methods=["GET","POST"])
@extract_username
def get_all_user_workout_plans():
    username = request.username
    data = request.get_json()

    workout_plans = workout_plan_collection.find({"user": username})
    if not workout_plans:
        return jsonify({"success": False, "workout_plans":[]})
    workout_plan_list = []
    for workout_plan in workout_plans:
        workout_plan["_id"] = str(workout_plan["_id"])
        workout_plan_list.append(workout_plan)

    return jsonify({"success": True, "workout_plans":workout_plan_list})
