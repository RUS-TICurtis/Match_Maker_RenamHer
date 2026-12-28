param(
    [switch]$Clean = $false,
    [switch]$SkipChecks = $false,
    [switch]$Offline = $false
)

# Prefer JDK 21 (compatible with Gradle 8.13 / AGP 8.7.3), fallback to Android Studio JBR
$jdkCandidates = @(
    "C:\Program Files\Java\jdk-21.0.10",
    "C:\Program Files\Android\Android Studio\jbr"
)
foreach ($candidate in $jdkCandidates) {
    if (Test-Path $candidate) {
        $env:JAVA_HOME = $candidate
        $env:PATH = "$candidate\bin;$env:PATH"
        break
    }
}

if (-not $env:ANDROID_HOME -and (Test-Path "$env:LOCALAPPDATA\Android\Sdk")) {
    $env:ANDROID_HOME = "$env:LOCALAPPDATA\Android\Sdk"
}

Write-Host "=======================================================" -ForegroundColor Cyan
Write-Host " MatchMaker (KMP) - Android Build & Install Tool" -ForegroundColor Cyan
Write-Host "=======================================================" -ForegroundColor Cyan
Write-Host "JAVA_HOME    : $env:JAVA_HOME" -ForegroundColor DarkGray
Write-Host "ANDROID_HOME : $env:ANDROID_HOME" -ForegroundColor DarkGray

Write-Host "`nSelect Android build target:" -ForegroundColor Yellow
Write-Host "  [0] Release APK (arm64-v8a) [Default]" -ForegroundColor White
Write-Host "  [1] Release APK (armeabi-v7a)" -ForegroundColor White
Write-Host "  [2] Release APK (x86_64)" -ForegroundColor White
Write-Host "  [3] Release APK (x86)" -ForegroundColor White
Write-Host "  [4] Release APK (Universal / Complete)" -ForegroundColor White
Write-Host "  [5] Debug APK (arm64-v8a)" -ForegroundColor White
Write-Host "  [6] Debug APK (Universal)" -ForegroundColor White
$targetChoice = (Read-Host "Enter choice [0-6] (press Enter for 0)").Trim()

$installChoice = (Read-Host "Install on connected device after build? [y/N]").Trim().ToLower()
$shouldInstall = ($installChoice -eq "y" -or $installChoice -eq "yes")

if (-not $SkipChecks) {
    $testChoice = (Read-Host "Run :shared:testDebugUnitTest before building? [y/N]").Trim().ToLower()
    if ($testChoice -ne "y" -and $testChoice -ne "yes") {
        $SkipChecks = $true
    }
}

$offlineFlag = if ($Offline) { "--offline" } else { $null }
$isRelease = ($targetChoice -notin @("5", "6"))

$exportDir = "C:\Users\Curtis\Desktop\_iterative_development"
$buildType = if ($isRelease) { "release" } else { "debug" }
$existingApks = if (Test-Path $exportDir) {
    Get-ChildItem -Path $exportDir -Filter "MatchMaker_*.apk" -ErrorAction SilentlyContinue
} else { @() }
$maxNum = 0
foreach ($file in $existingApks) {
    if ($file.Name -match "MatchMaker_(?:release|debug)_(\d+)") {
        $num = [int]$Matches[1]
        if ($num -gt $maxNum) { $maxNum = $num }
    }
}

$lastLabel = if ($maxNum -gt 0) { $maxNum.ToString("D4") } else { "none (will start at 0001)" }
$nextNum = $maxNum + 1
$sameNum = if ($maxNum -gt 0) { $maxNum } else { 1 }

Write-Host "`nSelect export iteration rename (last: $lastLabel):" -ForegroundColor Yellow
Write-Host "  [1] Increase by 1 -> $($nextNum.ToString('D4')) [Default]" -ForegroundColor White
Write-Host "  [2] Keep same     -> $($sameNum.ToString('D4'))" -ForegroundColor White
Write-Host "  [3] Manual input  (number or custom suffix)" -ForegroundColor White
Write-Host "  [4] Skip export   (do not copy/rename to _iterative_development)" -ForegroundColor White
$iterChoice = (Read-Host "Enter choice [1-4] (press Enter for 1)").Trim()

$skipExport = $false
$iterSuffix = $nextNum.ToString("D4")
switch ($iterChoice) {
    "2" { $iterSuffix = $sameNum.ToString("D4") }
    "3" {
        $manual = (Read-Host "Enter iteration number or custom suffix").Trim()
        if ($manual -match "^\d+$") {
            $iterSuffix = ([int]$manual).ToString("D4")
        } elseif ($manual -ne "") {
            $iterSuffix = $manual -replace '[\\/:*?"<>|]', '_'
        }
    }
    "4" { $skipExport = $true }
    default { $iterSuffix = $nextNum.ToString("D4") }
}

