# Starts the AgriNexus backend using the zero-setup H2 dev profile.
$ErrorActionPreference = "Stop"
Set-Location (Join-Path $PSScriptRoot "..")
mvn -pl server/agrinexus-application spring-boot:run "-Dspring-boot.run.profiles=dev"
