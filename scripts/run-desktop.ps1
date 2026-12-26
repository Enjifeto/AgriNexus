# Starts the AgriNexus JavaFX desktop client.
param(
    [string]$ApiUrl = "http://localhost:8080"
)
$ErrorActionPreference = "Stop"
Set-Location (Join-Path $PSScriptRoot "..")
mvn -pl client/agrinexus-desktop javafx:run "-Dagrinexus.api.url=$ApiUrl"
