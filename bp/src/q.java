public final class q {
   // $VF: renamed from: a int[][]
   static int[][] a_AAi;
   // $VF: renamed from: a byte[]
   static byte[] a_Ab;
   // $VF: renamed from: a int
   static int a_i;
   // $VF: renamed from: b int
   static int b_i;
   // $VF: renamed from: c int
   static int c_i;
   static int d;
   static int e;
   static int f;
   // $VF: renamed from: b byte[]
   static byte[] b_Ab;
   static int g;
   // $VF: renamed from: a i[]
   static i[] a_ALi;
   // $VF: renamed from: a i
   static i a_Li;
   static int h;
   static int i;
   static int j;
   static int k;
   // $VF: renamed from: c byte[]
   static byte[] c_Ab;
   static int l;
   static int m;
   static int n;
   static int o;
   static int p;
   private static int r;
   static int q;

   public static void a(int var0, int var1, int var2) {
      if (var0 >= 0 && var0 < j && var1 >= 0 && var1 < k) {
         c_Ab[var0 + j * var1] = (byte)(c_Ab[var0 + j * var1] | (byte)var2);
      }
   }

   public static int a(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6) {
      var6--;
      int var7 = Math.max(Math.abs(var2), Math.abs(var3));
      int var8 = 2;
      int var9 = 1;

      while (var7 > b_i) {
         var2 >>= 1;
         var3 >>= 1;
         var8 += var9;
         var9 <<= 1;
         var7 = Math.max(Math.abs(var2), Math.abs(var3));
      }

      for (int var10 = var8; var10 > 0; var10--) {
         p = a(var0, var1);
         int var14 = var5 ? q : r;
         int var12 = r;
         int var11 = q;
         int var15;
         if (var5) {
            var15 = a(var0 + var6, var1) + 1;
         } else {
            var15 = a(var0, var1 + var6) + j;
         }

         r = var12;
         q = var11;

         while (p != var15) {
            byte var13;
            if (((var13 = c_Ab[p]) & var4) > 0) {
               return var14;
            }

            if (var5) {
               p++;
               r = r + b_i;
            } else {
               p = p + j;
               q = q + c_i;
            }

            if (p >= c_Ab.length) {
               return -1;
            }
         }

         var0 += var2;
         var1 += var3;
      }

      return -1;
   }

   public static int a(int var0, int var1) {
      int var3 = var0 > 0 ? var0 * e >> 16 : 0;
      int var2;
      int var4;
      if ((var2 = (var4 = var1 > 0 ? var1 * f >> 16 : 0) * j + var3) >= c_Ab.length) {
         var2 = 0;
      }

      r = var3 * b_i;
      q = var4 * c_i;
      return var3 < j && var4 < k ? var2 : 0;
   }
}
