from pymongo import MongoClient

MONGO_URI = "mongodb://localhost:27017"
client = MongoClient(MONGO_URI)
db = client["cs446"]

user_collection = db["users"]
workout_collection = db["workouts"]
user_workouts = db["user_workouts"]
user_kpis_collection = db["user_kpis"]
workout_types_collection = db["workout_types"]
requests_collection = db["requests"]
friends_collection = db["friends"]
workout_template_collection = db["workout_templates"]
user_workout_templates = db["user_workout_templates"]
user_settings_collection = db["user_settings"]
exercise_collection = db["exercises"]
user_exercises = db["user_exercises"]

