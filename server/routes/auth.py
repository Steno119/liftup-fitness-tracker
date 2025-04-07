from datetime import datetime, timedelta
from dotenv import load_dotenv
from functools import wraps
import jwt
from flask import Blueprint, Flask, jsonify, request, current_app
from bson.objectid import ObjectId
from db_collections import *


auth_bp = Blueprint("auth", __name__)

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

@auth_bp.route("/auth", methods=["GET"])
@extract_username
def auth():
    username = request.username
    return jsonify({"authenticated": True if username else False})


def generateUsername():
    lastid = user_collection.count_documents({}) + 1
    username = "user" + str(lastid)
    return username