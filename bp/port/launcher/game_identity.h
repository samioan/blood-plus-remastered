// What the launcher says and looks for: the one place that names the game.
#pragma once

#define GAME_GAME_TITLE L"Blood+"
#define GAME_GAME_TITLE_A "Blood+"
#define GAME_LAUNCHER_TITLE L"Blood+ Remastered"
#define GAME_LAUNCHER_TITLE_A "Blood+ Remastered"
// The supported build, as players know it (the picker and first-run hints).
#define GAME_BUILD_HINT L"Blood+ 1.0.0, 800x480 (glu_bloodplus_sonye_x1_de_en_es_fr_it_pt_v1_0_0_full.jar)"
// Package layout (updater.cpp's check, the Play button).
#define GAME_LAUNCHER_EXE_LOWER "bloodplus.exe"
#define GAME_LAUNCHER_EXE_W L"BloodPlus.exe"
#define GAME_GAME_EXE_LOWER "bin/bloodplus.exe"
#define GAME_GAME_EXE_W L"bloodplus.exe"
// The short name: the installed JAR (game/<short>.jar), the window class, the update user agent and
// the release asset name (<short>Remastered-vX.Y.Z-win64.zip). The launcher exe is <short>.exe.
#define GAME_GAME_SHORT_A "BloodPlus"
#define GAME_GAME_SHORT_W L"BloodPlus"
#define GAME_GAME_EXE_A "bloodplus.exe"
// Window scales the launcher offers (whole multiples of 800x480 that fit a 1080p screen).
#define GAME_SCALE_CHOICES 1, 2
