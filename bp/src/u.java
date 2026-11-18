public final class u {
   // $VF: renamed from: a byte[][]
   private byte[][] a_AAb;
   // $VF: renamed from: a boolean[]
   private boolean[] a_Az = new boolean[16];
   // $VF: renamed from: a int
   private int a_i = 0;

   public final int a() {
      if (this.a_AAb == null) {
         return -1;
      }

      int var1 = -1;

      for (int var2 = 15; var2 >= 0; var2--) {
         if (this.a_Az[var2] && this.a_AAb[this.a_i][var2] > 0) {
            byte var4 = this.a_AAb[this.a_i][var2];
            this.a_i = var4;
            var1 = this.a_i;
            break;
         }
      }

      for (int var5 = 15; var5 >= 0; var5--) {
         this.a_Az[var5] = false;
      }

      return var1;
   }

   public final void a(int var1) {
      this.a_i = var1;
   }

   public final int b() {
      return this.a_i;
   }

   public final void b(int var1) {
      this.a_Az[var1] = true;
   }

   public final void a(byte[][] var1) {
      this.a_AAb = var1;
   }
}
