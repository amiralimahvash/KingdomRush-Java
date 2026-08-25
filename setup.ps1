# Kingdom Rush - environment setup (Windows / PowerShell)
#
# This script does NOT create a Python-style virtual environment - Java/Maven
# don't need one. Project dependencies (JavaFX, SQLite) are already isolated
# per-project by Maven and downloaded automatically by mvnw.
#
# What this script actually does:
#   1. Checks whether a JDK 21+ is installed and JAVA_HOME is set correctly
#      for THIS terminal session (temporary - only lasts while this window
#      is open).
#   2. If found, downloads the project's Maven dependencies ahead of time,
#      so the first `./mvnw javafx:run` is fast.
#
# Usage:  Right-click this file -> "Run with PowerShell"
#         (or run:  ./setup.ps1   from an existing PowerShell window)

Write-Host "== Kingdom Rush setup ==" -ForegroundColor Cyan

function Find-JdkHome {
    # 1) Already set and valid?
    if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME\bin\java.exe")) {
        return $env:JAVA_HOME
    }
    # 2) java already on PATH?
    $javaCmd = Get-Command java -ErrorAction SilentlyContinue
    if ($javaCmd) {
        # java.exe is typically at <JDK_HOME>\bin\java.exe
        return (Split-Path (Split-Path $javaCmd.Source -Parent) -Parent)
    }
    # 3) Common install locations
    $candidates = @(
        "C:\Program Files\Eclipse Adoptium",
        "C:\Program Files\Java",
        "C:\Program Files\Microsoft\jdk-21*"
    )
    foreach ($base in $candidates) {
        if (Test-Path $base) {
            $jdk = Get-ChildItem $base -Directory -ErrorAction SilentlyContinue |
                   Where-Object { $_.Name -match "jdk-?(2[1-9]|[3-9][0-9])" } |
                   Select-Object -First 1
            if ($jdk) { return $jdk.FullName }
        }
    }
    return $null
}

$jdkHome = Find-JdkHome

if (-not $jdkHome) {
    Write-Host ""
    Write-Host "No JDK 21+ found on this machine." -ForegroundColor Yellow
    Write-Host "Download and install Temurin 21 (LTS) from:"
    Write-Host "  https://adoptium.net" -ForegroundColor Green
    Write-Host "During install, keep the 'Set JAVA_HOME environment variable' option checked."
    Write-Host "Then close this window, open a new PowerShell, and run setup.ps1 again."
    exit 1
}

Write-Host "Using JDK at: $jdkHome" -ForegroundColor Green
$env:JAVA_HOME = $jdkHome
$env:Path = "$jdkHome\bin;$env:Path"

& java -version

Write-Host ""
Write-Host "Downloading project dependencies (JavaFX, SQLite)..." -ForegroundColor Cyan
./mvnw.cmd -q dependency:resolve

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "Setup complete. You can now run the game with:" -ForegroundColor Green
    Write-Host "  ./mvnw clean javafx:run"
} else {
    Write-Host ""
    Write-Host "Dependency download failed - check the Maven output above." -ForegroundColor Red
}
