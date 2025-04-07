from datetime import datetime, timedelta
from flask import Blueprint, Flask, jsonify, request, current_app
from db_collections import *
from routes.auth import extract_username, generateToken
from util import *
from bson.objectid import ObjectId


settings_bp = Blueprint("settings", __name__)


@settings_bp.route("/get_user_privacy", methods=["GET","POST"])
@extract_username
def get_user_privacy():
    username = request.username
    user_privacy = user_settings_collection.find_one({"username":username})
    public = user_privacy["public"]
    
    return jsonify({"public": public})
    
@settings_bp.route("/set_user_privacy", methods=["GET","POST"])
@extract_username
def set_user_privacy():
    data = request.get_json()
    username = request.username
    public = data["public"]
    updated_doc = user_settings_collection.update_one({"username": username}, {"$set": {"public": public}})
    
    return jsonify({"success": True})

@settings_bp.route("/get_kpi_privacy", methods=["GET","POST"])
@extract_username
def get_kpi_privacy():
    username = request.username
    user_privacy = user_settings_collection.find_one({"username":username})
    public = user_privacy["kpi_public"]
    
    return jsonify({"kpi_public": public})
    
@settings_bp.route("/set_kpi_privacy", methods=["GET","POST"])
@extract_username
def set_kpi_privacy():
    data = request.get_json()
    username = request.username
    public = data["public"]
    updated_doc = user_settings_collection.update_one({"username": username}, {"$set": {"kpi_public": public}})
    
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


@settings_bp.route("/get_user_profile", methods=["GET","POST"])
@extract_username
def get_user_profile():
    username = request.username
    
    user_doc = user_collection.find_one({"username":username})
    kpi_doc = user_kpis_collection.find_one({"username":username})
    setting_doc = user_settings_collection.find_one({"username":username})
    
    return_dict = {}
    user_doc["_id"] = str(user_doc["_id"])
    kpi_doc["_id"] = str(kpi_doc["_id"])
    setting_doc["_id"] = str(setting_doc["_id"])
    
    return_dict["user_info"] = user_doc
    return_dict["kpis"] = kpi_doc
    return_dict["settings"] = setting_doc
    
    return jsonify(return_dict)

@settings_bp.route("/save_profile", methods=["GET","POST"])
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
