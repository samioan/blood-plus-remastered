"""Desktop-port changes for Blood+, applied to bp/src before translation (j2pk translate).

Each entry is (file, old, new, expected_match_count); j2pk translate refuses to run when a count
differs. bp/src itself is never modified. Rules:

  * No field is added to the game's classes (port state lives in tools/port_java).
  * Every helper returns the original value at the original width (800) with the original
    menus; that configuration must stay state-identical to the original bytecode (j2pk oracle).
  * The original width is never replaced globally. Blood+ lays out from n.p_i (kind B in
    kit/docs/references/widescreen-patterns.md): set it to the chosen width, fix what hard-codes 800.
"""

PORT_PATCHES: list[tuple[str, str, str, int]] = [
    # The screen size every layout reads (n.f sets p_i, r_i and their halves and thirds): at start
    # (event 0) and when the phone is turned back to landscape.
    ("n.java", "         f(800, 480);\n", "         f(PortConfig.width(), 480);\n", 2),
    # ... and PortConfig.widthChanged applies a width chosen while the game runs (n.f is private).
    ("n.java", "   private static void f(int var0, int var1) {\n", "   static void f(int var0, int var1) {\n", 1),
    # The clip the HUD and every screen after the world are drawn in is the canvas size (800 x 480:
    # the canvas keeps reporting 800); widen it by the extra screen width.
    ("s.java", "      var1.setClip(0, 0, this.k_i, this.l_i);\n",
     "      var1.setClip(0, 0, this.k_i + PortConfig.width() - PortConfig.BASE, this.l_i);\n", 1),
    # Parallax backdrops: drawn once when the layer is as wide as the screen, else tiled across it.
    ("n.java", "if (800 <= i_Lo.c_i(0)) {", "if (p_i <= i_Lo.c_i(0)) {", 4),
    ("n.java", "< 800 / i_Lo.c_i(0) + 1;", "< p_i / i_Lo.c_i(0) + 1;", 4),
    ("n.java", "if (800 <= j_Lo.c_i(0)) {", "if (p_i <= j_Lo.c_i(0)) {", 1),
    ("n.java", "< 800 / j_Lo.c_i(0) + 1;", "< p_i / j_Lo.c_i(0) + 1;", 1),
]
