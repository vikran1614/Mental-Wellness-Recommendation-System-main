from flask import Flask, request, jsonify, render_template
import joblib
import numpy as np
import os

app = Flask(__name__)

# Load ML model and label encoder
MODEL_PATH = "mental_health_model.pkl"
ENCODER_PATH = "label_encoder.pkl"

if os.path.exists(MODEL_PATH) and os.path.exists(ENCODER_PATH):
    try:
        model = joblib.load(MODEL_PATH)
        label_encoder = joblib.load(ENCODER_PATH)
        print("Model and encoder loaded successfully.")
    except Exception as e:
        print(f"Error loading model or encoder: {e}")
        model = None
        label_encoder = None
else:
    print("Model or encoder file not found.")
    model = None
    label_encoder = None

@app.route("/")
def index():
    return render_template("index.html")
@app.route("/home")
def home():
    return render_template("home.html")
@app.route("/recommendations")
def recommendations():
    return render_template("recommendations.html")

@app.route("/video")
def video():
    return render_template("video.html")

@app.route("/books")
def books():
    return render_template("books.html")

@app.route("/journal")
def journal():
    return render_template("journal.html")

@app.route("/games")
def games():
    return render_template("games.html")

@app.route("/aboutus")
def about():
    return render_template("aboutus.html")

@app.route("/submit", methods=["POST"])
def submit():
    if model is None or label_encoder is None:
        return jsonify({"error": "ML model or label encoder not loaded."}), 500

    data = request.get_json()
    answers = data.get("answers") if data else None

    if not answers or len(answers) != 7:
        return jsonify({"error": "Invalid input. Provide exactly 7 answers."}), 400

    try:
        X_input = np.array(answers).reshape(1, -1)
        prediction = model.predict(X_input)[0]
        prediction_label = label_encoder.inverse_transform([prediction])[0]
        prediction_key = str(prediction_label).strip().lower()
    except Exception as e:
        print(f"Prediction error: {e}")
        return jsonify({"error": f"Prediction failed: {str(e)}"}), 500

    return jsonify({
        "prediction": prediction_key,
        "answers": answers
    })

if __name__ == "__main__":
    app.run(debug=True, host="0.0.0.0", port=8000)
