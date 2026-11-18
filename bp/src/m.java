import javax.microedition.lcdui.Graphics;

public final class m {
   // $VF: renamed from: a char[]
   private char[] a_Ac;
   // $VF: renamed from: a int[][]
   private int[][] a_AAi;
   // $VF: renamed from: a short
   private short a_s;
   private short b;

   public static m a(g var0, int var1, int var2, int var3) {
      m var4 = new m();
      int var5 = var0.a();
      var4.a_Ac = new char[var5];
      var4.a_AAi = a(var4.a_AAi);
      var4.a_s = (short)var1;
      var4.b = (short)var2;
      boolean var6 = false;
      int var7 = 0;
      int[] var8 = new int[800];

      for (int var9 = 0; var9 < var5; var9++) {
         int var16 = var0.a(var9, 0, var8) << 2;
         int var10 = 0;
         int var13 = -1;
         int var15 = -1;

         while (var10 < var16) {
            int var11 = var8[var10];
            if (var13 < 0 && var11 == var4.a_s) {
               var13 = var10;
            }

            if (var15 < 0 && var11 == var4.b) {
               var15 = var10;
            }

            if (var13 >= 0 && var15 >= 0) {
               var7++;
               var4.a_AAi = a(var4.a_AAi);
               var4.a_AAi[var7] = new int[var15 - var13 + 4 >> 2];
               int var18 = var13 + 4;

               for (int var12 = 0; var18 < var15; var12++) {
                  int var19 = var8[var18];
                  int var14 = var8[var18 + 1];
                  int var17 = var8[var18 + 2];
                  int var20 = var19 == var3 ? 1 : 0;
                  var4.a_AAi[var7][var12] = var4.a_AAi[var7][var12] | (var20 & 3) << 30;
                  var4.a_AAi[var7][var12] = var4.a_AAi[var7][var12] | var14 << 17 >>> 2;
                  var4.a_AAi[var7][var12] = var4.a_AAi[var7][var12] | var17 << 17 >>> 17;
                  var18 += 4;
               }

               var4.a_Ac[var9] = (char)var7;
               break;
            }

            var10 += 4;
         }
      }

      return var4;
   }

   public final void a(Graphics var1, s var2, int var3, int var4, int var5, int var6, int var7) {
      if (this.a_Ac[var3] > 0) {
         int var15 = 0;
         int[] var14;
         int[] var10000 = var14 = this.a_AAi[this.a_Ac[var3]];
         var15++;
         int var16;
         int var8 = a(var16 = var10000[0], var6);
         int var9 = b(var16, var6);
         var15++;
         int var17;
         int var10 = a(var17 = var14[1], var6);
         int var11 = b(var17, var6);
         var1.setColor(var7 & 16777215);

         while (var15 < var14.length) {
            int var18;
            int var13 = (var18 = var14[var15++]) >>> 30;
            int var22 = a(var18, var6);
            int var19 = b(var18, var6);
            s.a(var1, var4 + var8, var5 + var9, var4 + var10, var5 + var11, var4 + var22, var5 + var19, var7 >>> 24);
            if (var13 == 1) {
               int var20;
               var8 = a(var20 = var14[var15++], var6);
               var9 = b(var20, var6);
               int var21;
               var10 = a(var21 = var14[var15++], var6);
               var11 = b(var21, var6);
            } else {
               var8 = var10;
               var9 = var11;
               var10 = var22;
               var11 = var19;
            }
         }
      }
   }

   private static int[][] a(int[][] var0) {
      if (var0 == null) {
         var0 = new int[0][];
      }

      int[][] var1 = new int[var0.length + 1][];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      return var1;
   }

   private static int a(int var0, int var1) {
      return g.a(var0 << 2 >> 17, 0, 0, 0, var1);
   }

   private static int b(int var0, int var1) {
      return g.b(0, var0 << 17 >> 17, 0, 0, var1);
   }
}
