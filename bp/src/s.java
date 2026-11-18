import java.io.DataInputStream;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public abstract class s extends Canvas implements Runnable {
   // $VF: renamed from: d int
   public static int d_i;
   // $VF: renamed from: a java.lang.String
   public static String a_LString;
   // $VF: renamed from: b java.lang.String
   public static String b_LString;
   // $VF: renamed from: a boolean[]
   public static boolean[] a_Az = new boolean[3];
   // $VF: renamed from: b int[]
   private static int[] b_Ai = new int[]{0, 0, 0};
   // $VF: renamed from: a int[][]
   private static int[][] a_AAi = new int[][]{{-1, -1, -2, -2, -5}, {-1, -2, -1, -2, -5}, {-4, -3, -2, -1, -5}};
   // $VF: renamed from: b int[][]
   private static final int[][] b_AAi = new int[][]{
      {85, 49},
      {117, 49},
      {73, 50},
      {105, 50},
      {119, 50},
      {81, 50},
      {79, 51},
      {111, 51},
      {74, 52},
      {65, 52},
      {106, 52},
      {97, 52},
      {75, 53},
      {75, 53},
      {76, 54},
      {68, 54},
      {108, 54},
      {100, 54},
      {77, 55},
      {109, 55},
      {58, 56},
      {83, 56},
      {115, 56},
      {39, 57},
      {46, 48},
      {44, 42},
      {63, 35},
      {81, -6},
      {113, -6},
      {80, -7},
      {112, -7}
   };
   // $VF: renamed from: b long
   private static long b_j;
   // $VF: renamed from: e int
   public static int e_i = 0;
   // $VF: renamed from: c boolean
   public static boolean c_z;
   // $VF: renamed from: d boolean
   public static boolean d_z;
   // $VF: renamed from: e boolean
   public static boolean e_z = false;
   // $VF: renamed from: a javax.microedition.lcdui.Image
   public static Image a_LImage;
   // $VF: renamed from: f boolean
   public static boolean f_z;
   // $VF: renamed from: g boolean
   public static boolean g_z;
   // $VF: renamed from: a boolean
   private static boolean a_z;
   // $VF: renamed from: f int
   public static int f_i;
   // $VF: renamed from: h boolean
   public static boolean h_z;
   // $VF: renamed from: c java.lang.String
   public static String c_LString = "";
   // $VF: renamed from: i boolean
   public static boolean i_z;
   // $VF: renamed from: b javax.microedition.lcdui.Image
   public static Image b_LImage;
   // $VF: renamed from: a long
   public static long a_j;
   // $VF: renamed from: a java.lang.Thread
   private static Thread a_LThread;
   // $VF: renamed from: c long
   private long c_j;
   // $VF: renamed from: a javax.microedition.midlet.MIDlet
   protected static MIDlet a_LMIDlet;
   // $VF: renamed from: a l
   l a_Ll;
   // $VF: renamed from: c int[]
   private static int[] c_Ai;
   // $VF: renamed from: a java.lang.Object
   private final Object a_LObject = new Object();
   // $VF: renamed from: a byte[]
   public static byte[] a_Ab;
   // $VF: renamed from: b byte[]
   public static byte[] b_Ab;
   // $VF: renamed from: g int
   public static int g_i;
   // $VF: renamed from: h int
   public static int h_i;
   // $VF: renamed from: b boolean
   private boolean b_z;
   // $VF: renamed from: j boolean
   boolean j_z;
   // $VF: renamed from: c byte[]
   private byte[] c_Ab;
   // $VF: renamed from: a char[]
   private char[] a_Ac;
   // $VF: renamed from: a j[]
   private j[] a_ALj;
   // $VF: renamed from: b char[]
   private char[] b_Ac;
   // $VF: renamed from: a javax.microedition.lcdui.Font
   private Font a_LFont = Font.getFont(0, 0, 0);
   // $VF: renamed from: a java.io.DataInputStream
   private DataInputStream a_LDataInputStream;
   // $VF: renamed from: a int
   private int a_i;
   // $VF: renamed from: b int
   private int b_i;
   // $VF: renamed from: a int[]
   public static final int[] a_Ai;
   // $VF: renamed from: d byte[]
   private byte[] d_Ab = new byte[64];
   // $VF: renamed from: e byte[]
   private byte[] e_Ab = new byte[64];
   // $VF: renamed from: k boolean
   private boolean k_z;
   // $VF: renamed from: l boolean
   private boolean l_z;
   // $VF: renamed from: c int
   private int c_i = 10;
   // $VF: renamed from: i int
   private int i_i = 10;
   // $VF: renamed from: j int
   private int j_i = 100;
   // $VF: renamed from: m boolean
   private boolean m_z;
   // $VF: renamed from: n boolean
   private volatile boolean n_z;
   // $VF: renamed from: o boolean
   private volatile boolean o_z;
   // $VF: renamed from: k int
   private int k_i;
   // $VF: renamed from: l int
   private int l_i;
   // $VF: renamed from: m int
   private int m_i;
   // $VF: renamed from: n int
   private int n_i;
   // $VF: renamed from: o int
   private volatile int o_i = -1;
   // $VF: renamed from: p boolean
   private volatile boolean p_z;
   // $VF: renamed from: q boolean
   private volatile boolean q_z;
   // $VF: renamed from: d long
   private volatile long d_j;
   // $VF: renamed from: p int
   private int p_i = 2;

   public abstract void a(Graphics var1);

   // $VF: renamed from: b () void
   public abstract void b_v();

   private static String a(String var0, String var1, String var2) {
      Object var3 = null;
      boolean var4 = false;
      int var5;
      String var6;
      if ((var5 = var0.indexOf(var1)) != -1) {
         var6 = var0.substring(0, var5) + var2 + var0.substring(var5 + var1.length());
      } else {
         var6 = var0;
      }

      return var6;
   }

   // $VF: renamed from: a (byte) void
   public static void a_v(byte var0) {
      b_Ab[h_i] = var0;
      h_i++;
   }

   public static void a(short var0) {
      b_Ab[h_i] = (byte)(var0 >> 8);
      h_i++;
      b_Ab[h_i] = (byte)var0;
      h_i++;
   }

   // $VF: renamed from: a (char) void
   public static void a_v(char var0) {
      a((short)var0);
   }

   // $VF: renamed from: a () byte
   public static byte a_b() {
      return a_Ab[g_i++];
   }

   // $VF: renamed from: a () char
   public static char a_c() {
      return (char)(a_Ab[g_i++] << '\b' | a_Ab[g_i++] & 0xFF);
   }

   public static int a(String var0, int var1) {
      try {
         var1 = Integer.parseInt(var0);
      } catch (Exception var2) {
      }

      return var1;
   }

   public static void a(int[] var0, int var1) {
      int var2 = var1--;

      boolean var3;
      do {
         if (var2 != 1) {
            var2 = var2 * 197 >> 8;
         }

         var3 = false;
         int var4 = var1 - var2;

         for (int var5 = var1; var4 >= 0; var5--) {
            if (var0[var4] > var0[var5]) {
               int var6 = var0[var4];
               var0[var4] = var0[var5];
               var0[var5] = var6;
               var3 = true;
            }

            var4--;
         }
      } while (var3 || var2 > 1);
   }

   // $VF: renamed from: a (int) byte[]
   public static byte[] a_Ab(int var0) {
      RecordStore var5 = null;

      byte[] var1;
      try {
         int var2 = (var5 = RecordStore.openRecordStore(String.valueOf(1), false)).getNumRecords();
         int var3 = 0;

         for (int var4 = 1; var4 <= var2; var4++) {
            var3 += var5.getRecordSize(var4);
         }

         var1 = new byte[var3];
         int var6 = 0;

         for (int var7 = 1; var7 <= var2; var7++) {
            var6 += var5.getRecord(var7, var1, var6);
         }
      } catch (Throwable var9) {
         var1 = null;
      }

      if (var5 != null) {
         try {
            var5.closeRecordStore();
         } catch (Throwable var8) {
         }
      }

      return var1;
   }

   public static boolean a(int var0, byte[] var1) {
      String var7 = String.valueOf(1);
      RecordStore var2 = null;
      boolean var3 = true;

      try {
         String[] var4;
         if ((var4 = RecordStore.listRecordStores()) != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               if (var7.equals(var4[var5])) {
                  RecordStore.deleteRecordStore(var7);
                  break;
               }
            }
         }

         if (var1 != null) {
            var2 = RecordStore.openRecordStore(var7, true);
            int var10 = (var1.length + 786432 - 1) / 786432;
            int var8 = 0;

            for (int var9 = 1; var9 <= var10; var9++) {
               int var6;
               if ((var6 = var1.length - var8) > 786432) {
                  var6 = 786432;
               }

               var2.addRecord(var1, var8, var6);
               var8 += var6;
            }
         }
      } catch (Throwable var12) {
         var3 = false;
      }

      if (var2 != null) {
         try {
            var2.closeRecordStore();
         } catch (Throwable var11) {
         }
      }

      return var3;
   }

   final synchronized void k() {
      if (!this.b_z) {
         this.b_z = true;
         this.j_z = true;
      }
   }

   // $VF: renamed from: a (int) java.lang.String
   public final String a_LString(int var1) {
      if (var1 == 5 && c_LString != null && c_LString.length() > 1) {
         return c_LString.trim();
      }

      char var2 = this.a_Ac[var1];
      int var3 = this.a_Ac[var1 + 1] - var2;
      if (this.a_Ac[0] != 0) {
         var3 -= 2;
      }

      String var4 = null;

      try {
         int var5 = var3;
         char var13 = var2;
         byte[] var12 = this.c_Ab;
         char[] var6 = new char[var5];
         int var7 = 0;
         int var8 = 0;

         int var9;
         while (var7 < var5 && (var9 = var12[var13 + var7] & 255) <= 127) {
            var7++;
            var6[var8++] = (char)var9;
         }

         while (var7 < var5) {
            int var14;
            switch ((var14 = var12[var13 + var7] & 255) >> 4) {
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
                  var7++;
                  var6[var8++] = (char)var14;
               case 8:
               case 9:
               case 10:
               case 11:
               default:
                  break;
               case 12:
               case 13:
                  var7 += 2;
                  byte var10 = var12[var13 + var7 - 1];
                  var6[var8++] = (char)((var14 & 31) << 6 | var10 & 63);
                  break;
               case 14:
                  var7 += 3;
                  byte var15 = var12[var13 + var7 - 2];
                  byte var11 = var12[var13 + var7 - 1];
                  var6[var8++] = (char)((var14 & 15) << 12 | (var15 & 63) << 6 | var11 & 63);
            }
         }

         if ((var4 = new String(var6, 0, var8)).indexOf("%U") != -1) {
            var4 = a(var4, "%U", a_LString);
         }

         if (var4.indexOf("%S") != -1) {
            var4 = a(var4, "%S", b_LString);
         }

         if (var1 == 69) {
            if (g_z) {
               var4 = a(
                  var4 = a(var4, var4.substring(var4.lastIndexOf(10), var4.length()), this.a_LString(231)),
                  var4.substring(var4.indexOf("%D"), var4.indexOf("%D", var4.indexOf("%D") + 1) + 2),
                  this.a_LString(232)
               );
            } else {
               var4 = a(
                  var4,
                  var4.substring(var4.indexOf("%D"), var4.indexOf("%D", var4.indexOf("%D") + 1) + 2),
                  var4.substring(var4.indexOf("%D") + 2, var4.indexOf("%D", var4.indexOf("%D") + 1))
               );
            }
         }

         if (g_z && var1 == 110) {
            if (var4.indexOf("%D") != -1) {
               var4 = a(var4, var4.substring(var4.indexOf("%D"), var4.indexOf("%D", var4.indexOf("%D") + 1) + 2), this.a_LString(232));
            }
         } else if (var4.indexOf("%D") != -1) {
            var4 = a(
               var4,
               var4.substring(var4.indexOf("%D"), var4.indexOf("%D", var4.indexOf("%D") + 1) + 2),
               var4.substring(var4.indexOf("%D") + 2, var4.indexOf("%D", var4.indexOf("%D") + 1))
            );
         }
      } catch (Exception var16) {
      }

      return var4;
   }

   public final void h(int var1) {
      this.c_Ab = null;
      this.a_Ac = null;
      if (var1 != -1) {
         try {
            DataInputStream var2 = r.a_LDataInputStream(var1);
            this.a_Ac = new char[var2.readShort() + 1];
            int var5 = r.a_Ai[var1 & 1023];
            this.c_Ab = new byte[var5 - (this.a_Ac.length << 1)];
            char var6 = 0;

            int var3;
            for (var3 = 0; var3 < this.a_Ac.length - 1; var3++) {
               this.a_Ac[var3] = var6;
               short var4;
               if ((var4 = var2.readShort()) > 0) {
                  var2.readFully(this.c_Ab, var6, var4);
               }

               var6 = (char)(var6 + var4);
            }

            this.a_Ac[var3] = var6;
         } catch (Exception var7) {
         }
      }
   }

   public static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var0.setColor(var7 << 24 | var0.getColor() & 16777215);
      var0.fillTriangle(var1, var2, var3, var4, var5, var6);
   }

   public final void a(j[] var1) {
      this.a_ALj = var1;
      if (this.a_ALj != null && var1[3].h == 255) {
         var1[3].h = 0;
         short var4 = 0;

         for (int var2 = 0; var2 < var1.length; var2++) {
            j var3 = var1[var2];
            var4 = (short)(var4 + (var3.a_s << 8) + (var3.b & '\uffff'));
            var3.a_s = var3.e;
            var3.b = var3.f;
            var3.e = var4;
         }
      }
   }

   // $VF: renamed from: b (int) void
   private void b_v(int var1) {
      if (this.b_Ac == null || this.b_Ac.length < var1) {
         this.b_Ac = new char[var1];
      }
   }

   // $VF: renamed from: a (char) int
   public final int a_i(char var1) {
      this.b_v(1);
      this.b_Ac[0] = var1;
      return this.a(this.b_Ac, 0, 1);
   }

   private int a(char[] var1, int var2, int var3) {
      if (this.a_ALj != null) {
         int var6 = var3 + var2;
         int var4 = 0;

         while (var2 < var6) {
            j var5 = this.a_Lj(var1[var2]);
            var4 += var5 == null ? this.a_ALj[2].h : var5.g;
            var2++;
         }

         return var4;
      } else {
         return var3 == 0 ? 0 : this.a_LFont.charsWidth(var1, var2, var3);
      }
   }

   // $VF: renamed from: a (char) j
   private j a_Lj(char var1) {
      for (int var2 = 0; var2 < this.a_ALj.length; var2++) {
         if ((char)this.a_ALj[var2].e == var1) {
            return this.a_ALj[var2];
         }
      }

      return null;
   }

   // $VF: renamed from: a () int
   public final int a_i() {
      return this.a_ALj != null ? this.a_ALj[0].h : this.a_LFont.getHeight();
   }

   public final void a(Graphics var1, String var2, int var3, int var4, int var5) {
      int var10004 = var2.length();
      int var6 = var5;
      int var20 = var4;
      int var17 = var3;
      int var15 = var10004;
      boolean var8 = false;
      String var13 = var2;
      Graphics var11 = var1;
      s var9 = this;
      this.b_v(var15);

      for (int var7 = 0; var7 < var15; var7++) {
         var9.b_Ac[var7] = var13.charAt(var7 + 0);
      }

      int var24 = var6;
      int var22 = var20;
      int var21 = var17;
      int var18 = var15;
      int var16 = 0;
      char[] var14 = var9.b_Ac;
      Graphics var12 = var11;
      s var10 = var9;
      if ((var24 & 64) != 0) {
         s var23 = var10;
         var22 -= var10.a_ALj != null ? var23.a_ALj[1].h : var23.a_LFont.getBaselinePosition();
      } else if ((var24 & 32) != 0) {
         var22 -= var10.a_i();
      }

      if ((var24 & 9) != 0) {
         var21 -= var10.a(var14, 0, var18) >> (var24 & 1);
      }

      if (var10.a_ALj != null) {
         for (int var19 = var18; var16 < var19; var16++) {
            j var25;
            if ((var25 = var10.a_Lj(var14[var16])) != null) {
               var25.a(var12, var21, var22, 0);
               var21 += var25.g;
            } else {
               var21 += var10.a_ALj[2].h;
            }
         }
      } else if (var18 != 0) {
         if (var12.getFont() != var10.a_LFont) {
            var12.setFont(var10.a_LFont);
         }

         var12.drawChars(var14, 0, var18, var21, var22, 20);
      }
   }

   public static void a(Image var0, int var1, int var2, int var3, int var4, Graphics var5, int var6, int var7) {
      byte var11 = 20;
      int var34 = var7;
      int var31 = var6;
      boolean var12 = false;
      int var26 = var4;
      int var19 = var3;
      int var17 = var2;
      int var15 = var1;
      Image var14 = var0;
      Graphics var13 = var5;
      int var8 = var19;
      int var9 = var26;
      int var16 = var15;
      int var18 = var17;
      int var32 = var31;
      int var35 = var34;
      int var10 = var19;
      byte var20 = 20;
      int var33 = var32 + ((20 & 8) != 0 ? -var10 : ((var20 & 1) != 0 ? -var10 / 2 : 0));
      int var37 = var26;
      byte var21 = 20;
      int var36 = var35 + ((20 & 32) != 0 ? -var37 : ((var21 & 2) != 0 ? -var37 / 2 : 0));
      int var22;
      int var27;
      if ((var27 = (var22 = var13.getClipX()) - var33) > 0) {
         var8 -= var27;
         var16 += var27;
         var33 = var22;
      }

      int var23 = var22 + var13.getClipWidth();
      int var28;
      if ((var28 = var33 + var8 - var23) > 0) {
         var8 -= var28;
      }

      int var24;
      int var29;
      if ((var29 = (var24 = var13.getClipY()) - var36) > 0) {
         var9 -= var29;
         var18 += var29;
         var36 = var24;
      }

      int var25 = var24 + var13.getClipHeight();
      int var30;
      if ((var30 = var36 + var9 - var25) > 0) {
         var9 -= var30;
      }

      if (var8 > 0 && var9 > 0) {
         var13.drawRegion(var14, var16, var18, var8, var9, 0, var33, var36, 20);
      }
   }

   public static void a(byte[] var0) {
      byte[] var12 = var0;
      int var1 = var0.length - 4;
      byte[] var2;
      (var2 = new byte[var1 + 4])[0] = 80;
      var2[1] = 76;
      var2[2] = 84;
      var2[3] = 69;
      System.arraycopy(var12, 0, var2, 4, var1);
      int var3 = var2.length;
      boolean var13 = false;
      byte[] var14 = var2;
      int var5 = var3;
      byte var4 = 0;
      byte[] var17 = var14;
      int var15 = -1;
      if (c_Ai == null) {
         c_Ai = new int[256];
         String var6 = "Ѐ\u0000\u0000\u0000\u0000w\u00070\u0016n\u000ea,\u0019\tQ:\u0007mD\u0019pjt\u000fic%5\u001ed\u0015#\u000e[\b2y\\8$`Ui\u001e\u0017RY\b\t6L+~1|=g8-\u0007\u0010?\u001d\u0011\u001d7\u0010dj0 rs9qH\u0004>A^\u001aZT}m]dktT5Q\u0003S\u0005G\u0013l\u0018Vdk(@}byz\neIl\u0014\u0001\\Oc\u0006lYz\u000f=c\r\b\ru;n HLi\u0010^U`Ad\"gqr<\u0003dQK\u0004TGR\r\u0005}%\n5k55(zB2\u0018l[;IV,<y@2XlcE_\\u\\V\rO+Q=Y&Y0,Q^\u0000:HWQ\u0000?Pa\u0016!4t5V3D#O:\u0015\u00198=%\u000f(\u00028\u001e_\u0005\b\bF\fY21\u000bi$/o|\u0007XhL\u0011Aa\u001d+6f-=v\\A\u0010\u0001[q\u0006\u0018R <oU\u0010*q1\u0005\t\u000665\u001f\u001f?d%h8T3x\u0007I\"\u000f\u0000y4\u0016\t(\u000ea\u000e\u0018\u0018\u007fj\r;\bm=-\u0011dl\u0017fc\\\u0001kkQt\u001clab\u0005e0Xrb\u0000Nl\u0006\u0015m\u001b\u0001%{\u0002\btAu\u000fDWe0YF\u00127iP\u000b>8j|9\b|b]\u001d_\u0015Z-I\fS|s{TLeM2aX:5QN#<\u0000tT;0bJ_%A=X\u0015W$QDmSVt{Ciij4nY|-g\bFZ`8PD\u0004-s3\u0003\u001de*\nL_]\r|IP\u0005q<'\u0002A*>\u000b\u0010\u0010I\f \u0006Wh5% o\u000539fT\tNad\u001f^^y\u000e)YI\u00180P\u0018\"GW(4Y3=\u0017.4\r\u00017=\\;@:l-m8\u0003 \u001a?36\u00036b\ft1R\u001ajUG9\u001dRw/\u0004[&\u0015s\\\u0016\u0003cc\u000b\u0012\u0014d;\u0004\rmj>zjZ(d\u000eO\u000b\u0013\t\u007f\u001d\n\u0000.'}\u0007\u001e1p\u000f\u0013D\u0007\b#R\u001e\u0001rhi\u0006B~wbW]\u0000egK\u0019l6qnk\u0006g~T\u001bv\tS+`\u0010ZzZg]JLy9_o\u000e>oy\u00177>C`0\u000eUVV#h!Q\u0013~8XBDO_rRQ;gq&<Wg?5\u0006]H26KX\r+Z/\n\u001bL6\u0003JvA\u0004z`_`oC(g_U1n\u000eoFi>yKa3\f<f\u0003\u001a%oR Rhb6L\fw\u0015;\u000bG\u0003\"\u0002\u00169U\u0005&/E:;>2=\u000b(+4Z\u0012\\3j\u0004BW\u007f'5PO1,Y\u001e\u000b[^.\u001d\u001bdB0lcr&uj#\u001c\u0002m\u0013\n\u001c\t\u0006)k\u000e6?r\u0007g\u0005\u0005\u0000W\u0013\u0015?J\u0002b8z\u0014{1+.\f6\u001b8\u0012R\u000e\u001beU>\r|\\o7\u000b[_!\u0006SRTqTbBh]3x\u001fZ\u0003n\u0001>\u0016Mv9&[o0wa\u00187Gw\b\bZf\u007f\u000fjpf\u0006;J\u0011\u0001\u000b\\\u000fe\u001e\u007fxb.iak\u007fS\u0016lOE \nbxW\rRnN\u0004\u0003T9\u00033B'g&aP`\u0016wIiGM>nw[.QjJYVZ\\@_\u000bf7X;p)<.S^;\u001eEG2O\u007f05\u007fi==r\u001cJ:B\nS3\u00130$4#&:P6\u0005MW\u0006\u0013T^W)#Yg?3fz.DaJ8]h\u001b\u0002*o+\u00144\u000b>7C\f\u000e!Z\u0005_\u001b-\u0002o\r\u0000#\u0012.m|=Q3EN5~\u001eqj\u0000#\"HA)\u00177\u007fTlQ2G[?L:!H!e\u000e7\u007f\u0018uB\u0010\u0003B\fL:9{'e\u000eQ3M_'\\\u001a`H\u0000#\u0012.m|=Q3o\u001b\u001f+4$@U\tW&\u001c\u0012`Y\"o\u001b\u007fgm\u000e\u0015\u0019\u0010tbT\u000bS\f\bv(yg-\u0017&\u0019\u0010lQrO[?nv(I\u0001!\u0017&U\tG\u00048Vh{fo\u001b\u001f+4$@U\t\u0003";
         byte[] var7 = new byte["Ѐ\u0000\u0000\u0000\u0000w\u00070\u0016n\u000ea,\u0019\tQ:\u0007mD\u0019pjt\u000fic%5\u001ed\u0015#\u000e[\b2y\\8$`Ui\u001e\u0017RY\b\t6L+~1|=g8-\u0007\u0010?\u001d\u0011\u001d7\u0010dj0 rs9qH\u0004>A^\u001aZT}m]dktT5Q\u0003S\u0005G\u0013l\u0018Vdk(@}byz\neIl\u0014\u0001\\Oc\u0006lYz\u000f=c\r\b\ru;n HLi\u0010^U`Ad\"gqr<\u0003dQK\u0004TGR\r\u0005}%\n5k55(zB2\u0018l[;IV,<y@2XlcE_\\u\\V\rO+Q=Y&Y0,Q^\u0000:HWQ\u0000?Pa\u0016!4t5V3D#O:\u0015\u00198=%\u000f(\u00028\u001e_\u0005\b\bF\fY21\u000bi$/o|\u0007XhL\u0011Aa\u001d+6f-=v\\A\u0010\u0001[q\u0006\u0018R <oU\u0010*q1\u0005\t\u000665\u001f\u001f?d%h8T3x\u0007I\"\u000f\u0000y4\u0016\t(\u000ea\u000e\u0018\u0018\u007fj\r;\bm=-\u0011dl\u0017fc\\\u0001kkQt\u001clab\u0005e0Xrb\u0000Nl\u0006\u0015m\u001b\u0001%{\u0002\btAu\u000fDWe0YF\u00127iP\u000b>8j|9\b|b]\u001d_\u0015Z-I\fS|s{TLeM2aX:5QN#<\u0000tT;0bJ_%A=X\u0015W$QDmSVt{Ciij4nY|-g\bFZ`8PD\u0004-s3\u0003\u001de*\nL_]\r|IP\u0005q<'\u0002A*>\u000b\u0010\u0010I\f \u0006Wh5% o\u000539fT\tNad\u001f^^y\u000e)YI\u00180P\u0018\"GW(4Y3=\u0017.4\r\u00017=\\;@:l-m8\u0003 \u001a?36\u00036b\ft1R\u001ajUG9\u001dRw/\u0004[&\u0015s\\\u0016\u0003cc\u000b\u0012\u0014d;\u0004\rmj>zjZ(d\u000eO\u000b\u0013\t\u007f\u001d\n\u0000.'}\u0007\u001e1p\u000f\u0013D\u0007\b#R\u001e\u0001rhi\u0006B~wbW]\u0000egK\u0019l6qnk\u0006g~T\u001bv\tS+`\u0010ZzZg]JLy9_o\u000e>oy\u00177>C`0\u000eUVV#h!Q\u0013~8XBDO_rRQ;gq&<Wg?5\u0006]H26KX\r+Z/\n\u001bL6\u0003JvA\u0004z`_`oC(g_U1n\u000eoFi>yKa3\f<f\u0003\u001a%oR Rhb6L\fw\u0015;\u000bG\u0003\"\u0002\u00169U\u0005&/E:;>2=\u000b(+4Z\u0012\\3j\u0004BW\u007f'5PO1,Y\u001e\u000b[^.\u001d\u001bdB0lcr&uj#\u001c\u0002m\u0013\n\u001c\t\u0006)k\u000e6?r\u0007g\u0005\u0005\u0000W\u0013\u0015?J\u0002b8z\u0014{1+.\f6\u001b8\u0012R\u000e\u001beU>\r|\\o7\u000b[_!\u0006SRTqTbBh]3x\u001fZ\u0003n\u0001>\u0016Mv9&[o0wa\u00187Gw\b\bZf\u007f\u000fjpf\u0006;J\u0011\u0001\u000b\\\u000fe\u001e\u007fxb.iak\u007fS\u0016lOE \nbxW\rRnN\u0004\u0003T9\u00033B'g&aP`\u0016wIiGM>nw[.QjJYVZ\\@_\u000bf7X;p)<.S^;\u001eEG2O\u007f05\u007fi==r\u001cJ:B\nS3\u00130$4#&:P6\u0005MW\u0006\u0013T^W)#Yg?3fz.DaJ8]h\u001b\u0002*o+\u00144\u000b>7C\f\u000e!Z\u0005_\u001b-\u0002o\r\u0000#\u0012.m|=Q3EN5~\u001eqj\u0000#\"HA)\u00177\u007fTlQ2G[?L:!H!e\u000e7\u007f\u0018uB\u0010\u0003B\fL:9{'e\u000eQ3M_'\\\u001a`H\u0000#\u0012.m|=Q3o\u001b\u001f+4$@U\tW&\u001c\u0012`Y\"o\u001b\u007fgm\u000e\u0015\u0019\u0010tbT\u000bS\f\bv(yg-\u0017&\u0019\u0010lQrO[?nv(I\u0001!\u0017&U\tG\u00048Vh{fo\u001b\u001f+4$@U\t\u0003"
            .charAt(0)];
         int var8 = 0;

         for (int var9 = 1; var9 < var6.length(); var9++) {
            char var10 = var6.charAt(var9);
            if (var9 <= var7.length) {
               var7[var9 - 1] = (byte)var10;
            } else {
               for (int var11 = 7; var11 > 0 && var8 < var7.length; var8++) {
                  var7[var8] |= (byte)(var10 << var11 & 128);
                  var11--;
               }
            }
         }

         byte[] var18 = var7;

         for (int var20 = 0; var20 < 1024; var20 += 4) {
            c_Ai[var20 >> 2] = (((var18[var20] & 255) << 8 | var18[var20 + 1] & 255) << 8 | var18[var20 + 2] & 255) << 8 | var18[var20 + 3] & 255;
         }
      }

      for (int var19 = 0; var19 < var5; var19++) {
         var15 = c_Ai[(var15 ^ var17[var4 + var19]) & 0xFF] ^ var15 >>> 8;
      }

      int var16 = ~var15;
      var12[var1] = (byte)(var16 >> 24);
      var12[var1 + 1] = (byte)(var16 >> 16);
      var12[var1 + 2] = (byte)(var16 >> 8);
      var12[var1 + 3] = (byte)var16;
   }

   public final void i(int var1) {
      this.a_LDataInputStream = r.a_LDataInputStream(var1);
      this.a_i = 0;
      this.b_i = 0;
      boolean var2 = this.a_i(8) << 24 < 0;
      if (this.a_z()) {
         this.a_i(10);
         this.j();
         if (var2) {
            this.a_i(6);
         }
      }

      if (this.a_z()) {
         int var10001 = this.a_i(8);
         int var3 = this.a_i(12);
         byte var14 = 17;
         int var10002 = this.a_i(17) << 15 >> 15;
         int var10003 = this.a_i(10);
         int var10004 = this.a_i(10);
         if (this.a_z()) {
            this.a_i(10);
         }

         boolean var4 = false;
         int var5 = this.a_i(12);
         this.a_v(var10001, var10002, var10003, var10004);
         char[] var6 = new char[var5 + 1];
         int var7 = this.a_i(4);
         int var16 = 0;

         while (var16 <= var3) {
            var6[var16] = (char)(var16++);
         }

         while (var16 < var5) {
            int var8 = this.a_i(var7) - 1;
            var6[++var16] = (char)(var8 % var3 + 1 | var8 / var3 << 12);
         }

         if (var2) {
            this.a_i(6);
         }

         int var30 = this.a_i(12);
         int var9 = this.a_i(12);
         this.c(var30, var9);
         int var10 = 0;

         for (int var11 = var5; var11 > 0; var11 >>= 1) {
            var10++;
         }

         int var17 = this.a_i(var10);
         int[] var34 = new int[var5 + 1];
         int var12 = var5;

         while (var12 >= 0) {
            var34[var12--] = var17;
         }

         int var36 = -1;

         for (int var21 = 0; var21 < var9; var21++) {
            for (int var18 = 0; var18 < var30; var18++) {
               int var23;
               int var26;
               if ((var23 = this.a_i(2)) == 0) {
                  var26 = var36;
               } else if (var23 == 2) {
                  var26 = var34[var36];
               } else {
                  var26 = this.a_i(var10);
                  if (var23 == 3) {
                     var34[var36] = var26;
                  } else if (var26 == var36) {
                     int var24 = this.a_i(8);

                     while (--var24 > 0) {
                        this.b(var18++, var21, var6[var26]);
                     }
                  }
               }

               var36 = var26;
               this.b(var18, var21, var6[var26]);
            }
         }
      }

      if (this.a_z()) {
         int var22 = this.a_i(16);
         int var25 = this.a_i(10);
         int var27 = this.a_i(10);
         int var28 = this.a_i(10);
         int var29 = this.a_i(5);

         for (int var31 = 0; var31 < var28; var31++) {
            int var32;
            int var33;
            this.d(var32 = this.a_i(10), var33 = this.a_i(12));
            int[] var35 = new int[var33];
            int var37 = 0;

            for (int var19 = 0; var19 < var33; var19++) {
               var35[var19] = var37 += this.a_i(var29);
            }

            for (int var20 = 0; var20 < var33; var20++) {
               this.c(var32, var25 + var35[var20] % var22, var27 + var35[var20] / var22);
            }

            if (var2) {
               this.a_i(6);
            }
         }
      }

      this.a_LDataInputStream = null;
   }

   // $VF: renamed from: a (int) int
   public final int a_i(int var1) {
      int var2 = 0;
      int var4 = var1;

      while (var4 > 0) {
         if (this.b_i == 0) {
            try {
               this.a_i = this.a_LDataInputStream.read();
            } catch (Exception var5) {
            }

            this.b_i = 8;
         }

         int var3 = Math.min(var4, this.b_i);
         var2 |= (this.a_i >> (this.b_i -= var3) & ~(-1 << var3)) << (var4 -= var3);
      }

      return var2;
   }

   // $VF: renamed from: a () boolean
   public final boolean a_z() {
      return this.a_i(1) == 1;
   }

   public void j() {
   }

   // $VF: renamed from: a (int, int, int, int) void
   public void a_v(int var1, int var2, int var3, int var4) {
   }

   public void c(int var1, int var2) {
   }

   public void b(int var1, int var2, int var3) {
   }

   public void d(int var1, int var2) {
   }

   public void c(int var1, int var2, int var3) {
   }

   static int a(int[] var0, int var1, int var2) {
      int var3 = 0;

      while (var3 <= var1) {
         int var4 = var3 + var1 >> 1;
         int var5;
         if ((var5 = var0[var4]) < var2) {
            var3 = var4 + 1;
         } else {
            if (var5 <= var2) {
               return var4;
            }

            var1 = var4 - 1;
         }
      }

      return var1 + 1;
   }

   public final void l() {
      byte[] var1 = this.d_Ab;
      this.d_Ab = this.e_Ab;
      this.e_Ab = var1;

      for (int var2 = 0; var2 < 64; var2++) {
         this.e_Ab[var2] = (byte)(this.d_Ab[var2] & 64);
         if ((this.d_Ab[var2] & 63) != 0) {
            this.d_Ab[var2] = (byte)(this.d_Ab[var2] | 64);
         }
      }

      this.l_z = this.k_z;
      this.k_z = false;
   }

   // $VF: renamed from: a () void
   private void a_v() {
      for (int var1 = 1; var1 < 64; var1++) {
         if ((this.d_Ab[var1] & 64) != 0) {
            this.e_Ab[var1] = -128;
         } else {
            this.e_Ab[var1] = 0;
         }

         this.d_Ab[var1] = 0;
      }

      this.k_z = false;
      this.l_z = false;
   }

   // $VF: renamed from: a (byte) boolean
   public final boolean a_z(byte var1) {
      return this.a(var1, (byte)63);
   }

   public final boolean b(byte var1) {
      return this.a(var1, (byte)64);
   }

   public final boolean c(byte var1) {
      return this.a(var1, (byte)-128);
   }

   // $VF: renamed from: b () boolean
   public final boolean b_z() {
      return this.l_z;
   }

   private boolean a(byte var1, byte var2) {
      byte var5 = var1;
      s var4 = this;
      int var6 = var5;
      if (var5 == 0 || var6 >= 64 || var6 < 0) {
         var6 = -1;
      } else if (var6 < 0) {
         var6 = 63 - var6;
      }

      int var7 = var6;
      byte var3 = 0;
      if (var7 >= 0) {
         var3 = var4.d_Ab[var7];
      }

      return (var3 & var2) != 0;
   }

   protected void keyPressed(int var1) {
      int var2 = var1;
      int var3 = 0;

      int var10000;
      while (true) {
         if (var3 >= b_AAi.length) {
            var10000 = var2;
            break;
         }

         if (var2 == b_AAi[var3][0]) {
            var10000 = b_AAi[var3][1];
            break;
         }

         var3++;
      }

      int var4 = var10000;
      if (!i_z) {
         int var7 = var4;
         if (d_z) {
            for (int var8 = 0; var8 < a_AAi.length; var8++) {
               if (var7 == a_AAi[var8][b_Ai[var8]]) {
                  b_Ai[var8]++;
               } else {
                  b_Ai[var8] = 0;
               }

               if (b_Ai[var8] == a_AAi[var8].length) {
                  a_Az[var8] = true;
                  b_Ai[var8] = 0;
               }
            }
         }

         int var6 = var4;
         this.a(var6, true);
         super.keyPressed(var6);
      }
   }

   protected void keyReleased(int var1) {
      if (!i_z) {
         int var3 = var1;
         this.a(var3, false);
         super.keyReleased(var3);
         this.a_v();
      }
   }

   public void pointerPressed(int var1, int var2) {
      if (!i_z) {
         if (!g_z) {
            if (var1 < 30 && var2 > 460) {
               this.keyPressed(-6);
            }

            if (var1 > 770 && var2 > 460) {
               this.keyPressed(-7);
            }
         } else {
            if (var1 < 30 && var2 > 460) {
               this.keyPressed(-7);
            }

            if (var1 > 770 && var2 > 460) {
               this.keyPressed(-6);
            }
         }

         if (!g_z) {
            if (var1 < 120 && var2 > 430) {
               this.keyPressed(-6);
            }

            if (var1 > 680 && var2 > 430) {
               this.keyPressed(-7);
               return;
            }
         } else {
            if (var1 < 120 && var2 > 430) {
               this.keyPressed(-7);
            }

            if (var1 > 680 && var2 > 430) {
               this.keyPressed(-6);
            }
         }
      }
   }

   public void pointerReleased(int var1, int var2) {
      if (!i_z) {
         this.a_v();
      }
   }

   protected void keyRepeated(int var1) {
      super.keyRepeated(var1);
   }

   private void a(int var1, boolean var2) {
      if (var1 != 0) {
         if (var2) {
            boolean var3 = false;
            this.k_z = true;
         }

         for (int var8 = 1; var8 < 64; var8++) {
            if (a_Ai[var8] == var1 && (!var2 || (this.e_Ab[var8] & 64) == 0)) {
               boolean var6 = var2;
               int var5 = var8;
               s var4 = this;
               if (var6) {
                  var4.k_z = true;
               }

               byte var7 = (byte)(var4.e_Ab[var5] & 63);
               if (var6) {
                  if (var7 < 63) {
                     var7++;
                  }

                  var4.e_Ab[var5] = (byte)(64 | var7);
               } else if ((var4.e_Ab[var5] & 64) != 0) {
                  var4.e_Ab[var5] = (byte)(-128 | var7);
               }
            }
         }
      }
   }

   public final void j(int var1) {
      this.j_i = 200;
   }

   public final void k(int var1) {
      this.i_i = 20;
   }

   // $VF: renamed from: b () int
   public final int b_i() {
      return this.c_i;
   }

   public void paint(Graphics var1) {
      if (e_z && f_z) {
         var1.setColor(0);
         var1.fillRect(0, 0, 800, 480);
         var1.drawImage(a_LImage, 0, 0, 20);
      } else if (var1 == null) {
         this.q_z = true;
      } else {
         if (800 != this.k_i || 480 != this.l_i) {
            if (this.p_z) {
               int var3 = 480 - this.l_i + 1 >>> 1;
               var1.setColor(-16777216);
               if (var3 > 0) {
                  if (this.n_i > 0) {
                     var1.fillRect(0, 0, 800, this.n_i);
                  }

                  var1.fillRect(0, 480 - var3, 800, var3);
               }

               int var4;
               if ((var4 = 800 - this.k_i + 1 >>> 1) > 0) {
                  if (this.m_i > 0) {
                     var1.fillRect(0, this.n_i, this.m_i, this.l_i);
                  }

                  var1.fillRect(800 - var4, this.n_i, var4, this.l_i);
               }
            }

            var1.translate(this.m_i, this.n_i);
         }

         this.b(var1);
         this.a(var1);
      }
   }

   public final void m() {
      if (e_z) {
         f_z = false;
         this.paint(a_LImage.getGraphics());
         f_z = true;
      }

      this.repaint();
      this.serviceRepaints();
   }

   public final void e(int var1, int var2) {
      this.q_z = true;
      if (var1 <= 0) {
         var1 = 800;
      }

      if (var2 <= 0) {
         var2 = 480;
      }

      this.k_i = var1;
      this.l_i = var2;
      this.m_i = 800 - var1;
      this.n_i = 480 - var2;
      if (this.m_i < 0) {
         this.m_i++;
      }

      if (this.n_i < 0) {
         this.n_i++;
      }

      this.m_i >>= 1;
      this.n_i >>= 1;
   }

   public final void b(Graphics var1) {
      var1.setClip(0, 0, this.k_i, this.l_i);
   }

   // $VF: renamed from: c () int
   public final int c_i() {
      return this.k_i;
   }

   public final int d() {
      return this.l_i;
   }

   // $VF: renamed from: c () boolean
   public final boolean c_z() {
      return this.p_z;
   }

   public final void n() {
      this.q_z = true;
   }

   // $VF: renamed from: a (int) void
   public void a_v(int var1) {
      if (var1 == 3) {
         try {
            if (this.o_z) {
               return;
            }

            this.o_z = true;
            if (this.a_Ll != null) {
               this.a_Ll.a_v();
            }

            a_LMIDlet.notifyDestroyed();
         } catch (Exception var2) {
         }
      }

      if (var1 == 0 || var1 == 1 || var1 == 2) {
         this.q_z = true;
         this.m_z = true;
         this.a_v();
      }
   }

   public final void hideNotify() {
      this.l(1);
   }

   public final void showNotify() {
      this.l(2);
      if (a_LThread == null) {
         (a_LThread = new Thread(this)).start();
      }

      a_j = System.currentTimeMillis();
   }

   public final void l(int var1) {
      if (!this.o_z) {
         if (var1 == 3) {
            this.a_v(var1);
         } else {
            if (var1 != 1 && var1 != 2) {
               this.a_v(var1);
            } else if (this.n_z) {
               if (var1 == 1) {
                  if (this.a_Ll != null) {
                     this.a_Ll.b();
                  }
               } else if (this.a_Ll != null) {
                  this.a_Ll.b();
               }

               this.o_i = var1;
               this.d_j = System.currentTimeMillis();
               return;
            }
         }
      }
   }

   public final boolean a(String var1) {
      return this.b(var1);
   }

   private boolean b(String var1) {
      boolean var2 = true;
      if (this.a_Ll != null) {
         this.a_Ll.b();
      }

      try {
         a_LMIDlet.platformRequest(var1);
      } catch (Throwable var3) {
         var2 = false;
      }

      this.l(3);
      return var2;
   }

   public final void run() {
      this.n_z = true;
      this.a_v(0);

      for (; !this.o_z; Thread.yield()) {
         s var1 = this;

         while (var1.o_i != -1) {
            if (var1.p_i != 1) {
               var1.a_v(1);
               var1.p_i = 1;
            }

            if (var1.o_i == 1) {
               var1.o_i = -1;
            }

            while (var1.o_i == 2 && var1.isShown()) {
               if ((int)(System.currentTimeMillis() - var1.d_j) < 750) {
                  try {
                     Thread.sleep(250L);
                     Thread.yield();
                  } catch (Exception var13) {
                  }
               } else if (var1.o_i == 2) {
                  var1.o_i = -1;
                  var1.a_v(2);
                  var1.p_i = 2;
                  var1.a_v(5);
               }
            }
         }

         if (e_i > 0) {
            long var5 = System.currentTimeMillis();
            if (!a_z) {
               a_z = var5 - b_j > e_i;
            }

            b_j = var5;
         }

         if (a_z) {
            a_z = false;
            this.l(1);
            this.showNotify();
         }

         if (this.isShown()) {
            long var8 = System.currentTimeMillis();
            if (this.m_z) {
               this.m_z = false;
               this.c_i = this.i_i;
            } else {
               int var3;
               if ((var3 = (int)(var8 - this.c_j)) > this.j_i || var3 < 0) {
                  var3 = this.j_i;
               }

               this.c_i = var3;
               if (this.c_i < this.i_i) {
                  int var11;
                  if ((var11 = this.i_i - this.c_i) < 10) {
                     var11 = 10;
                  }

                  int var4 = this.i_i - this.c_i;
                  this.c_i += var4;
                  var8 += var4;

                  try {
                     Thread.sleep(var11);
                  } catch (Exception var12) {
                  }
               }
            }

            this.c_j = var8;
            this.b_v();
            if (this.o_z) {
               return;
            }

            if (this.o_z) {
               return;
            }

            if (this.isShown()) {
               this.p_z = this.q_z;
               this.q_z = false;
               if (a_j != 0L && System.currentTimeMillis() - a_j > 4000L) {
                  this.setFullScreenMode(false);
                  this.setFullScreenMode(true);
                  a_j = 0L;
               }

               this.m();
            }
         } else {
            try {
               Thread.sleep(100L);
            } catch (Exception var14) {
            }

            this.m_z = true;
         }
      }
   }

   public s(MIDlet var1) {
      this.setFullScreenMode(true);
      System.currentTimeMillis();
      a_LMIDlet = var1;
      this.e(-1, -1);
   }

   static {
      (a_Ai = new int[64])[1] = -1;
      a_Ai[2] = -3;
      a_Ai[3] = 35;
      a_Ai[4] = -82;
      a_Ai[5] = -4;
      a_Ai[6] = -2;
      a_Ai[8] = -5;
      a_Ai[9] = -20;
      a_Ai[10] = 42;
      a_Ai[13] = -37;
      a_Ai[14] = -36;
      a_Ai[15] = -11;

      for (int var0 = 0; var0 < 10; var0++) {
         a_Ai[var0 + 16] = var0 + 48;
      }

      a_Ai[27] = -6;
      a_Ai[29] = -7;
   }
}
