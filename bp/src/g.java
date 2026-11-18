import java.io.DataInputStream;
import javax.microedition.lcdui.Graphics;

public final class g {
   // $VF: renamed from: a int
   private int a_i;
   // $VF: renamed from: a j[]
   private j[] a_ALj;
   // $VF: renamed from: a int[]
   int[] a_Ai;
   // $VF: renamed from: a byte[]
   byte[] a_Ab;
   // $VF: renamed from: b int[]
   int[] b_Ai;
   // $VF: renamed from: b char[]
   private char[] b_Ac;
   // $VF: renamed from: c int[]
   private int[] c_Ai;
   private int[] d;
   private int[] e;
   // $VF: renamed from: c char[]
   private char[] c_Ac;
   // $VF: renamed from: a char[]
   char[] a_Ac;
   // $VF: renamed from: a p[]
   private p[] a_ALp;
   // $VF: renamed from: b p[]
   private p[] b_ALp;
   private static int[] f = new int[4];
   // $VF: renamed from: a java.io.DataInputStream
   private static DataInputStream a_LDataInputStream;

   // $VF: renamed from: a (int) p
   final p a_Lp(int var1) {
      if (this.b_ALp == null) {
         this.b_ALp = new p[this.a_Ai.length];
      }

      p var16;
      if ((var16 = this.b_ALp[var1]) == null) {
         int[] var4 = f;
         boolean var17 = false;
         int var3 = var1;
         g var18 = this;
         int var5 = this.a_i(var3);
         int var6 = Integer.MAX_VALUE;
         int var7 = Integer.MAX_VALUE;
         int var8 = Integer.MIN_VALUE;
         int var9 = Integer.MIN_VALUE;
         int var19 = var18.a_Ai[var3] >>> 16;

         for (int var10 = 0; var10 < var5; var10++) {
            int var11;
            int var12 = (var11 = var18.b_Ai[var19 + var10]) >> 22;
            int var13 = var11 << 10 >> 22;
            int var20 = var11 << 20 >> 22;
            p var21;
            int var14 = (var21 = var18.b(var12)).a_i(0);
            int var15 = var21.b_i(0);
            int var22 = var14 + var13;
            int var23 = var15 + var20;
            var6 = Math.min(var6, var22);
            var7 = Math.min(var7, var23);
            var8 = Math.max(var8, var22 + var21.c_i(0));
            var9 = Math.max(var9, var23 + var21.d_i(0));
         }

         var4[0] = var6;
         var4[1] = var7;
         var4[2] = var6 == Integer.MAX_VALUE && var8 == Integer.MIN_VALUE ? 0 : var8 - var6;
         var4[3] = var7 == Integer.MAX_VALUE && var9 == Integer.MIN_VALUE ? 0 : var9 - var7;
         var16 = new p(this, var1, f);
         this.b_ALp[var1] = var16;
      }

      return var16;
   }

   public final p b(int var1) {
      if (this.a_ALp == null) {
         this.a_ALp = new p[this.c_Ai.length];
      }

      p var14;
      if ((var14 = this.a_ALp[var1]) == null) {
         int[] var4 = f;
         boolean var15 = false;
         int var3 = var1;
         g var16 = this;
         int var5;
         int var17;
         int var6 = (var5 = (var17 = this.c_Ai[var3]) >>> 16) + (var17 & 0xFF);
         int var7 = Integer.MAX_VALUE;
         int var8 = Integer.MAX_VALUE;
         int var9 = Integer.MIN_VALUE;
         int var10 = Integer.MIN_VALUE;

         while (var5 < var6) {
            int var18;
            int var12 = (var18 = var16.d[var5++]) & 3;
            j var11;
            int var13 = (var11 = var16.a_ALj[var18 >>> 22]).a_s + (var18 << 10 >> 22);
            int var19 = var11.b + (var18 << 20 >> 22);
            if ((var12 & 2) != 0) {
               var13 = -(var13 + var11.c);
            }

            if ((var12 & 1) != 0) {
               var19 = -(var19 + var11.d);
            }

            var7 = Math.min(var7, var13);
            var8 = Math.min(var8, var19);
            var9 = Math.max(var9, var13 + var11.c);
            var10 = Math.max(var10, var19 + var11.d);
         }

         var4[0] = var7;
         var4[1] = var8;
         var4[2] = var7 == Integer.MAX_VALUE && var9 == Integer.MIN_VALUE ? 0 : var9 - var7;
         var4[3] = var8 == Integer.MAX_VALUE && var10 == Integer.MIN_VALUE ? 0 : var10 - var8;
         var14 = new p(this, var1, f);
         this.a_ALp[var1] = var14;
      }

      return var14;
   }

