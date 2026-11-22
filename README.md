# Blood+ Remastered v1.0.0 (Windows port)

The J2ME game's own code translated to native C++, with widescreen, smooth frame rates, keyboard
and gamepad. You need your own copy of the game: Blood+ 1.0.0, 800x480 (`glu_bloodplus_sonye_x1_de_en_es_fr_it_pt_v1_0_0_full.jar`).

**Status:** v1.0.0, the first release. See [PORT_STATUS.md](PORT_STATUS.md) for the details.

<!-- j2pk:evidence -->
The Release engine at the original 800 width matches the original class files field for field over 19,109 fuzzed ticks in 6 scenario(s); state under random input, not pixels. Replaying the recorded frames reproduces 1,744 world ticks exactly at 800 and 854. (`j2pk verify`, 2026-11-22 23:10.)
<!-- /j2pk:evidence -->

## Playing

Download the release (`BloodPlusRemastered-v1.0.0-win64.zip`), unzip it, run **BloodPlus.exe** and
point it at your `.jar`.

### Controls

| | Keyboard | Gamepad |
|---|---|---|
| Run | Left/Right, A/D | D-pad, left stick |
| Jump (twice: double jump) | Up, W, Enter | **A** (bottom face button) |
| Block, open trunks and switches | Down, S | D-pad down |
| Attack (combos when pressed rapidly) | Space, J, Ctrl | X, RT |
| Bloodlust (meter full) | Q, K | Y, LT |
| Pause | Esc, P | Start |
| Menus: OK / back | Enter / Backspace | A / B |

All of them can be rebound in the game's Options, under PC options. F1 shows them in the game.

## Building

Windows, Visual Studio 2022 or later with the C++ tools, Ninja, Python 3.10+ and Java 17+.

    git clone --recurse-submodules <this repo>
    .\setup.ps1 -Jar path\to\glu_bloodplus_sonye_x1_de_en_es_fr_it_pt_v1_0_0_full.jar

`setup.ps1` provisions the pinned tools, rebuilds the reference Java from your JAR, translates it,
builds Release and runs the equivalence oracle. Without a JAR, `bp\port\build.bat` still builds
everything from the tracked sources. See [AGENTS.md](AGENTS.md) for the workflow.

*Blood+* belongs to its rights holders; this project is not affiliated with or endorsed by them.
See [NOTICE.md](NOTICE.md).
