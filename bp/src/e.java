public final class e {
   // $VF: renamed from: a int
   public static int a_i;
   // $VF: renamed from: b int
   public static int b_i;
   public static int c;
   public static int d;
   public static int e;
   public static int f;
   public static int g;
   public static int h;
   public static int i;
   public static int j;
   // $VF: renamed from: a boolean
   public static boolean a_z;
   public static int k;
   public static int l;
   // $VF: renamed from: b boolean
   public static boolean b_z;

   public static void a(int var0, int var1, int var2, int var3) {
      g = var0;
      h = var2;
      i = var1;
      j = var3;
      a(c, d);
   }

   public static void a(int var0, int var1) {
      c = var0;
      d = var1;
      if (!b_z) {
         if (c > i) {
            c = i;
         }

         if (c < g) {
            c = g;
         }

         if (d > j) {
            d = j;
         }

         if (d < h) {
            d = h;
         }
      }

      if (a_z) {
         e = c - a_i;
         f = d - b_i;
         if (e != 0 || f != 0) {
            l = k;
            return;
         }
      } else {
         a_i = c;
         b_i = d;
      }
   }
}