   public final int a(int var1, int var2, int[] var3, int var4) {
      int var5 = this.b_Ac[var1];
      int var13 = this.c_Ai[var1] >> 8 & 0xFF;
      int var6 = var5 + var13;
      int var7 = 0;
      int var8 = 0;

      while (var5 < var6 && var8 + 4 < var3.length) {
         int var14;
         int var9 = (var14 = this.e[var5]) >> 21;
         int var10 = var14 << 11 >> 21;
         int var11 = var14 & 1023;
         char var15;
         int var12 = (var15 = this.c_Ac[var5++]) >> 6;
         int var16 = var15 & '?';
         if (var4 < 0 || var16 == var4) {
            var7++;
            if ((var2 & 2) != 0) {
               var9 = -(var9 + var11);
            }

            if ((var2 & 1) != 0) {
               var10 = -(var10 + var12);
            }

            var3[var8++] = (short)var9;
            var3[var8++] = (short)var10;
            var3[var8++] = (short)var11;
            var3[var8++] = (short)var12;
            var3[var8++] = (short)var16;
         }
      }

      return var7;
   }

   public final int a(int var1, int var2, int[] var3) {
      boolean var4 = false;
      int var9;
      int var5 = (var9 = this.c_Ai[var1]) >>> 16;
      int var11 = var9 & 0xFF;
      int var10 = var5 + var11;
      int var6 = 0;

      while (var5 < var10 && var6 + 3 < var3.length) {
         int var7 = this.d[var5++];
         var3[var6++] = var7 >>> 22;
         int var8 = var7 & 3 ^ var2;
         var3[var6++] = ((var8 & 2) != 0 ? -1 : 1) * (var7 << 10 >> 22);
         var3[var6++] = ((var8 & 1) != 0 ? -1 : 1) * (var7 << 20 >> 22);
         var3[var6++] = var8;
      }

      return var11;
   }

   public final int a() {
      return this.c_Ai.length;
   }

   // $VF: renamed from: a (int) int
   public final int a_i(int var1) {
      return this.a_Ai[var1] & 1023;
   }

   public final void a(Graphics var1, int var2, int var3, int var4, int var5) {
      int var6;
      int var11;
      int var7 = (var6 = (var11 = this.c_Ai[var2]) >>> 16) + (var11 & 0xFF);

      while (var6 < var7) {
         int var12;
         int var8 = (var12 = this.d[var6++]) << 10 >> 22;
         int var9 = var12 << 20 >> 22;
         j var10;
         j var10000 = var10 = this.a_ALj[var12 >>> 22];
         var10000.a_s = (short)(var10000.a_s + var8);
         var10.b = (short)(var10.b + var9);
         var10.a(var1, var3, var4, var12 & 3 ^ var5);
         var10.a_s = (short)(var10.a_s - var8);
         var10.b = (short)(var10.b - var9);
      }
   }

   // $VF: renamed from: a (j[]) void
   public final void a_v(j[] var1) {
      this.a_ALj = var1;
   }

