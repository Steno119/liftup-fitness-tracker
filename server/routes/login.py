from datetime import datetime, timedelta
from flask import Blueprint, Flask, jsonify, request, current_app
from db_collections import *
from routes.auth import generateToken, generateUsername
from bson.objectid import ObjectId



login_bp = Blueprint("login", __name__)


@login_bp.route("/login", methods= ["GET","POST"])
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

@login_bp.route("/register", methods= ["GET","POST"])
def add_user():
    data = request.get_json()

    username = generateUsername()
    email = data["username"]
    password = data["password"]["password"]
    if not isinstance(password, str):
        password = ''.join(password)
    user_account = user_collection.find_one({"username":username})
    if user_account:
        return jsonify({"token": None, "authenticated":False})

    token = generateToken(username)

    user_account = user_collection.insert_one({"username":username, "email": email, "password":password})
    
    user_settings = user_settings_collection.insert_one({"username":username, "public": True, "kpi_public":True})
    user_friends = friends_collection.insert_one({"user":username, "friends": []})
    user_requests = requests_collection.insert_one({"user":username, "requests": []})

    user_kpi = user_kpis_collection.insert_one({"username":username})

    return jsonify({"token": token if user_account and user_kpi else None, "authenticated":True})