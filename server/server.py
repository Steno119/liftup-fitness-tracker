from flask import Flask, jsonify, request
from pymongo import MongoClient
from bson.objectid import ObjectId
from bson import json_util
from datetime import datetime, timedelta
from dotenv import load_dotenv
from functools import wraps
import jwt
import os
from db_collections import *
from routes.auth import extract_username, generateToken
from routes.login import login_bp
from routes.auth import auth_bp
from routes.workouts import workout_bp
from routes.settings import settings_bp
from routes.community import community_bp

from util import *


load_dotenv()

app = Flask(__name__)
SECRET_KEY = os.getenv("SECRET_KEY")
if not SECRET_KEY:
    raise ValueError(
        "Missing SECRET_KEY! Please ensure SECRET_KEY is available as an environment variable"
    )
app.config['SECRET_KEY'] = SECRET_KEY

app.register_blueprint(login_bp)
app.register_blueprint(auth_bp)
app.register_blueprint(workout_bp)
app.register_blueprint(settings_bp)
app.register_blueprint(community_bp)


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000, debug=True)