   // $VF: renamed from: a (int) g
   static g a_Lg(int var0) {
      g var1 = new g();

      try {
         a_LDataInputStream = r.a_LDataInputStream(var0);
         var1.a_i = var0;
         a_LDataInputStream.read();
         int var2 = a_LDataInputStream.readChar();
         var1.a_Ai = new int[var2];
         int var6 = a_i(var1.a_Ai);

         for (int var3 = 0; var3 < var2; var3++) {
            var1.a_Ai[var3] = var1.a_Ai[var3] | (63 & c()) << 10;
         }

         var1.a_Ab = new byte[var6];
         var1.b_Ai = new int[var6];

         for (int var11 = 0; var11 < var6; var11++) {
            var2 = b();
            var1.a_Ab[var11] = (byte)var2;
            var1.b_Ai[var11] = var2 >> 8;
         }

         a_v(var1.b_Ai);
         char var12 = a_LDataInputStream.readChar();
         var1.b_Ac = new char[var12];
         var1.c_Ai = new int[var12];
         int var7 = a_i(var1.c_Ai);
         var1.d = new int[var7];
         int var4 = 0;

         for (int var5 = 0; var5 < var7; var5++) {
            if (var4 == 0) {
               var2 = b();
               var4 = 8;
            }

            var4 -= 2;
            var1.d[var5] = 3 & var2 >> var4;
         }

         a_v(var1.d);
         int var8 = 0;

         for (int var13 = 0; var13 < var12; var13++) {
            int var9 = b();
            var1.c_Ai[var13] = var1.c_Ai[var13] | var9 << 8;
            var1.b_Ac[var13] = (char)var8;
            var8 += var9;
         }

         var1.e = new int[var8];
         var1.c_Ac = new char[var8];
         int var14 = 0;

         while (var14 < var8) {
            var1.e[var14++] = c() << 21;
         }

         int var15 = 0;

         while (var15 < var8) {
            int var21 = var15++;
            var1.e[var21] = var1.e[var21] | c() << 21 >>> 11;
         }

         int var16 = 0;

         while (var16 < var8) {
            int var22 = var16++;
            var1.e[var22] = var1.e[var22] | b();
         }

         int var17 = 0;

         while (var17 < var8) {
            var1.c_Ac[var17++] = (char)(b() << 6);
         }

         int var18 = 0;

         while (var18 < var8) {
            int var24 = var18++;
            var1.c_Ac[var24] = (char)(var1.c_Ac[var24] | (char)b());
         }

         char var10 = a_LDataInputStream.readChar();
         var1.a_Ac = new char[var10];

         for (int var19 = 0; var19 < var10; var19++) {
            var1.a_Ac[var19] = (char)b();
         }
      } catch (Exception var20) {
      }

      a_LDataInputStream = null;
      return var1;
   }

   private static int b() throws java.io.IOException {
      int var0;
      return (var0 = a_LDataInputStream.read()) == 255 ? a_LDataInputStream.readChar() : var0;
   }

   private static int c() throws java.io.IOException {
      byte var0;
      return (var0 = a_LDataInputStream.readByte()) == -128 ? a_LDataInputStream.readShort() : var0;
   }

   // $VF: renamed from: a (int[]) int
   private static int a_i(int[] var0) throws java.io.IOException {
      int var1 = 0;
      int var2 = 0;

      while (var2 < var0.length) {
         int var3 = b();
         var0[var2++] = var1 << 16 | var3;
         var1 += var3;
      }

      return var1;
   }

   // $VF: renamed from: a (int[]) void
   private static void a_v(int[] var0) throws java.io.IOException {
      int var1 = var0.length;
      int var2 = 0;

      while (var2 < var1) {
         var0[var2++] |= b() << 22;
      }

      int var3 = 0;

      while (var3 < var1) {
         var0[var3++] |= c() << 22 >>> 10;
      }

      int var4 = 0;

      while (var4 < var1) {
         var0[var4++] |= c() << 22 >>> 20;
      }
   }

   public static int a(int var0, int var1, int var2, int var3, int var4) {
      int var5;
      if ((var4 & 4) != 0) {
         var5 = (var4 & 1) != 0 ? -var1 : var1;
      } else {
         var5 = (var4 & 2) != 0 ? -var0 : var0;
      }

      return var5;
   }

   public static int b(int var0, int var1, int var2, int var3, int var4) {
      int var5;
      if ((var4 & 4) != 0) {
         var5 = (var4 & 2) != 0 ? -var0 : var0;
      } else {
         var5 = (var4 & 1) != 0 ? -var1 : var1;
      }

      return var5;
   }

   // $VF: renamed from: a (j[]) g
   public final g a_Lg(j[] var1) {
      g var2;
      (var2 = new g()).a_i = this.a_i;
      var2.a_ALj = var1;
      var2.a_Ai = this.a_Ai;
      var2.a_Ab = this.a_Ab;
      var2.b_Ai = this.b_Ai;
      var2.b_Ac = this.b_Ac;
      var2.c_Ai = this.c_Ai;
      var2.d = this.d;
      var2.e = this.e;
      var2.c_Ac = this.c_Ac;
      var2.a_Ac = this.a_Ac;
      return var2;
   }
}
