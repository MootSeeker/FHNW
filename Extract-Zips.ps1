<#
.SYNOPSIS
    Entpackt alle ZIP-Dateien aus einem Quellordner in einen Zielordner.

.DESCRIPTION
    Jede ZIP-Datei wird in einen eigenen Unterordner (Name der ZIP ohne .zip)
    im Zielordner entpackt. Enthält eine ZIP nur einen einzigen Ordner auf
    oberster Ebene, wird dieser "flachgeklopft", damit keine doppelte
    Verschachtelung entsteht (z.B. Conditions\Conditions\...).

    Bereits entpackte Projekte werden übersprungen, ausser -Force ist gesetzt.

.EXAMPLE
    .\Extract-Zips.ps1
    .\Extract-Zips.ps1 -Force
    .\Extract-Zips.ps1 -Source "D:\Zips" -Destination "D:\Projekte" -Recurse
#>
[CmdletBinding()]
param(
    [string]$Source      = 'C:\Users\kevin\OneDrive - FHNW\Module\oop1\Uebungen',
    [string]$Destination = 'C:\Entwicklung\OOP1_TEMP',
    [switch]$Recurse,   # auch ZIPs in Unterordnern suchen
    [switch]$Force      # bestehende Zielordner überschreiben
)

$ErrorActionPreference = 'Stop'

if (-not (Test-Path -LiteralPath $Source)) {
    Write-Error "Quellordner nicht gefunden: $Source"
    exit 1
}
New-Item -ItemType Directory -Path $Destination -Force | Out-Null

$zips = Get-ChildItem -LiteralPath $Source -Filter *.zip -File -Recurse:$Recurse | Sort-Object Name
if (-not $zips) {
    Write-Host "Keine ZIP-Dateien in $Source gefunden."
    exit 0
}

$ok = 0; $skipped = 0; $failed = 0

foreach ($zip in $zips) {
    $target = Join-Path $Destination $zip.BaseName

    if (Test-Path -LiteralPath $target) {
        if (-not $Force) {
            Write-Host "[skip] $($zip.Name) (existiert bereits)" -ForegroundColor DarkGray
            $skipped++
            continue
        }
        Remove-Item -LiteralPath $target -Recurse -Force
    }

    $tmp = Join-Path $Destination ('.tmp_' + [guid]::NewGuid().ToString('N'))
    try {
        Expand-Archive -LiteralPath $zip.FullName -DestinationPath $tmp -Force

        # macOS-Müll ignorieren
        Get-ChildItem -LiteralPath $tmp -Force |
            Where-Object { $_.Name -eq '__MACOSX' -or $_.Name -eq '.DS_Store' } |
            Remove-Item -Recurse -Force

        $top = @(Get-ChildItem -LiteralPath $tmp -Force)
        if ($top.Count -eq 1 -and $top[0].PSIsContainer) {
            # Nur ein Ordner in der ZIP -> diesen direkt als Projektordner verwenden
            Move-Item -LiteralPath $top[0].FullName -Destination $target
            Remove-Item -LiteralPath $tmp -Recurse -Force
        } else {
            Move-Item -LiteralPath $tmp -Destination $target
        }

        Write-Host "[ ok ] $($zip.Name) -> $target" -ForegroundColor Green
        $ok++
    }
    catch {
        Write-Host "[fail] $($zip.Name): $($_.Exception.Message)" -ForegroundColor Red
        if (Test-Path -LiteralPath $tmp) { Remove-Item -LiteralPath $tmp -Recurse -Force }
        $failed++
    }
}

Write-Host ""
Write-Host "Fertig: $ok entpackt, $skipped übersprungen, $failed Fehler."
Write-Host "In VS Code öffnen:  code `"$Destination`""
