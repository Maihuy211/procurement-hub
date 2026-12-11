from typing import Literal
from uuid import UUID
from pydantic import BaseModel, Field


class AssistAnalyzeRequest(BaseModel):
    tenant_id: UUID
    user_id: UUID
    correlation_id: str = Field(min_length=1, max_length=64)
    prompt: str = Field(min_length=3, max_length=4000)
    action_intent: Literal["SUMMARIZE", "COMPARE_QUOTATIONS", "DRAFT_RFQ", "RISK_CHECK"] = "SUMMARIZE"


class AssistAnalyzeResponse(BaseModel):
    service_id: str = "SVC-11"
    correlation_id: str
    provider: str
    advisory_only: bool = True
    requires_human_approval: bool = True
    summary: str
    recommended_next_step: str
