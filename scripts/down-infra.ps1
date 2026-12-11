$root = Split-Path $PSScriptRoot -Parent
Push-Location $root
try {
    docker compose down
} finally {
    Pop-Location
}
