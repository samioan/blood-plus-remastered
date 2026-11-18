import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class j extends h {
   // $VF: renamed from: a javax.microedition.lcdui.Image
   private Image a_LImage;
   // $VF: renamed from: a short
   public short a_s;
   public short b;
   public short c;
   public short d;
   public short e;
   public short f;
   public short g;
   public short h;
   private short i;
   private short j;

   public j(Image var1) {
      this.a_LImage = var1;
   }

   public final void a(short[] var1) {
      this.a_s = var1[0];
      this.b = var1[1];
      this.i = var1[2];
      this.j = var1[3];
      this.c = var1[4];
      this.d = var1[5];
      this.e = var1[6];
      this.f = var1[7];
      this.g = var1[8];
      this.h = var1[9];
   }

   public final void a(Graphics var1, int var2, int var3, int var4) {
      int var11 = var2 + ((var4 & 2) != 0 ? -(this.a_s + this.c) : this.a_s);
      int var12 = var3 + ((var4 & 1) != 0 ? -(this.b + this.d) : this.b);
      int var5 = this.c;
      int var6 = this.d;
      int var7 = this.i;
      int var8 = this.j;
      int var9;
      int var10;
      if ((var10 = (var9 = var1.getClipX()) - var11) > 0) {
         var5 -= var10;
         if ((var4 & 2) == 0) {
            var7 += var10;
         }

         var11 = var9;
      }

      int var13 = var9 + var1.getClipWidth();
      int var16;
      if ((var16 = var11 + var5 - var13) > 0) {
         var5 -= var16;
         if ((var4 & 2) != 0) {
            var7 += var16;
         }
      }

      int var14;
      int var17;
      if ((var17 = (var14 = var1.getClipY()) - var12) > 0) {
         var6 -= var17;
         if ((var4 & 1) == 0) {
            var8 += var17;
         }

         var12 = var14;
      }

      int var15 = var14 + var1.getClipHeight();
      int var18;
      if ((var18 = var12 + var6 - var15) > 0) {
         var6 -= var18;
         if ((var4 & 1) != 0) {
            var8 += var18;
         }
      }

      if (var5 > 0 && var6 > 0) {
         var1.drawRegion(this.a_LImage, var7, var8, var5, var6, var4, var11, var12, 20);
      }
   }

   // $VF: renamed from: a (int) int
   public final int a_i(int var1) {
      return (var1 & 2) != 0 ? -(this.a_s + this.c) : this.a_s;
   }

   // $VF: renamed from: b (int) int
   public final int b_i(int var1) {
      return (var1 & 1) != 0 ? -(this.b + this.d) : this.b;
   }

   // $VF: renamed from: c (int) int
   public final int c_i(int var1) {
      return this.c;
   }

   // $VF: renamed from: d (int) int
   public final int d_i(int var1) {
      return this.d;
   }
}
