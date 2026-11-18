public final class a extends o {
   // $VF: renamed from: a byte
   public byte a_b;
   // $VF: renamed from: a int
   public int a_i;
   // $VF: renamed from: b int
   public int b_i;
   // $VF: renamed from: c int
   public int c_i;
   // $VF: renamed from: d int
   public int d_i;
   // $VF: renamed from: e int
   public int e_i;
   // $VF: renamed from: f int
   public int f_i;
   // $VF: renamed from: g int
   public int g_i;
   int h;
   // $VF: renamed from: a int[]
   int[] a_Ai = new int[10];
   // $VF: renamed from: a boolean
   public boolean a_z;
   public int i;
   public int j;
   public int k;
   public int l;
   // $VF: renamed from: b boolean
   public boolean b_z;
   public int m;
   // $VF: renamed from: c boolean
   public boolean c_z;
   // $VF: renamed from: b byte
   public byte b_b;
   // $VF: renamed from: a short
   public short a_s;
   // $VF: renamed from: b short
   public short b_s;
   // $VF: renamed from: c short
   public short c_s;
   // $VF: renamed from: d short
   public short d_s;
   // $VF: renamed from: d boolean
   public boolean d_z;
   // $VF: renamed from: e boolean
   public boolean e_z;
   // $VF: renamed from: e short
   public short e_s;
   // $VF: renamed from: f short
   public short f_s;
   // $VF: renamed from: f boolean
   public boolean f_z;
   // $VF: renamed from: g boolean
   public boolean g_z;
   // $VF: renamed from: a u
   u a_Lu = new u();
   public int n;
   // $VF: renamed from: a c
   c a_Lc;

   public final void a(boolean var1) {
      this.b_z = var1;
      this.e(this.b_z ? 0 : 2);
   }

   // $VF: renamed from: a () void
   public final void a_v() {
      int[] var1 = this.a_Ai;
      this.h = this.a(var1, -1);
   }

   // $VF: renamed from: b () void
   public final void b_v() {
      this.b_i = super.g_s - this.e_i;
      this.c_i = super.h - this.f_i;
   }

   // $VF: renamed from: a (int) boolean
   public final boolean a_z(int var1) {
      if (this.e_s > 0) {
         this.e_s = (short)(this.e_s - var1);
         if (this.e_s <= 0) {
            this.e_s = 0;
         } else {
            var1 = 0;
         }
      }

      if (this.f_s > 0) {
         this.f_s = (short)(this.f_s - var1);
         if (this.f_s <= 0) {
            this.f_s = 0;
         }
      }

      return super.a_z(var1);
   }

   // $VF: renamed from: a (int) void
   public final void a_v(int var1) {
      this.i = var1;
      super.a_v(var1);
   }
}
