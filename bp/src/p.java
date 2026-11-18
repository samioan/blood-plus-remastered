import javax.microedition.lcdui.Graphics;

public final class p extends h {
   // $VF: renamed from: a g
   private final g a_Lg;
   // $VF: renamed from: a short
   private final short a_s;
   private final short b;
   private final short c;
   private final short d;
   private final short e;

   p(g var1, int var2, int[] var3) {
      this.a_Lg = var1;
      this.a_s = (short)var2;
      this.b = (short)var3[0];
      this.c = (short)var3[1];
      this.d = (short)var3[2];
      this.e = (short)var3[3];
   }

   // $VF: renamed from: a (int) int
   public final int a_i(int var1) {
      return (var1 & 2) != 0 ? -(this.b + this.d) : this.b;
   }

   // $VF: renamed from: b (int) int
   public final int b_i(int var1) {
      return (var1 & 1) != 0 ? -(this.c + this.e) : this.c;
   }

   // $VF: renamed from: c (int) int
   public final int c_i(int var1) {
      return this.d;
   }

   // $VF: renamed from: d (int) int
   public final int d_i(int var1) {
      return this.e;
   }

   public final void a(Graphics var1, int var2, int var3, int var4) {
      this.a_Lg.a(var1, this.a_s, var2, var3, var4);
   }
}
