from abc import ABC, abstractmethod
from app.models.schemas import AssistAnalyzeRequest


class LLMProvider(ABC):
    @property
    @abstractmethod
    def provider_name(self) -> str: ...

    @abstractmethod
    async def generate_advisory(self, req: AssistAnalyzeRequest) -> tuple[str, str]: ...


class MockLLMProvider(LLMProvider):
    @property
    def provider_name(self) -> str:
        return "mock"

    async def generate_advisory(self, req: AssistAnalyzeRequest) -> tuple[str, str]:
        return (
            f"[Advisory/{req.action_intent}] Analyzed procurement context for tenant {req.tenant_id}: "
            f"{req.prompt[:120]}",
            "Human authorization required before executing any PR approval, PO issuance, or payment.",
        )


def get_llm_provider(name: str) -> LLMProvider:
    # Additional real providers (e.g. OpenAI-compatible HTTP client) plug in here without changing API/service layers.
    return MockLLMProvider()
