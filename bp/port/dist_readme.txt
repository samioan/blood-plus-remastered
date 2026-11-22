Blood+ Remastered v1.0.0 - desktop port (unofficial)
================================================================

This package contains no game data. You need your own copy of the J2ME game
"Blood+" (a .jar file).

Which JAR
---------
This port plays Blood+ 1.0.0, 800x480 (glu_bloodplus_sonye_x1_de_en_es_fr_it_pt_v1_0_0_full.jar).
    SHA-256 9a625bba321b982d2bf1ca76466d3ef114f737e44ef942a540755bc0dd7ef941

Other builds with the same resource layout are offered with a warning and are
untested.

Starting
--------
1. Run BloodPlus.exe (the launcher).
2. Choose your .jar when it asks -- or put the .jar next to BloodPlus.exe before
   starting it. The launcher checks it and keeps a copy in game\, so the
   original can be moved or deleted.
3. Pick a window size or fullscreen, and press Play.

The launcher also updates this folder when a new release is published: an
Update button appears beside the version number. Your JAR (game\), the
launcher's choices (launcher.cfg), settings and saves are never touched.

bin\bloodplus.exe is the game itself and can be started directly too (--jar FILE,
or a .jar next to it). Press F1 in the game for the controls. On a gamepad, A (the
bottom face button) jumps and X attacks; in menus A is OK.

Files
-----
Settings and saves live in %LOCALAPPDATA%\BloodPlus. A settings.ini placed next to
bin\bloodplus.exe takes precedence. Run the game with --help for command line options.

bin\bloodplus_check.exe is the project's verification tool; it is not needed to
play.
