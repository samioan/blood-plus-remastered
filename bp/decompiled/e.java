public final class e {
   public static int a;
   public static int b;
   public static int c;
   public static int d;
   public static int e;
   public static int f;
   public static int g;
   public static int h;
   public static int i;
   public static int j;
   public static boolean a;
   public static int k;
   public static int l;
   public static boolean b;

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
      if (!b) {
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

      if (a) {
         e = c - a;
         f = d - b;
         if (e != 0 || f != 0) {
            l = k;
            return;
         }
      } else {
         a = c;
         b = d;
      }
   }
}
