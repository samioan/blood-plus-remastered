import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

public final class r {
   // $VF: renamed from: a r
   private static r a_Lr;
   // $VF: renamed from: a int
   private static int a_i = -1;
   // $VF: renamed from: a int[]
   static int[] a_Ai;
   // $VF: renamed from: b byte[]
   private static byte[] b_Ab;
   // $VF: renamed from: a byte[]
   protected static byte[] a_Ab;
   // $VF: renamed from: a boolean[]
   private static boolean[] a_Az;
   // $VF: renamed from: b int
   private static int b_i;

   private r() {
   }

   // $VF: renamed from: a (int) j[]
   public static j[] a_ALj(int var0) {
      return a_ALj(var0, null);
   }

   // $VF: renamed from: a (int, byte[]) j[]
   public static j[] a_ALj(int var0, byte[] var1) {
      j[] var13;
      try {
         DataInputStream var11;
         char var2 = (var11 = a_LDataInputStream(var0)).readChar();
         var11.readByte();
         boolean var3 = false;
         byte[] var4 = new byte[var11.readShort() - 4];
         char var5 = var11.readChar();
         char var6 = var11.readChar();
         var11.readFully(var4);
         if (a_Az == null) {
            a_Az = new boolean[17];
         }

         int var22 = var6 & 4095;

         for (int var16 = 0; var16 < 16; var16++) {
            a_Az[var16] = (var5 >> var16 & 1) == 0;
         }

         int var20 = 5;
         int var17 = 0;
         int[] var12 = new int[10];

         for (int var7 = 0; var7 < 3; var7++) {
            for (int var8 = 0; var8 < (var7 != 0 ? 4 : 2); var8++) {
               var12[var17++] = a_Az[var7] ? (a_Az[var20++] ? 2 : 1) : 0;
            }
         }

         Image var23 = a_LImage(var2, var1);
         short[] var24 = new short[10];
         j[] var14 = new j[var22];

         for (int var15 = 0; var15 < var22; var15++) {
            var14[var15] = new j(var23);
            int var18 = 0;

            for (int var21 = 0; var21 < var24.length; var21++) {
               int var9 = 0;
               int var10;
               if ((var10 = var12[var21] - 1) >= 0) {
                  int var19 = var18 + (var15 << var10);
                  if (var10 == 0) {
                     var9 = var4[var19];
                     if (var21 > 1 && var21 != 6 && var21 != 7) {
                        var9 &= 255;
                     }
                  } else {
                     var9 = (var4[var19] & 255) << 8 | var4[var19 + 1] & 255;
                  }

                  var18 = var19 + (var22 - var15 << var10);
               }

               var24[var21] = (short)var9;
            }

            var14[var15].a(var24);
         }

         var13 = var14;
      } catch (Exception var26) {
         var13 = null;
      }

      return var13;
   }

   // $VF: renamed from: a (int) javax.microedition.lcdui.Image
   public static Image a_LImage(int var0) {
      return a_LImage(var0, null);
   }

   // $VF: renamed from: a (int, byte[]) javax.microedition.lcdui.Image
   private static Image a_LImage(int var0, byte[] var1) {
      Object var2 = null;
      a_v(var0);
      int var5;
      int var3 = a_i(var5 = var0 & 1023);
      a(b_Ab, var3, var1);
      int var4 = a_Ai[var5];
      int var8 = var3;
      byte[] var6 = b_Ab;
      Image var9 = Image.createImage(b_Ab, var8, var4);
      a(b_Ab, var3, var1);
      return var9;
   }

   private static void a(byte[] var0, int var1, byte[] var2) {
      if (var2 != null) {
         DataInputStream var3 = a(var0, var1, var0.length - var1);

         try {
            a_i(var3);
            int var6 = 0;
            int var5 = var1 + b_i;

            while (var6 < var2.length) {
               byte var4 = var0[var5];
               var0[var5++] = var2[var6];
               var2[var6++] = var4;
            }

            return;
         } catch (Exception var7) {
         }
      }
   }

