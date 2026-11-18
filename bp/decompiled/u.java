public final class u {
   private byte[][] a;
   private boolean[] a = new boolean[16];
   private int a = 0;

   public final int a() {
      if (this.a == null) {
         return -1;
      }

      int var1 = -1;

      for (int var2 = 15; var2 >= 0; var2--) {
         if (this.a[var2] && this.a[this.a][var2] > 0) {
            byte var4 = this.a[this.a][var2];
            this.a = var4;
            var1 = this.a;
            break;
         }
      }

      for (int var5 = 15; var5 >= 0; var5--) {
         this.a[var5] = false;
      }

      return var1;
   }

   public final void a(int var1) {
      this.a = var1;
   }

   public final int b() {
      return this.a;
   }

   public final void b(int var1) {
      this.a[var1] = true;
   }

   public final void a(byte[][] var1) {
      this.a = var1;
   }
}
