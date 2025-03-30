from datetime import datetime, timedelta
from flask import Blueprint, Flask, jsonify, request, current_app
from bson.objectid import ObjectId
from util import extract_username


auth_bp = Blueprint("auth", __name__)

@auth_bp.route("/auth", methods=["GET"])
@extract_username
def auth():
    username = request.username
    return jsonify({"authenticated": True if username else False})
