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
    # Smooth motion (PortConfig: labels for the host's in-between frames; no state changes).
    ("n.java", "   public final void a(Graphics var1) {\n      var1.setClip(0, 0, p_i, r_i);\n",
     "   public final void a(Graphics var1) {\n      PortConfig.beginFrame();\n      var1.setClip(0, 0, p_i, r_i);\n", 1),
    ("v.java", "   public final void a(Graphics var1) {\n      if (this.a_z) {\n",
     "   public final void a(Graphics var1) {\n      PortConfig.tiles(this.a_LImage, this.a_i, this.b_i, this.c_i, this.d_i, this.a_z);\n"
     "      if (this.a_z) {\n", 1),
    ("n.java", "var1.translate(-e.a_i, -e.b_i);", "var1.translate(-e.a_i, -e.b_i);\n               PortConfig.world();", 1),
    ("n.java", "var1.translate(e.a_i, e.b_i - 22);", "var1.translate(e.a_i, e.b_i - 22);\n               PortConfig.screen();", 1),
    ("n.java", "var1.translate(-e.a_i, 22 - e.b_i);", "var1.translate(-e.a_i, 22 - e.b_i);\n               PortConfig.world();", 1),
    ("n.java", "var1.translate(e.a_i, e.b_i);", "var1.translate(e.a_i, e.b_i);\n               PortConfig.screen();", 1),
    ("n.java", "this.a(var1, b_La);", "PortConfig.actor(b_La);\n                  this.a(var1, b_La);\n                  PortConfig.world();", 2),
    ("n.java", "var22.a(var49, var65);", "PortConfig.actor(var65);\n                     var22.a(var49, var65);\n                     PortConfig.world();", 1),
    ("n.java", "var75.a(var48);", "PortConfig.actor(var75);\n                     var75.a(var48);\n                     PortConfig.world();", 1),
    ("n.java", "var63.a(var20);", "PortConfig.actor(var63);\n                     var63.a(var20);\n                     PortConfig.world();", 1),
    *[("n.java", f"{arr}[{i}].a({g});", f"PortConfig.actor({arr}[{i}]);\n                     {arr}[{i}].a({g});\n                     PortConfig.world();", 1)
      for arr, i, g in (("h_ALa", "var41", "var14"), ("i_ALa", "var42", "var15"), ("c_ALa", "var43", "var16"),
                        ("b_ALa", "var44", "var17"), ("f_ALa", "var45", "var18"), ("e_ALa", "var46", "var19"))],
    # PC options (tools/port_java/PortMenu.java): menu item 9, which the game always hides, becomes the
    # entry when the host installs the desktop menus; state 60 is the screen.
    ("n.java", "      p_Ai[9] = p_Ai[9] & -2049;\n", "      p_Ai[9] = PortMenu.item(p_Ai[9]);\n", 1),
    ("n.java", "a_LStringBuffer.append(this.a_LString(var8));", "a_LStringBuffer.append(PortMenu.label(var5, this.a_LString(var8)));", 1),
    ("n.java", "         if (var3 == 4096) {\n            switch (bL) {\n",
     "         if (var3 == 4096) {\n            if (bL == PortMenu.ITEM && PortConfig.desktop) {\n               PortMenu.open();\n               return;\n            }\n\n"
     "            switch (bL) {\n", 1),
    ("n.java", "         if (R_z) {\n            this.g(20, 0);\n",
     "         if (k_i == PortMenu.STATE) {\n            PortMenu.update();\n            return;\n         }\n\n         if (R_z) {\n            this.g(20, 0);\n", 1),
    ("n.java", "            case 6:\n               var1.setClip(0, 23, p_i, t_i - 1);\n",
     "            case PortMenu.STATE:\n               PortMenu.paint(this, var1);\n               break;\n"
     "            case 6:\n               var1.setClip(0, 23, p_i, t_i - 1);\n", 1),
    ("n.java", "   private static void b(byte[] var0) {\n",
     "   static int portState() {\n      return k_i;\n   }\n\n"
     "   static void portState(int var0) {\n      k_i = var0;\n   }\n\n"
     "   /** The frame's menu input: 1 up, 2 down, 4 left, 8 right, 16 fire, 32 select softkey, 64 back. */\n"
     "   static int portKeys() {\n      return (k_z ? 1 : 0) | (l_z ? 2 : 0) | (m_z ? 4 : 0) | (n_z ? 8 : 0) | (o_z ? 16 : 0) | (q_z ? 32 : 0)\n"
     "         | (r_z || s_z ? 64 : 0);\n   }\n\n"
     "   static void portSoftkeys(n var0, Graphics var1) {\n      var0.d(var1);\n   }\n\n"
     "   private static void b(byte[] var0) {\n", 1),
    # Parallax backdrops: drawn once when the layer is as wide as the screen, else tiled across it.
    ("n.java", "if (800 <= i_Lo.c_i(0)) {", "if (p_i <= i_Lo.c_i(0)) {", 4),
    ("n.java", "< 800 / i_Lo.c_i(0) + 1;", "< p_i / i_Lo.c_i(0) + 1;", 4),
    ("n.java", "if (800 <= j_Lo.c_i(0)) {", "if (p_i <= j_Lo.c_i(0)) {", 1),
    ("n.java", "< 800 / j_Lo.c_i(0) + 1;", "< p_i / j_Lo.c_i(0) + 1;", 1),
]