if ($isRelease -and -not (Test-Path "keystore.properties")) {
    Write-Host "`n[*] No keystore.properties found for release signing." -ForegroundColor Yellow
    $genKey = (Read-Host "Generate a local release keystore (release.jks) now? [Y/n]").Trim().ToLower()
    if ($genKey -eq "" -or $genKey -eq "y" -or $genKey -eq "yes") {
        $alias = "match_maker"
        $pass = -join ((65..90) + (97..122) + (48..57) | Get-Random -Count 16 | ForEach-Object { [char]$_ })
        keytool -genkeypair -v -keystore release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias $alias -storepass $pass -keypass $pass -dname "CN=MatchMaker, OU=Dev, O=Local, L=Local, ST=Local, C=US"
        if ($LASTEXITCODE -eq 0) {
            @"
storeFile=release.jks
storePassword=$pass
keyAlias=$alias
keyPassword=$pass
"@ | Set-Content -Path "keystore.properties" -Encoding UTF8
            Write-Host "Created release.jks and keystore.properties (keep both gitignored)." -ForegroundColor Green
        } else {
            Write-Host "keytool failed; falling back to debug signing for release." -ForegroundColor Yellow
        }
    } else {
        Write-Host "Falling back to debug signing for release." -ForegroundColor Yellow
    }
}

if ($Clean) {
    Write-Host "`n[*] Cleaning previous build artifacts..." -ForegroundColor Yellow
    if ($offlineFlag) { .\gradlew.bat clean $offlineFlag } else { .\gradlew.bat clean }
    if ($LASTEXITCODE -ne 0) { exit 1 }
}

if (-not $SkipChecks) {
    Write-Host "`n[1/3] Running Shared Unit Tests (:shared:testDebugUnitTest)..." -ForegroundColor Yellow
    if ($offlineFlag) { .\gradlew.bat :shared:testDebugUnitTest $offlineFlag } else { .\gradlew.bat :shared:testDebugUnitTest }
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Tests failed. Fix issues before building." -ForegroundColor Red
        exit 1
    }
}

Write-Host "`n[2/3] Building Android APK..." -ForegroundColor Yellow
$apkPath = if ($isRelease) {
    "composeApp\build\outputs\apk\release\composeApp-release-unsigned.apk"
} else {
    "composeApp\build\outputs\apk\debug\composeApp-debug.apk"
}
$signedReleaseApk = "composeApp\build\outputs\apk\release\composeApp-release.apk"
$gradleArgs = @()

switch ($targetChoice) {
    "1" { $gradleArgs += ":composeApp:assembleRelease", "-PtargetAbi=armeabi-v7a" }
    "2" { $gradleArgs += ":composeApp:assembleRelease", "-PtargetAbi=x86_64" }
    "3" { $gradleArgs += ":composeApp:assembleRelease", "-PtargetAbi=x86" }
    "4" { $gradleArgs += ":composeApp:assembleRelease" }
    "5" { $gradleArgs += ":composeApp:assembleDebug", "-PtargetAbi=arm64-v8a" }
    "6" { $gradleArgs += ":composeApp:assembleDebug" }
    default { $gradleArgs += ":composeApp:assembleRelease", "-PtargetAbi=arm64-v8a" }
}

if ($offlineFlag) { $gradleArgs += $offlineFlag }

& .\gradlew.bat @gradleArgs
if ($LASTEXITCODE -ne 0) {
    Write-Host "Android build failed!" -ForegroundColor Red
    exit 1
}

if ($isRelease -and (Test-Path $signedReleaseApk)) {
    $apkPath = $signedReleaseApk
}

Write-Host "Build succeeded: $apkPath" -ForegroundColor Green

if (-not $skipExport) {
    if (-not (Test-Path $exportDir)) {
        New-Item -ItemType Directory -Path $exportDir -Force | Out-Null
    }
    if ($existingApks) {
        $existingApks | Remove-Item -Force
    }
    $destApk = Join-Path $exportDir "MatchMaker_${buildType}_${iterSuffix}.apk"
    Copy-Item -Path $apkPath -Destination $destApk -Force
    Write-Host "Copied to: $destApk" -ForegroundColor Green
} else {
    Write-Host "Skipped export to $exportDir" -ForegroundColor Yellow
}

if ($shouldInstall) {
    Write-Host "`n[3/3] Installing APK on connected device..." -ForegroundColor Yellow
    if (Test-Path $apkPath) {
        adb install -r $apkPath
        if ($LASTEXITCODE -eq 0) {
            Write-Host "Installed successfully!" -ForegroundColor Green
        } else {
            Write-Host "adb install failed. Check device connection (and ensure release APKs are signed)." -ForegroundColor Red
            exit 1
        }
    } else {
        Write-Host "APK not found at $apkPath" -ForegroundColor Red
        exit 1
    }
}
