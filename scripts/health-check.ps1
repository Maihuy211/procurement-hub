$root = Split-Path $PSScriptRoot -Parent
Push-Location $root
try {
    docker compose ps
} finally {
    Pop-Location
}
