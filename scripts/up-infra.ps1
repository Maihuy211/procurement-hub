$root = Split-Path $PSScriptRoot -Parent
Push-Location $root
try {
    docker compose up -d postgres redis rabbitmq kafka minio prometheus loki grafana otel-collector
} finally {
    Pop-Location
}
