
from fastapi import FastAPI
from pydantic import BaseModel, Field
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity

app = FastAPI(title="RecoIA - AI Recommendation Engine")


class Formation(BaseModel):
    id: int
    title: str
    description: str | None = ""
    category: str | None = ""
    level: str | None = ""
    skills: str | None = ""
    format: str | None = ""


class Interaction(BaseModel):
    id: int | None = None
    studentId: int
    formationId: int
    type: str
    rating: int | None = None


class Feedback(BaseModel):
    id: int | None = None
    studentId: int
    formationId: int
    decision: str
    comment: str | None = None


class StudentProfile(BaseModel):
    studentId: int
    academicLevel: str
    interests: list[str]
    preferredFormat: str
    formations: list[Formation]
    interactions: list[Interaction] = Field(default_factory=list)
    feedbacks: list[Feedback] = Field(default_factory=list)


@app.get("/")
def home():
    return {"message": "RecoIA AI Engine is running"}


@app.post("/recommend")
def recommend(profile: StudentProfile):

    formations = profile.formations

    if not formations:
        return {
            "studentId": profile.studentId,
            "algorithm": "Hybrid Recommendation",
            "recommendations": []
        }

    # 1. Construire le profil textuel de l'étudiant
    student_text = " ".join([
        profile.academicLevel or "",
        " ".join(profile.interests),
        profile.preferredFormat or ""
    ])

    # 2. Construire les descriptions textuelles des formations
    formation_texts = [
        " ".join([
            f.title or "",
            f.description or "",
            f.category or "",
            f.level or "",
            f.skills or "",
            f.format or ""
        ])
        for f in formations
    ]

    # 3. Calculer la similarité avec TF-IDF et Cosine Similarity
    vectorizer = TfidfVectorizer()

    vectors = vectorizer.fit_transform(
        [student_text] + formation_texts
    )

    similarities = cosine_similarity(
        vectors[0:1],
        vectors[1:]
    )[0]

    # 4. Calculer les préférences comportementales
    behavior_scores = {}

    for interaction in profile.interactions:
        formation_id = interaction.formationId
        interaction_type = interaction.type.upper()

        points = 0

        if interaction_type == "VIEW":
            points = 1

        elif interaction_type == "FAVORITE":
            points = 3

        elif interaction_type == "RATING":
            if interaction.rating is not None:
                if interaction.rating >= 4:
                    points = 3
                elif interaction.rating == 3:
                    points = 1
                else:
                    points = -2

        behavior_scores[formation_id] = (
            behavior_scores.get(formation_id, 0) + points
        )

    # 5. Ajouter les décisions de l'étudiant
    for feedback in profile.feedbacks:
        formation_id = feedback.formationId
        decision = feedback.decision.upper()

        points = 0

        if decision == "ACCEPTED":
            points = 4

        elif decision == "REJECTED":
            points = -4

        behavior_scores[formation_id] = (
            behavior_scores.get(formation_id, 0) + points
        )

    # 6. Combiner les scores de contenu et de comportement
    results = []

    for formation, content_score in zip(formations, similarities):

        raw_behavior = behavior_scores.get(formation.id, 0)

        # Transformer le score comportemental en valeur entre 0 et 100
        raw_behavior = max(-5, min(5, raw_behavior))
        behavior_score = 50 + (raw_behavior * 10)

        # Score hybride : 80 % contenu et 20 % comportement
        final_score = (
            0.80 * (float(content_score) * 100)
            + 0.20 * behavior_score
        )

        results.append({
            "formationId": formation.id,
            "title": formation.title,
            "category": formation.category,
            "level": formation.level,
            "score": round(final_score, 2)
        })

    # 7. Trier les formations par score décroissant
    results.sort(
        key=lambda item: item["score"],
        reverse=True
    )

    return {
        "studentId": profile.studentId,
        "algorithm": "Hybrid: TF-IDF + Cosine Similarity + Behavior-Based Scoring",
        "recommendations": results
    }
