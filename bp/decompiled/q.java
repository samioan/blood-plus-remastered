public final class q {
   static int[][] a;
   static byte[] a;
   static int a;
   static int b;
   static int c;
   static int d;
   static int e;
   static int f;
   static byte[] b;
   static int g;
   static i[] a;
   static i a;
   static int h;
   static int i;
   static int j;
   static int k;
   static byte[] c;
   static int l;
   static int m;
   static int n;
   static int o;
   static int p;
   private static int r;
   static int q;

   public static void a(int var0, int var1, int var2) {
      if (var0 >= 0 && var0 < j && var1 >= 0 && var1 < k) {
         c[var0 + j * var1] = (byte)(c[var0 + j * var1] | (byte)var2);
      }
   }

   public static int a(int var0, int var1, int var2, int var3, int var4, boolean var5, int var6) {
      var6--;
      int var7 = Math.max(Math.abs(var2), Math.abs(var3));
      byte var8 = 2;
      byte var9 = 1;

      while (var7 > b) {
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
            if (((var13 = c[p]) & var4) > 0) {
               return var14;
            }

            if (var5) {
               p++;
               r = r + b;
            } else {
               p = p + j;
               q = q + c;
            }

            if (p >= c.length) {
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
      if ((var2 = (var4 = var1 > 0 ? var1 * f >> 16 : 0) * j + var3) >= c.length) {
         var2 = 0;
      }

      r = var3 * b;
      q = var4 * c;
      return var3 < j && var4 < k ? var2 : 0;
   }
}
