<!--
The body of every GitHub release, with {{TAG}} substituted by .github/workflows/release.yml.
-->
## Blood+ Remastered {{TAG}}

A Windows port of the J2ME game *Blood+* (Blood+ 1.0.0, 800x480), the original game's own code translated
to native C++, with widescreen, smooth frame rates, keyboard and gamepad. v1.0.0 is the first release.

On a gamepad, **A** (the bottom face button) jumps and X attacks; in menus A is OK. Press F1 in the
game for every control.

### Getting it running

1. Download `BloodPlusRemastered-{{TAG}}-win64.zip` below and unzip it anywhere.
2. Run **BloodPlus.exe**.
3. Point it at your own copy of `glu_bloodplus_sonye_x1_de_en_es_fr_it_pt_v1_0_0_full.jar`, or put the `.jar` next to `BloodPlus.exe` before
   starting it.
4. Press **Play**.

Installed copies update themselves: the launcher offers each new release.

### This download does not include the game

It cannot: the game belongs to its rights holders. You supply your own copy.

### Notes

- Windows 64-bit. No installer and no Visual C++ redistributable: unzip and run.
- Your JAR is copied into `game\` beside the launcher. Settings and saves live in
  `%LOCALAPPDATA%\BloodPlus`.
- No complete playthrough has been recorded yet; please report anything that goes wrong.

*Blood+* belongs to its rights holders. This project is not affiliated with or endorsed by them.
