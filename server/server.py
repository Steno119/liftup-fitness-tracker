from flask import Flask, jsonify, request
from pymongo import MongoClient

app = Flask(__name__)

MONGO_URI = "mongodb://localhost:27017"
client = MongoClient(MONGO_URI)
db = client["cs446"]
user_collection = db["users"]

@app.route("/login", methods= ["GET","POST"])
def login():
    # if request.content_type == "application/json":
    data = request.get_json()
    # else: 
    #     data = request.form
    
    username = data.get("username")
    password = data.get("password")

    user_account = user_collection.find_one({"username":username, "password":password})

    return jsonify({"success": True if user_account else False})

@app.route("/add_user", methods= ["GET","POST"])
def add_user():
    data = request.get_json()
    
    username = data.get("username")
    password = data.get("password")

    user_account = user_collection.find_one({"username":username})
    if user_account:
        return jsonify({"success": False})
    
    user_account = user_collection.insert_one({"username":username, "password":password})

    return jsonify({"success": True if user_account else False})


@app.route("/test", methods=["GET"])
def test():
    return jsonify({"success": True})

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000, debug=True)
