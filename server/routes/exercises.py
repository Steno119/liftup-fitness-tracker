from datetime import datetime, timedelta
from flask import Blueprint, Flask, jsonify, request, current_app
from db_collections import *
from routes.auth import extract_username
from util import *
from bson.objectid import ObjectId

exercise_bp = Blueprint("exercise", __name__)


@exercise_bp.route("/add_exercise", methods=["GET","POST"])
@extract_username
def add_exercise():
    data = request.get_json()
    username = request.username
    data["user"] = username
    exercise_doc = exercise_collection.insert_one(data)
    user_exercise_doc = user_exercises.find_one({"user":username})

    if user_exercise_doc:
        user_exercises.update_one({"user": username}, {"$push":{"exercise_ids": exercise_doc.inserted_id}})
    else:
        user_exercises.insert_one({"user":username, "exercise_ids":[exercise_doc.inserted_id]})
    return jsonify({"success": True, "_id": str(exercise_doc.inserted_id)})


@exercise_bp.route("/get_user_exercises", methods=["GET","POST"])
@extract_username
def get_user_exercises():
    username = request.username
    exercises = get_all_user_exercises_internal(username)
    if exercises is False:
        return jsonify({"success": False})
    return jsonify({"success": True, "exercises": exercises})


@exercise_bp.route("/get_exercise_by_id", methods=["GET","POST"])
@extract_username
def get_exercise_by_id():
    data = request.get_json()
    user = request.username
    _id = data.get("_id")
    try:
        exercise_doc = exercise_collection.find_one({"_id":ObjectId(_id)})
        if not exercise_doc:
            print("no workout found")
            return jsonify({"success": False })
    except:
        print("id format error")
        return jsonify({"success": False})
    exercise_doc["_id"] = str(exercise_doc["_id"])

    return jsonify({"success": True, "exercise": exercise_doc})

@exercise_bp.route("/delete_exercise_by_id", methods=["GET","POST"])
@extract_username
def delete_exercise_by_id():
    data = request.get_json()
    _id = data["_id"]
    username = request.username
    try:
        result = exercise_collection.delete_one({"_id": ObjectId(_id)})
        user_exercise = user_exercises.find_one({"user":username})
        exercise_list = user_exercise["exercise_ids"]
        exercise_list.remove(ObjectId(_id))
        updated_doc = user_exercises.update_one({"user": username}, {"$set": {"exercise_ids": exercise_list}})
        
    except:
        return jsonify({"success": False})
    
    return jsonify({"success": True})


@exercise_bp.route("/update_exercise_by_id", methods=["GET","POST"])
def update_exercise_by_id():
    data = request.get_json()
    _id = data.get("_id")
    payload = data
    del data["_id"]
    try:
        update = exercise_collection.update_one({"_id": ObjectId(_id)}, {"$set": payload})
    except:
        return jsonify({"success": False})
    return jsonify({"success": True if update else False})
