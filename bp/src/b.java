public final class b {
   public static boolean a(int var0, int var1, int var2, int var3, int var4, int var5) {
      return var0 >= var2 && var0 <= var2 + var4 && var1 >= var3 && var1 <= var3 + var5;
   }

   // $VF: renamed from: a (int, int, int, int, int, int, int, int) boolean
   public static boolean a_z(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      return var0 + var2 >= var4 && var0 <= var4 + var6 && var1 <= var5 + var7 && var1 + var3 >= var5;
   }

   // $VF: renamed from: a (int, int, int, int, int, int, int, int) int
   public static int a_i(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = Math.max(var0, var4);
      int var9 = Math.min(var0 + var2, var4 + var6);
      int var10 = var8 + (Math.abs(var8 - var9) >> 1);
      int var13 = Math.max(var1, var5);
      int var11 = Math.min(var1 + var3, var5 + var7);
      int var12 = var13 + (Math.abs(var13 - var11) >> 1);
      return var10 << 16 | var12;
   }
}
