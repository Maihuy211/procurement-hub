# Development Guide

- Set `JAVA_HOME` to a valid JDK 21+ installation (e.g., on this workstation `C:\Program Files\Java\jdk-23`; Gradle compiles with `--release 21`).
- Backend builds/tests: `cd backend; .\gradlew.bat test`
- Frontend builds/tests: `cd frontend; npm run typecheck && npm test && npm run build`
- AI service tests: `cd ai-service; .\.venv\Scripts\python.exe -m pytest -v`
