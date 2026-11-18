import javax.microedition.lcdui.Graphics;

public final class p extends h {
   private final g a;
   private final short a;
   private final short b;
   private final short c;
   private final short d;
   private final short e;

   p(g var1, int var2, int[] var3) {
      this.a = var1;
      this.a = (short)var2;
      this.b = (short)var3[0];
      this.c = (short)var3[1];
      this.d = (short)var3[2];
      this.e = (short)var3[3];
   }

   public final int a(int var1) {
      return (var1 & 2) != 0 ? -(this.b + this.d) : this.b;
   }

   public final int b(int var1) {
      return (var1 & 1) != 0 ? -(this.c + this.e) : this.c;
   }

   public final int c(int var1) {
      return this.d;
   }

   public final int d(int var1) {
      return this.e;
   }

   public final void a(Graphics var1, int var2, int var3, int var4) {
      this.a.a(var1, this.a, var2, var3, var4);
   }
}
