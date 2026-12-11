from fastapi import FastAPI
from app.api.routes import router

app = FastAPI(
    title="Procurement Hub AI Service (SVC-11)",
    version="0.1.0",
    description="Advisory AI Procurement Assistant foundation (FastAPI + Pydantic).",
)

app.include_router(router)
