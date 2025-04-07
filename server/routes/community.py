from datetime import datetime, timedelta
from flask import Blueprint, Flask, jsonify, request, current_app
from db_collections import *
from routes.auth import extract_username
from util import *
from bson.objectid import ObjectId


community_bp = Blueprint("community", __name__)


@community_bp.route("/get_friend_workouts", methods=["GET","POST"])
def get_friend_workouts():
    data = request.get_json()
    username = data["user"]
    workouts = get_all_user_workouts_internal(username, require_public=True)
    if workouts is False:
        return jsonify({"success": True, "workouts":[]})
    return jsonify({"success": True, "workouts": workouts})


@community_bp.route("/get_user_kpis", methods=["GET","POST"])
@extract_username
def get_user_kpis():
    username = request.username
    user_kpi_doc = user_kpis_collection.find_one({"username":username})

    if not user_kpi_doc:
        return jsonify({"success": False })

    return jsonify({"success": True, "kpis": user_kpi_doc["kpis"]})


@community_bp.route("/find_user", methods=["GET","POST"])
def get_user():
    data = request.get_json()
    user = data["user"]    
    user = user_collection.find_one({"username":user})
    if user:
        del user["password"]
        user["_id"] = str(user["_id"])
        return jsonify({"success": True, "user":user})
    else:
        return jsonify({"success": False, "user":{}})
    

@community_bp.route("/find_users", methods=["GET","POST"])
def get_users():
    data = request.get_json()
    prefix = data.get("prefix")
    matching_users = user_collection.find({"username": {"$regex": f"^{prefix}", "$options": "i"}})
    usernames = [document["username"] for document in matching_users]
    # user = user_collection.find_one({"username":user})
    return jsonify({"users":usernames})


@community_bp.route("/check_friend_status", methods=["GET","POST"])
@extract_username
def check_friend_status():
    data = request.get_json()
    from_user = request.username
    to_user = data.get("to_user")
    request_doc = requests_collection.find_one({"user": to_user})
    friend_doc = friends_collection.find_one({"user": from_user})
    is_requested = from_user in request_doc["requests"]
    is_friend = to_user in friend_doc["friends"]
    
    return jsonify({"is_requested":is_requested, "is_friend": is_friend})


@community_bp.route("/check_friend_status_list", methods=["GET","POST"])
@extract_username
def check_friend_status_list():
    data = request.get_json()
    from_user = request.username
    to_users = data.get("to_users")
    status = {}
    for to_user in to_users:
        request_doc = requests_collection.find_one({"user": to_user})
        to_request_doc = requests_collection.find_one({"user": from_user})
        friend_doc = friends_collection.find_one({"user": from_user})
        is_requested = from_user in request_doc["requests"]
        is_friend = to_user in friend_doc["friends"]
        has_requested = to_user in to_request_doc["requests"]
        status[to_user] = {"is_requested":is_requested, "is_friend": is_friend, "has_requested": has_requested}
    
    return jsonify({"status":status})


@community_bp.route("/send_request", methods=["GET","POST"])
@extract_username
def send_request():
    data = request.get_json()
    from_user = request.username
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


@community_bp.route("/get_friend_requests", methods=["GET","POST"])
@extract_username
def get_friend_requests():
    data = request.get_json()
    user = request.username
    request_doc = requests_collection.find_one({"user": user})
    if request_doc:
        return jsonify({"success": True, "requests": request_doc["requests"]})

    return jsonify({"success": False})


@community_bp.route("/get_friends", methods=["GET","POST"])
@extract_username
def get_friends():
    data = request.get_json()
    user = request.username
    friend_doc = friends_collection.find_one({"user": user})
    if friend_doc:
        return jsonify({"success": True, "friends": friend_doc["friends"]})
    return jsonify({"success": False})


@community_bp.route("/accept_request", methods=["GET","POST"])
@extract_username
def accept_request():
    data = request.get_json()
    from_user = request.username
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


@community_bp.route("/decline_request", methods=["GET","POST"])
@extract_username
def decline_request():
    data = request.get_json()
    from_user = request.username
    to_user = data.get("to_user")
    request_doc = requests_collection.find_one({"user": from_user})
    if to_user in request_doc["requests"]:
        new_request_list = request_doc["requests"]
        new_request_list.remove(to_user)
        update = requests_collection.update_one({"user": from_user}, {"$set": {"requests": new_request_list}})
        if update:
            return jsonify({"success": True})
    return jsonify({"success": False})


@community_bp.route("/remove_request", methods=["GET","POST"])
@extract_username
def remove_request():
    data = request.get_json()
    from_user = request.username
    to_user = data.get("to_user")
    request_doc = requests_collection.find_one({"user": to_user})
    if from_user in request_doc["requests"]:
        new_request_list = request_doc["requests"]
        new_request_list.remove(from_user)
        update = requests_collection.update_one({"user": to_user}, {"$set": {"requests": new_request_list}})
        if update:
            return jsonify({"success": True})
    return jsonify({"success": False})

@community_bp.route("/remove_friend", methods=["GET","POST"])
@extract_username
def remove_friend():
    data = request.get_json()
    from_user = request.username
    to_user = data.get("to_user")
    from_user_doc= friends_collection.find_one({"user": from_user})
    from_user_friends = from_user_doc["friends"]
    from_user_friends.remove(to_user)
    update1 = friends_collection.update_one({"user": from_user}, {"$set": {"friends": from_user_friends}})

    to_user_doc = friends_collection.find_one({"user": to_user})
    to_user_friends = to_user_doc["friends"]
    to_user_friends.remove(from_user)
    update2 = friends_collection.update_one({"user": to_user}, {"$set": {"friends": to_user_friends}})
    
    return jsonify({"success":True if update1 and update2 else False})


@community_bp.route("/get_feed", methods=["GET","POST"])
@extract_username
def get_feed():
    username = request.username
    data = request.get_json()
    user = username
    start_idx = data.get("startIdx")
    end_idx = data.get("endIdx")

    friend_doc = friends_collection.find_one({"user": user})
    workouts = []
    print(friend_doc["friends"])
    for friend in friend_doc["friends"]:
        print(friend)
        friend_workout = get_all_user_workouts_internal(friend, sort=False, require_public = True)
        if friend_workout is not False:
            workouts += get_all_user_workouts_internal(friend, sort=False, require_public=True)
    
    workouts = sort_workout_list(workouts)
    workouts.reverse()
    if start_idx >= len(workouts):
        start_idx = len(workouts)
        end_idx = len(workouts)
    elif end_idx > len(workouts):
        end_idx = len(workouts)

    return jsonify({"workouts": workouts[start_idx:end_idx]})


@community_bp.route("/get_friend_kpis", methods=["GET","POST"])
def get_friend_kpis():
    data = request.get_json()
    user = data["user"]
    
    user_privacy_doc = user_settings_collection.find_one({"username":user})
    if user_privacy_doc["kpi_public"]:
        user_kpi_doc = user_kpis_collection.find_one({"username":user})
        user_kpi_doc["_id"] = str(user_kpi_doc["_id"])
        return jsonify({"kpis":user_kpi_doc})
    return jsonify({})
