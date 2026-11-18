"""Decompiler-artifact fixes for Blood+, applied by `j2pk reference` after renaming.

Each entry asserts its match count and carries its bytecode evidence (`j2pk bytecode CLASS METHOD`);
see kit/j2pk/reference.py for the forms. `j2pk reference` (compile errors), `j2pk narrowing` and
`j2pk oracle` are what find them; kit/docs/PLAYBOOK.md lists the usual artifacts and their fixes.
"""

# (file, old, new): exact text, must match once.
PATCHES: list[tuple[str, str, str]] = [
]

# (file, first line of the method, declaration): a byte/short/char local the bytecode treats as int.
WIDEN: list[tuple[str, str, str]] = [
    # j2pk narrowing --fix: original {'i2b': 1, 'i2c': 5}, rebuilt {'i2b': 2, 'i2c': 5} -> {'i2b': 1, 'i2c': 5}
    ('g.java', '   static g a_Lg(int var0) {', 'byte var4'),
    # j2pk narrowing --fix: original {}, rebuilt {'i2b': 2} -> {}
    ('q.java', '   public static int a(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6) {', 'byte var8'),
    ('q.java', '   public static int a(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6) {', 'byte var9'),
    # j2pk narrowing --fix: original {}, rebuilt {'i2s': 1} -> {}
    ('s.java', '   private int a(char[] var1, int var2, int var3) {', 'short var4'),
    # j2pk narrowing --fix: original {'i2s': 2}, rebuilt {'i2b': 1, 'i2s': 2} -> {'i2s': 2}
    ('t.java', '   public final int a(String var1, int var2) {', 'byte var6'),
    # j2pk narrowing --fix: original {}, rebuilt {'i2b': 1} -> {}
    ('t.java', '   public final void a(Graphics var1, int var2, int var3, int var4, int var5) {', 'byte var12'),
    # j2pk narrowing --fix: original {}, rebuilt {'i2b': 1} -> {}
    ('n.java', '   private static void b(byte[] var0) {', 'byte var3'),
    # j2pk narrowing --fix: original {'i2b': 6}, rebuilt {'i2b': 8} -> {'i2b': 7}
    ('s.java', '   public static void a(byte[] var0) {', 'byte var20'),
    # j2pk narrowing --fix: original {'i2s': 2, 'i2c': 1}, rebuilt {'i2b': 1, 'i2s': 2, 'i2c': 1} -> {'i2s': 2, 'i2c': 1}
    ('m.java', '   public static m a(g var0, int var1, int var2, int var3) {', 'byte var10'),
    ('m.java', '   public static m a(g var0, int var1, int var2, int var3) {', 'byte var13'),
    ('m.java', '   public static m a(g var0, int var1, int var2, int var3) {', 'byte var15'),
    # j2pk narrowing --fix: original {'i2b': 1, 'i2s': 12}, rebuilt {'i2b': 1, 'i2s': 11} -> {'i2b': 1, 'i2s': 12}
    ('o.java', '   public boolean a_z(int var1) {', 'short var5'),
]

# (file, regex, replacement, count): calls Java would resolve to another overload than the bytecode.
OVERLOADS: list[tuple[str, str, str, int]] = [
]

# (file, count): (short)(c ? K1 : K2) -> c ? (short)K1 : (short)K2, where the bytecode stores the
# constants directly.
COND_CASTS: list[tuple[str, int]] = [
]

# (file, first line of the method, old, new): exact text, once inside that method.
METHOD_PATCHES: list[tuple[str, str, str, str]] = [
    # j2pk narrowing --fix: original {'i2s': 1}, rebuilt {'i2b': 1, 'i2s': 1} -> {'i2s': 1}
    ('n.java', '   private void v() {', '(byte)(a_La.i == 15 ? 21 : 19)', 'a_La.i == 15 ? (byte)21 : (byte)19'),
    # j2pk narrowing --fix: original {'i2b': 2, 'i2s': 1}, rebuilt {'i2b': 4, 'i2s': 1} -> {'i2b': 2, 'i2s': 1}
    ('n.java', '   private void z() {', '(byte)(var17.m > 1 ? 3 : 4)', 'var17.m > 1 ? (byte)3 : (byte)4'),
    ('n.java', '   private void z() {', '(byte)(var17.m > 1 ? 77 : 80)', 'var17.m > 1 ? (byte)77 : (byte)80'),
]
