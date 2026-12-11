from fastapi import APIRouter, HTTPException, status
from app.core.config import settings
from app.integrations.llm_provider import get_llm_provider
from app.models.schemas import AssistAnalyzeRequest, AssistAnalyzeResponse

router = APIRouter(prefix="/api/v1/ai", tags=["ai-assistant"])

FORBIDDEN_AUTONOMOUS_PHRASES = ("execute payment now", "auto approve po", "bypass approval")


@router.get("/health/foundation")
async def health() -> dict[str, str]:
    return {
        "serviceId": settings.service_id,
        "serviceName": settings.service_name,
        "database": "db_ai_vector",
        "provider": settings.ai_llm_provider,
        "status": "UP",
    }


@router.post("/assist/analyze", response_model=AssistAnalyzeResponse)
async def analyze(req: AssistAnalyzeRequest) -> AssistAnalyzeResponse:
    lowered = req.prompt.lower()
    if any(phrase in lowered for phrase in FORBIDDEN_AUTONOMOUS_PHRASES):
        raise HTTPException(
            status_code=status.HTTP_403_FORBIDDEN,
            detail="AI service is strictly advisory and cannot execute autonomous approvals or payments.",
        )

    provider = get_llm_provider(settings.ai_llm_provider)
    summary, next_step = await provider.generate_advisory(req)
    return AssistAnalyzeResponse(
        correlation_id=req.correlation_id,
        provider=provider.provider_name,
        summary=summary,
        recommended_next_step=next_step,
    )
