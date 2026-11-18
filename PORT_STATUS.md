# Port status: Blood+

The one file that says where this port stands. Update it at the end of every session: the phase,
the last `j2pk verify` result, what is open. An agent starting work reads this first.

- Created: 2026-11-18 by `j2pk new` from `glu_bloodplus_sonye_x1_de_en_es_fr_it_pt_v1_0_0_full.jar` (SHA-256 `9a625bba321b982d2bf1ca76466d3ef114f737e44ef942a540755bc0dd7ef941`).
- MIDlet `GameMIDletBLOOD`, canvas `n`, screen 800x480.

## Phase

1. [x] Reference: `j2pk reference` compiles with 0 errors; `j2pk narrowing` 0 new findings (kit 180ec6a: split_locals + `narrowing --fix`, no hand fixes).
2. [ ] Names: the main classes renamed in `bp/docs/names.map` (canvas, MIDlet, sprites, sound).
3. [x] Oracle: `port.json` oracle block complete (state field, threads model), `tools/scenarios.py`
       reaches gameplay; `j2pk oracle` identical on the vanilla build. 6 seeds x 4000 ticks, 19,109
       ticks identical; state 6 (gameplay) for 2,663 ticks on four seeds. State `n.k` (6 gameplay,
       7 paused, 13 story screen); the thread starts in showNotify (`show_notify`); Glu-Wap-Type 0
       added to the manifest table (Glu's JAD gave it).
4. [~] Glue: `engine_glue.cpp` TODOs done (one thread, 50 fps, MIDI, state 6 gameplay, controls from
       the game's help text); all gates pass (oracle 19,109 ticks, replay at 800 and 854). Waiting
       for a playtest in `BloodPlus.exe`.
5. [x] Desktop: widescreen (kind B: n.p_i from PortConfig, the post-world clip, parallax tiling;
       live width changes), smooth motion (parallax ring buffers as tile layers, the world, every
       actor; kit: several tile buffers), PC options (menu item 9 in the Options group, state 60,
       PortMenu with the game's fonts and softkey bar); controls. Oracle identical at 800 with
       everything off; replay at 800 and 854. Checked by eye at 854/1120 and in-between frames while
       running. The settings rows are filled by the real host only (the checker has none).
6. [ ] Release: launcher art, README, `build_dist.bat` passes, CI green.

## TODO left by `j2pk new`

- `port.json` oracle.state: the canvas's static int state field (find it with `j2pk outline`).
- `port.json` emit: drop classes that are not game code (libraries, the IGP/ads loader if unused).
- `game_host.h`: kNativeFps (the game's frame time), kPlatform, requiredDataFiles (only what the
  engine opens).
- `game_input.h`: the game's controls.
- `engine_glue.cpp`: font sizes, which Runnables exist (config.run), inGameplay().
- `tools/scenarios.py`: a boot sequence that reaches gameplay.
- `launcher/assets/`: real banner and icon (the generated ones are placeholders).

## Last verify

<!-- j2pk:verify -->
(none yet)
<!-- /j2pk:verify -->