   // $VF: renamed from: a (int) byte[]
   public static byte[] a_Ab(int var0) {
      byte[] var1 = null;
      DataInputStream var3 = a_LDataInputStream(var0);

      try {
         int var2;
         if ((var2 = a_i(var3)) >= 0) {
            var1 = new byte[var2 + 4];
            var3.readFully(var1);
         }
      } catch (Exception var4) {
      }

      return var1;
   }

   // $VF: renamed from: a (java.io.DataInputStream) int
   private static int a_i(DataInputStream var0) throws java.io.IOException {
      var0.skip(8L);
      b_i = 8;

      while (true) {
         int var1 = var0.readInt();
         int var2 = var0.readInt();
         b_i += 8;
         if (1347179589 == var2) {
            return var1;
         }

         if (1229278788 == var2) {
            return -1;
         }

         var0.skip(var1 + 4);
         b_i += var1 + 4;
      }
   }

   public static byte[] b(int var0) {
      a_v(var0);
      int var2 = var0 & 1023;
      byte[] var1 = new byte[a_Ai[var2]];
      System.arraycopy(b_Ab, a_i(var2), var1, 0, var1.length);
      return var1;
   }

   // $VF: renamed from: a (int) java.io.DataInputStream
   public static DataInputStream a_LDataInputStream(int var0) {
      a_v(var0);
      int var1 = var0 & 1023;
      return a(b_Ab, a_i(var1), a_Ai[var1]);
   }

   // $VF: renamed from: a (int) int
   private static int a_i(int var0) {
      int var1 = 0;

      while (--var0 >= 0) {
         var1 += a_Ai[var0];
      }

      return var1;
   }

   // $VF: renamed from: a (int) void
   private static void a_v(int var0) {
      int var2;
      if ((var2 = var0 >> 10) != 0 && var2 != a_i) {
         a_z(null);
         if (var2 > 0) {
            try {
               StringBuffer var1;
               (var1 = new StringBuffer(8)).append('/');
               var1.append("RP");
               var1.append(var2);
               String var3 = var1.toString();
               if (a_Lr == null) {
                  a_Lr = new r();
               }

               DataInputStream var10000 = new DataInputStream(a_Lr.getClass().getResourceAsStream(var3));
               DataInputStream var4 = var10000;
               a_z(var10000);
               var4.close();
            } catch (Exception var5) {
            }
         }

         a_i = var2;
      }
   }

   // $VF: renamed from: a (java.io.DataInputStream) boolean
   public static boolean a_z(DataInputStream var0) {
      a_Ai = null;
      a_Ab = null;
      b_Ab = null;
      if (var0 == null) {
         a_i = -1;
         return false;
      }

      a_i = 0;

      boolean var7;
      try {
         int var1 = var0.read();
         int var2 = 1 + (var1 & 1) << 1;
         char var8 = var0.readChar();
         byte[] var3 = new byte[var2 * var8];
         var0.readFully(var3);
         a_Ai = new int[var8];
         int var4 = 0;

         for (int var5 = 0; var5 < var8; var5++) {
            for (int var6 = var2 - 1; var6 >= 0; var6--) {
               a_Ai[var5] = a_Ai[var5] | (255 & var3[var4++]) << (var6 << 3);
            }
         }

         a_Ab = new byte[var8];
         var0.readFully(a_Ab);
         b_Ab = new byte[var0.readInt()];
         var0.readFully(b_Ab);
         var7 = true;
      } catch (Exception var9) {
         var7 = false;
      }

      return var7;
   }

   // $VF: renamed from: a (int) g
   public static g a_Lg(int var0) {
      return g.a_Lg(var0);
   }

   private static DataInputStream a(byte[] var0, int var1, int var2) {
      return new DataInputStream(new ByteArrayInputStream(var0, var1, var2));
   }
}
