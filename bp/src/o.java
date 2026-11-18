import javax.microedition.lcdui.Graphics;

public class o extends h {
   // $VF: renamed from: a short
   private short a_s;
   // $VF: renamed from: b short
   private short b_s;
   // $VF: renamed from: a byte
   private byte a_b;
   private short c;
   private short d;
   // $VF: renamed from: a g
   private g a_Lg;
   private short e;
   private short f;
   // $VF: renamed from: b byte
   private byte b_b;
   // $VF: renamed from: g short
   protected short g_s;
   protected short h;
   private short i;
   private short j;

   public final int a(int[] var1, int var2) {
      int var3 = 0;
      if (this.a_Lg.a_i(this.a_s) > 0) {
         var3 = this.a_Lg.a(this.d(), this.b_b, var1, -1);
      }

      return var3;
   }

   public final int a(int[] var1) {
      int var2 = 0;
      if (this.a_Lg.a_i(this.a_s) > 0) {
         var2 = this.a_Lg.a(this.d(), this.b_b, var1);
      }

      return var2;
   }

   // $VF: renamed from: a (int) void
   public void a_v(int var1) {
      this.a_s = (short)var1;
      this.b_s = 0;
      this.a_b = (byte)(this.a_Lg.a_Ai[var1] << 16 >> 26);
      this.c = 0;
      this.e = 0;
      this.f = 0;
      this.d = 0;
   }

   // $VF: renamed from: a () int
   public final int a_i() {
      return this.a_s;
   }

   // $VF: renamed from: b (int) void
   public final void b_v(int var1) {
      int var2;
      int var3 = (var2 = this.a_Lg.b_Ai[(this.a_Lg.a_Ai[this.a_s] >>> 16) + var1]) << 10 >> 22;
      int var4 = var2 << 20 >> 22;
      this.b_s = (short)var1;
      this.c = 0;
      this.e = (short)var3;
      this.f = (short)var4;
      this.d = (short)var1;
   }

   // $VF: renamed from: a (int) boolean
   public boolean a_z(int var1) {
      if (this.a_b == 0) {
         this.i = this.g_s;
         this.j = this.h;
         return false;
      }

      int var10 = var1 + (this.c & '\uffff');
      int var2;
      int var3 = (var2 = this.a_Lg.a_Ai[this.a_s]) >>> 16;
      int var4;
      if ((var4 = var2 & 1023) == 0) {
         return false;
      }

      int var5 = this.b_s;
      int var6 = this.b_s != this.d ? this.a_Lg.a_Ab[var3 + var5] >> 6 & 3 : 0;

      char var7;
      while (var10 >= (var7 = this.a_Lg.a_Ac[this.a_Lg.a_Ab[var3 + this.b_s] & 63])) {
         var10 -= var7;
         if (++this.b_s == var4) {
            if (this.a_b > 0 && --this.a_b == 0) {
               this.b_s--;
               var10 = var7;
               break;
            }

            this.b_s = 0;
            int var11 = this.a_Lg.b_Ai[var3 + (var4 - 1)];
            this.e = (short)(this.e - (var11 << 10 >> 22));
            this.f = (short)(this.f - (var11 << 20 >> 22));
         }

         int var8;
         if ((var8 = this.a_Lg.a_Ab[var3 + this.b_s] >> 6 & 3) >= var6) {
            var6 = var8;
            var5 = this.b_s;
            if (var8 != 3) {
               continue;
            }
            break;
         }
      }

      int var12;
      int var22 = (var12 = this.a_Lg.b_Ai[var3 + this.b_s]) << 10 >> 22;
      int var21 = var12 << 20 >> 22;
      if ((var12 & 3) > 0 && this.a_b != 0 && (this.b_s + 1 != var4 || this.a_b != 1)) {
         int var9;
         int var14;
         int var18;
         if (this.b_s + 1 == var4) {
            int var13;
            var18 = (var13 = this.a_Lg.b_Ai[var3 + this.b_s]) << 10 >> 22;
            var9 = var13 << 20 >> 22;
            var14 = 0;
         } else {
            var18 = 0;
            var9 = 0;
            var14 = this.b_s + 1;
         }

         int var15 = this.a_Lg.b_Ai[var3 + var14];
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
      this.i = this.g_s;
      this.j = this.h;
      this.g_s = (short)(this.g_s + g.a(var17, var20, 0, 0, this.b_b));
      this.h = (short)(this.h + g.b(var17, var20, 0, 0, this.b_b));
      return this.a_b != 0;
   }

   public final void a(Graphics var1) {
      if (this.a_Lg.a_i(this.a_s) != 0) {
         this.a_Lg.a(var1, this.d(), this.g_s, this.h, this.b_b);
      }
   }

   public final void a(Graphics var1, int var2, int var3, int var4) {
      this.g_s = (short)(this.g_s + var2);
      this.h = (short)(this.h + var3);
      this.b_b = (byte)(this.b_b ^ var4);
      this.a(var1);
      this.g_s = (short)(this.g_s - var2);
      this.h = (short)(this.h - var3);
      this.b_b = (byte)(this.b_b ^ var4);
   }

   // $VF: renamed from: a (int) int
   public final int a_i(int var1) {
      return this.a_Lg.a_Lp(this.a_s).a_i(var1);
   }

   // $VF: renamed from: b (int) int
   public final int b_i(int var1) {
      return this.a_Lg.a_Lp(this.a_s).b_i(var1);
   }

   // $VF: renamed from: c (int) int
   public final int c_i(int var1) {
      return this.a_Lg.a_Lp(this.a_s).c_i(var1);
   }

   // $VF: renamed from: d (int) int
   public final int d_i(int var1) {
      return this.a_Lg.a_Lp(this.a_s).d_i(var1);
   }

   public final int b() {
      return this.g_s - this.i;
   }

   public final int c() {
      return this.h - this.j;
   }

   public final int d() {
      int var1 = (this.a_Lg.a_Ai[this.a_s] >>> 16) + this.d;
      return this.a_Lg.b_Ai[var1] >>> 22;
   }

   public final int e() {
      return this.g_s;
   }

   // $VF: renamed from: c (int) void
   public final void c_v(int var1) {
      this.g_s = (short)var1;
   }

   public final int f() {
      return this.h;
   }

   // $VF: renamed from: d (int) void
   public final void d_v(int var1) {
      this.h = (short)var1;
   }

   public final int g() {
      return this.b_b;
   }

   public final void e(int var1) {
      this.b_b = (byte)var1;
   }

   // $VF: renamed from: a () g
   public final g a_Lg() {
      return this.a_Lg;
   }

   public final void a(g var1) {
      this.a_Lg = var1;
   }
}
