from flask import Flask, jsonify, request
from pymongo import MongoClient
from bson.objectid import ObjectId
from bson import json_util
from dotenv import load_dotenv
import os
from db_collections import *
from routes.login import login_bp
from routes.auth import auth_bp
from routes.workouts import workout_bp
from routes.settings import settings_bp
from routes.community import community_bp
from routes.exercises import exercise_bp

from util import *


load_dotenv()

app = Flask(__name__)
SECRET_KEY = os.getenv("SECRET_KEY")
if not SECRET_KEY:
    raise ValueError(
        "Missing SECRET_KEY! Please ensure SECRET_KEY is available as an environment variable"
    )
app.config['SECRET_KEY'] = SECRET_KEY

blueprints = [login_bp, auth_bp, workout_bp, settings_bp, community_bp, exercise_bp]

for blueprint in blueprints:
    app.register_blueprint(blueprint)

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000, debug=True)