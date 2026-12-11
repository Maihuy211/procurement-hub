from pydantic_settings import BaseSettings


class Settings(BaseSettings):
    service_id: str = "SVC-11"
    service_name: str = "ai-service"
    ai_llm_provider: str = "mock"
    openai_api_key: str = ""
    openai_model: str = "gpt-4o-mini"
    request_timeout_seconds: float = 15.0

    model_config = {"env_prefix": "", "extra": "ignore"}


settings = Settings()
