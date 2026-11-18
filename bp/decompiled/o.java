import javax.microedition.lcdui.Graphics;

public class o extends h {
   private short a;
   private short b;
   private byte a;
   private short c;
   private short d;
   private g a;
   private short e;
   private short f;
   private byte b;
   protected short g;
   protected short h;
   private short i;
   private short j;

   public final int a(int[] var1, int var2) {
      int var3 = 0;
      if (this.a.a(this.a) > 0) {
         var3 = this.a.a(this.d(), this.b, var1, -1);
      }

      return var3;
   }

   public final int a(int[] var1) {
      int var2 = 0;
      if (this.a.a(this.a) > 0) {
         var2 = this.a.a(this.d(), this.b, var1);
      }

      return var2;
   }

   public void a(int var1) {
      this.a = (short)var1;
      this.b = 0;
      this.a = (byte)(this.a.a[var1] << 16 >> 26);
      this.c = 0;
      this.e = 0;
      this.f = 0;
      this.d = 0;
   }

   public final int a() {
      return this.a;
   }

   public final void b(int var1) {
      int var2;
      int var3 = (var2 = this.a.b[(this.a.a[this.a] >>> 16) + var1]) << 10 >> 22;
      int var4 = var2 << 20 >> 22;
      this.b = (short)var1;
      this.c = 0;
      this.e = (short)var3;
      this.f = (short)var4;
      this.d = (short)var1;
   }

   public boolean a(int var1) {
      if (this.a == 0) {
         this.i = this.g;
         this.j = this.h;
         return false;
      }

      int var10 = var1 + (this.c & '\uffff');
      int var2;
      int var3 = (var2 = this.a.a[this.a]) >>> 16;
      int var4;
      if ((var4 = var2 & 1023) == 0) {
         return false;
      }

      short var5 = this.b;
      int var6 = this.b != this.d ? this.a.a[var3 + var5] >> 6 & 3 : 0;

      char var7;
      while (var10 >= (var7 = this.a.a[this.a.a[var3 + this.b] & 63])) {
         var10 -= var7;
         if (++this.b == var4) {
            if (this.a > 0 && --this.a == 0) {
               this.b--;
               var10 = var7;
               break;
            }

            this.b = 0;
            int var11 = this.a.b[var3 + (var4 - 1)];
            this.e = (short)(this.e - (var11 << 10 >> 22));
            this.f = (short)(this.f - (var11 << 20 >> 22));
         }

         int var8;
         if ((var8 = this.a.a[var3 + this.b] >> 6 & 3) >= var6) {
            var6 = var8;
            var5 = this.b;
            if (var8 != 3) {
               continue;
            }
            break;
         }
      }

      int var12;
      int var22 = (var12 = this.a.b[var3 + this.b]) << 10 >> 22;
      int var21 = var12 << 20 >> 22;
      if ((var12 & 3) > 0 && this.a != 0 && (this.b + 1 != var4 || this.a != 1)) {
         int var9;
         int var14;
         int var18;
         if (this.b + 1 == var4) {
            int var13;
            var18 = (var13 = this.a.b[var3 + this.b]) << 10 >> 22;
            var9 = var13 << 20 >> 22;
            var14 = 0;
         } else {
            var18 = 0;
            var9 = 0;
            var14 = this.b + 1;
         }

         int var15 = this.a.b[var3 + var14];
         int var19 = var18 + (var15 << 10 >> 22);
         int var23 = var9 + (var15 << 20 >> 22);
         int var16 = (var10 << 12) / var7;
         var22 += (var19 - var22) * var16 >> 12;
         var21 += (var23 - var21) * var16 >> 12;
      }

      short var17 = (short)(var22 - this.e);
      short var20 = (short)(var21 - this.f);
      this.c = (short)var10;
      this.e = (short)var22;
      this.f = (short)var21;
      this.d = (short)var5;
      this.i = this.g;
      this.j = this.h;
      this.g = (short)(this.g + g.a(var17, var20, 0, 0, this.b));
      this.h = (short)(this.h + g.b(var17, var20, 0, 0, this.b));
      return this.a != 0;
   }

   public final void a(Graphics var1) {
      if (this.a.a(this.a) != 0) {
         this.a.a(var1, this.d(), this.g, this.h, this.b);
      }
   }

   public final void a(Graphics var1, int var2, int var3, int var4) {
      this.g = (short)(this.g + var2);
      this.h = (short)(this.h + var3);
      this.b = (byte)(this.b ^ var4);
      this.a(var1);
      this.g = (short)(this.g - var2);
      this.h = (short)(this.h - var3);
      this.b = (byte)(this.b ^ var4);
   }

   public final int a(int var1) {
      return this.a.a(this.a).a(var1);
   }

   public final int b(int var1) {
      return this.a.a(this.a).b(var1);
   }

   public final int c(int var1) {
      return this.a.a(this.a).c(var1);
   }

   public final int d(int var1) {
      return this.a.a(this.a).d(var1);
   }

   public final int b() {
      return this.g - this.i;
   }

   public final int c() {
      return this.h - this.j;
   }

   public final int d() {
      int var1 = (this.a.a[this.a] >>> 16) + this.d;
      return this.a.b[var1] >>> 22;
   }

   public final int e() {
      return this.g;
   }

   public final void c(int var1) {
      this.g = (short)var1;
   }

   public final int f() {
      return this.h;
   }

   public final void d(int var1) {
      this.h = (short)var1;
   }

   public final int g() {
      return this.b;
   }

   public final void e(int var1) {
      this.b = (byte)var1;
   }

   public final g a() {
      return this.a;
   }

   public final void a(g var1) {
      this.a = var1;
   }
}
