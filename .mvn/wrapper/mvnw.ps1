$ErrorActionPreference = 'Stop'
$base = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$line = Get-Content "$base\.mvn\wrapper\maven-wrapper.properties" | Where-Object { $_ -like 'distributionUrl=*' }
$url = $line.Substring('distributionUrl='.Length)
$name = [IO.Path]::GetFileName($url) -replace '-bin\.zip$', ''
$dist = Join-Path $env:USERPROFILE ".m2\wrapper\dists\$name"
$mvn = Join-Path $dist "$name\bin\mvn.cmd"
if (-not (Test-Path $mvn)) {
    New-Item -ItemType Directory -Force -Path $dist | Out-Null
    $zip = Join-Path $dist "$name-bin.zip"
    [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
    Write-Host "Telechargement de Maven : $url"
    Invoke-WebRequest -Uri $url -OutFile $zip -UseBasicParsing
    Expand-Archive -Path $zip -DestinationPath $dist -Force
    Remove-Item $zip
}
Set-Location $base
& $mvn @args
exit $LASTEXITCODE
