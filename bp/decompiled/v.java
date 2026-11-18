import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class v {
   private final boolean a;
   private final int a;
   private final int b;
   private int c;
   private int d;
   private Image a;
   private Graphics a;
   private int e;
   private int f;
   private boolean b;
   private int g;
   private short[] a;
   private final boolean c;
   private Image b;
   private char[] a;
   private char[] b;
   private int h;
   private int i;
   private int j;
   private h[] a;
   private int[] a;
   private int[] b;
   private int k;
   private boolean d;
   private boolean e;
   private int[] c;

   public static v a(int var0, int var1) {
      return new v(false, false, var0, var1);
   }

   private v(boolean var1, boolean var2, int var3, int var4) {
      this.a = var1;
      this.a = var3;
      this.b = var4;
      if (var1 && this.a == null) {
         this.a = Image.createImage(var3, var4);
         this.a = this.a.getGraphics();
      }

      this.c = false;
   }

   public final void a(int var1, int var2) {
      this.c = var1;
      this.d = var2;
   }

   public final void a(Graphics var1) {
      if (this.a) {
         Graphics var11 = var1;
         v var9 = this;
         v var2 = this;
         if (this.b) {
            var2.b = false;
            var2.e = var2.c - var2.a;
            var2.f = var2.d - var2.b;
         }

         if (var2.e != var2.c || var2.f != var2.d) {
            int var3 = var2.c;
            int var4 = Math.min(var2.a, Math.abs(var2.e - var2.c));
            if (var2.e < var2.c) {
               var3 += var2.a - var4;
            }

            var2.e = var2.c;
            int var5 = var2.d;
            int var6 = Math.min(var2.b, Math.abs(var2.f - var2.d));
            if (var2.f < var2.d) {
               var5 += var2.b - var6;
            }

            var2.f = var2.d;
            if (var4 == var2.a && var6 == var2.b) {
               var2.a(var2.c, var2.d, var4, var6);
            } else {
               if (var4 > 0) {
                  var2.a(var3, var2.d, var4, var2.b);
               }

               if (var6 > 0) {
                  var2.a(var2.c, var5, var2.a, var6);
               }
            }
         }

         Graphics var15 = var11;
         v var13 = var9;
         int var17 = var9.c % var13.a;
         int var19 = var13.d % var13.b;
         if (var17 == 0) {
            if (var19 == 0) {
               s.a(var13.a, 0, 0, var13.a, var13.b, var15, 0, 0);
            } else {
               int var21 = var13.b - var19;
               s.a(var13.a, 0, var19, var13.a, var21, var15, 0, 0);
               s.a(var13.a, 0, 0, var13.a, var19, var15, 0, var21);
            }
         } else {
            if (var19 != 0) {
               int var23 = var13.b - var19;
               int var7 = var13.a - var17;
               s.a(var13.a, var17, var19, var7, var23, var15, 0, 0);
               s.a(var13.a, 0, var19, var17, var23, var15, var7, 0);
               s.a(var13.a, var17, 0, var7, var19, var15, 0, var23);
               s.a(var13.a, 0, 0, var17, var19, var15, var7, var23);
               return;
            }

            int var22 = var13.a - var17;
            s.a(var13.a, var17, 0, var22, var13.b, var15, 0, 0);
            s.a(var13.a, 0, 0, var17, var13.b, var15, var22, 0);
         }
      } else {
         Graphics var12 = var1;
         v var10 = this;
         int var14 = this.c;
         int var16 = var10.d;
         int var18 = 0;
         int var20 = 0;
         int var24 = var10.a;
         int var25 = var10.b;
         int var8;
         if ((var8 = var12.getClipX()) > 0) {
            var14 += var8;
            var24 -= var8;
            var18 = var8;
         }

         int var26;
         if ((var26 = var18 + var24 - (var8 + var12.getClipWidth())) > 0) {
            var24 -= var26;
         }

         int var27;
         if ((var27 = var12.getClipY()) > 0) {
            var16 += var27;
            var25 -= var27;
            var20 = var27;
         }

         int var28;
         if ((var28 = var20 + var25 - (var27 + var12.getClipHeight())) > 0) {
            var25 -= var28;
         }

         if (var24 > 0 && var25 > 0) {
            var10.a(var12, var14, var16, var18, var20, var24, var25);
         }
      }
   }

   private void a(int var1, int var2, int var3, int var4) {
      int var5 = var1 % this.a;
      int var6 = var2 % this.b;
      int var7 = var5 + var3 - this.a;
      int var8 = var6 + var4 - this.b;
      if (var7 <= 0) {
         if (var8 <= 0) {
            this.a(this.a, var1, var2, var5, var6, var3, var4);
         } else {
            int var15 = var4 - var8;
            this.a(this.a, var1, var2, var5, var6, var3, var15);
            int var11 = var2 + var15;
            this.a(this.a, var1, var11, var5, 0, var3, var8);
         }
      } else {
         int var14 = var3 - var7;
         if (var8 <= 0) {
            this.a(this.a, var1, var2, var5, var6, var14, var4);
            int var9 = var1 + var14;
            this.a(this.a, var9, var2, 0, var6, var7, var4);
         } else {
            int var16 = var4 - var8;
            this.a(this.a, var1, var2, var5, var6, var14, var16);
            int var12 = var2 + var16;
            this.a(this.a, var1, var12, var5, 0, var14, var8);
            int var10 = var1 + var14;
            this.a(this.a, var10, var12, 0, 0, var7, var8);
            int var13 = var12 - var16;
            this.a(this.a, var10, var13, 0, var6, var7, var16);
         }
      }
   }

   private void a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (this.a != null) {
         int var15 = var7;
         int var14 = var6;
         int var13 = var5;
         int var12 = var4;
         int var11 = var3;
         int var10 = var2;
         Graphics var9 = var1;
         v var8 = this;
         int var16;
         int var17 = (var16 = (var10 + var14 - 1) / var8.h) - var10 / var8.h;
         int var18 = (var11 + var15 - 1) / var8.i;
         int var52 = var16 + var18 * var8.g;
         int var55 = var18 - var11 / var8.i;
         int var35 = var10 % var8.h;
         int var39 = var11 % var8.i;
         int var19 = var35;
         int var20 = var39;
         int var21;
         if ((var21 = -(var35 + var14) % var8.h) < 0) {
            var21 += var8.h;
         }

         int var22;
         if ((var22 = -(var39 + var15) % var8.i) < 0) {
            var22 += var8.i;
         }

         int var36 = var12 - var35 + var8.h * var17;
         int var40 = var13 - var39 + var8.i * var55;

         for (int var50 = var55; var50 >= 0; var50--) {
            for (int var47 = var17; var47 >= 0; var47--) {
               while (var52 < 0) {
                  var52 += var8.a.length;
               }

               while (var52 >= var8.a.length) {
                  var52 -= var8.a.length;
               }

               short var23;
               int var61;
               if ((var61 = (var23 = var8.a[var52--]) & 4095) > 0) {
                  var61--;
                  int var42 = 0;
                  int var44 = 0;
                  int var24 = 0;
                  int var25 = 0;
                  if (var47 == 0) {
                     var42 = var19;
                  }

                  if (var47 == var17) {
                     var24 = var21;
                  }

                  if (var50 == 0) {
                     var44 = var20;
                  }

                  if (var50 == var55) {
                     var25 = var22;
                  }

                  if (!var8.c) {
                     var9.drawRegion(
                        var8.b,
                        var8.a[var61] + var42,
                        var8.b[var61] + var44,
                        var8.h - var42 - var24,
                        var8.i - var44 - var25,
                        0,
                        var36 + var42,
                        var40 + var44,
                        20
                     );
                  }
               }

               var36 -= var8.h;
            }

            var52 += var17 + 1 - var8.g;
            var36 += var8.h * (var17 + 1);
            var40 -= var8.i;
         }
      }

      if (this.j > 0) {
         Graphics var51 = var1;
         int var48 = var7;
         int var45 = var6;
         int var43 = var5;
         int var41 = var4;
         int var37 = var3;
         int var33 = var2;
         v var32 = this;
         int var53 = var51.getClipX();
         int var54 = var51.getClipY();
         int var56 = var51.getClipWidth();
         int var57 = var51.getClipHeight();
         var51.setClip(var41, var43, var45, var48);
         if (var32.d) {
            s.a(var32.b, var32.j);
            var32.d = false;
         }

         int var46 = var45 + var33;
         int var49 = var48 + var37;
         int var58 = var32.e ? var49 : var46;
         int var59 = 0;
         int var60 = (var32.e ? var37 : var33) - var32.k << 16;

         int var62;
         for (int var64 = s.a(var32.b, var32.j - 1, var60); var64 < var32.j && (var62 = var32.b[var64]) >> 16 < var58; var64++) {
            int var63 = var62 & 65535;
            int var66;
            int var26 = (var66 = var32.a[var63]) >> 17;
            int var67 = (short)(var66 >> 1) >> 1;
            if (var26 < var46 && var67 < var49) {
               h var28 = var32.a[var63];
               int var30 = var32.a[var63] & 3;
               if (var33 < var26 + var28.c(var30) && var37 < var67 + var28.d(var30)) {
                  var32.c[var59++] = var63;
               }
            }
         }

         s.a(var32.c, var59);
         int var34 = var33 - var41;
         int var38 = var37 - var43;

         for (int var65 = 0; var65 < var59; var65++) {
            int var68 = var32.c[var65];
            h var27 = var32.a[var68];
            int var29;
            int var31 = (var29 = var32.a[var68]) & 3;
            var27.a(var51, (var29 >> 17) - var27.a(var31) - var34, ((short)(var29 >> 1) >> 1) - var27.b(var31) - var38, var31);
         }

         var51.setClip(var53, var54, var56, var57);
      }
   }

   public final void a(int var1, int var2, Image var3, int var4, int var5) {
      v var6 = this;
      this.a = null;
      if (!var6.c) {
         var6.b = null;
         var6.a = null;
         var6.b = null;
      }

      this.g = var1;
      this.a = new short[var1 * var2];
      this.h = var4;
      this.i = var5;
      int var11 = var3.getWidth();
      int var13 = var3.getHeight();
      int var7 = var11 / this.h * (var13 / this.i);
      int var12 = var11 - this.h;
      int var14 = var13 - this.i;
      if (!this.c) {
         this.b = var3;
         this.a = new char[var7];
         this.b = new char[var7];
         int var8 = 0;

         for (int var9 = 0; var9 <= var14; var9 += this.i) {
            for (int var10 = 0; var10 <= var12; var10 += this.h) {
               this.a[var8] = (char)var10;
               this.b[var8] = (char)var9;
               var8++;
            }
         }
      }
   }

   public final void a(int var1, int var2, int var3) {
      this.a[var2 * this.g + var1] = (short)var3;
      this.b = true;
   }

   public final void a(int var1, boolean var2) {
      this.j = 0;
      this.a = null;
      this.a = null;
      this.b = null;
      this.k = 0;
      this.d = true;
      this.c = null;
      this.b = true;
      if (var1 > 0) {
         this.e = var2;
         this.a = new h[var1];
         this.a = new int[var1];
         this.b = new int[var1];
         this.c = new int[var1];
      }
   }

   public final void a(h var1, int var2, int var3, int var4) {
      this.a[this.j] = var1;
      int var5 = var2 + var1.a(0);
      int var6 = var3 + var1.b(0);
      this.a[this.j] = var5 << 17 | var6 << 17 >>> 15;
      this.b[this.j] = (this.e ? var6 : var5) << 16 | this.j;
      this.k = Math.max(this.k, this.e ? var1.d(0) : var1.c(0));
      this.j++;
   }
}
