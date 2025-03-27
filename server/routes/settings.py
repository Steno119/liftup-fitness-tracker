from datetime import datetime, timedelta
from flask import Blueprint, Flask, jsonify, request, current_app
from db_collections import *
from routes.auth import extract_username
from util import *
from bson.objectid import ObjectId


settings_bp = Blueprint("settings", __name__)


@settings_bp.route("/get_user_privacy", methods=["GET","POST"])
@extract_username
def get_user_privacy():
    data = request.get_json()
    username = request.username
    user_privacy = user_settings_collection.find_one({"user":username})
    public = user_privacy["public"]
    
    return jsonify({"public": True})
    
@settings_bp.route("/set_user_privacy", methods=["GET","POST"])
@extract_username
def set_user_privacy():
    data = request.get_json()
    username = request.username
    public = data["public"]
    updated_doc = user_settings_collection.update_one({"user": user}, {"$set": {"public": public}})
    
    return jsonify({"success": True})

@settings_bp.route("/get_workout_types", methods=["GET","POST"])
def get_workout_types():
    data = request.get_json()
    types_doc = workout_types_collection.find_one({})
    del types_doc["_id"]
    return jsonify(types_doc)

@settings_bp.route("/add_workout_type", methods=["GET","POST"])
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