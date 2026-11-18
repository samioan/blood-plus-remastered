import java.io.DataInputStream;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;

public abstract class s extends Canvas implements Runnable {
   public static int d;
   public static String a;
   public static String b;
   public static boolean[] a = new boolean[3];
   private static int[] b = new int[]{0, 0, 0};
   private static int[][] a = new int[][]{{-1, -1, -2, -2, -5}, {-1, -2, -1, -2, -5}, {-4, -3, -2, -1, -5}};
   private static final int[][] b = new int[][]{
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
   private static long b;
   public static int e = 0;
   public static boolean c;
   public static boolean d;
   public static boolean e = false;
   public static Image a;
   public static boolean f;
   public static boolean g;
   private static boolean a;
   public static int f;
   public static boolean h;
   public static String c = "";
   public static boolean i;
   public static Image b;
   public static long a;
   private static Thread a;
   private long c;
   protected static MIDlet a;
   l a;
   private static int[] c;
   private final Object a = new Object();
   public static byte[] a;
   public static byte[] b;
   public static int g;
   public static int h;
   private boolean b;
   boolean j;
   private byte[] c;
   private char[] a;
   private j[] a;
   private char[] b;
   private Font a = Font.getFont(0, 0, 0);
   private DataInputStream a;
   private int a;
   private int b;
   public static final int[] a;
   private byte[] d = new byte[64];
   private byte[] e = new byte[64];
   private boolean k;
   private boolean l;
   private int c = 10;
   private int i = 10;
   private int j = 100;
   private boolean m;
   private volatile boolean n;
   private volatile boolean o;
   private int k;
   private int l;
   private int m;
   private int n;
   private volatile int o = -1;
   private volatile boolean p;
   private volatile boolean q;
   private volatile long d;
   private int p = 2;

   public abstract void a(Graphics var1);

   public abstract void b();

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

   public static void a(byte var0) {
      b[h] = var0;
      h++;
   }

   public static void a(short var0) {
      b[h] = (byte)(var0 >> 8);
      h++;
      b[h] = (byte)var0;
      h++;
   }

   public static void a(char var0) {
      a((short)var0);
   }

   public static byte a() {
      return a[g++];
   }

   public static char a() {
      return (char)(a[g++] << '\b' | a[g++] & 0xFF);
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

   public static byte[] a(int var0) {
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
      if (!this.b) {
         this.b = true;
         this.j = true;
      }
   }

   public final String a(int var1) {
      if (var1 == 5 && c != null && c.length() > 1) {
         return c.trim();
      }

      char var2 = this.a[var1];
      int var3 = this.a[var1 + 1] - var2;
      if (this.a[0] != 0) {
         var3 -= 2;
      }

      String var4 = null;

      try {
         int var5 = var3;
         char var13 = var2;
         byte[] var12 = this.c;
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
            var4 = a(var4, "%U", a);
         }

         if (var4.indexOf("%S") != -1) {
            var4 = a(var4, "%S", b);
         }

         if (var1 == 69) {
            if (g) {
               var4 = a(
                  var4 = a(var4, var4.substring(var4.lastIndexOf(10), var4.length()), this.a(231)),
                  var4.substring(var4.indexOf("%D"), var4.indexOf("%D", var4.indexOf("%D") + 1) + 2),
                  this.a(232)
               );
            } else {
               var4 = a(
                  var4,
                  var4.substring(var4.indexOf("%D"), var4.indexOf("%D", var4.indexOf("%D") + 1) + 2),
                  var4.substring(var4.indexOf("%D") + 2, var4.indexOf("%D", var4.indexOf("%D") + 1))
               );
            }
         }

         if (g && var1 == 110) {
            if (var4.indexOf("%D") != -1) {
               var4 = a(var4, var4.substring(var4.indexOf("%D"), var4.indexOf("%D", var4.indexOf("%D") + 1) + 2), this.a(232));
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
      this.c = null;
      this.a = null;
      if (var1 != -1) {
         try {
            DataInputStream var2 = r.a(var1);
            this.a = new char[var2.readShort() + 1];
            int var5 = r.a[var1 & 1023];
            this.c = new byte[var5 - (this.a.length << 1)];
            char var6 = 0;

            int var3;
            for (var3 = 0; var3 < this.a.length - 1; var3++) {
               this.a[var3] = var6;
               short var4;
               if ((var4 = var2.readShort()) > 0) {
                  var2.readFully(this.c, var6, var4);
               }

               var6 = (char)(var6 + var4);
            }

            this.a[var3] = var6;
         } catch (Exception var7) {
         }
      }
   }

   public static void a(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      var0.setColor(var7 << 24 | var0.getColor() & 16777215);
      var0.fillTriangle(var1, var2, var3, var4, var5, var6);
   }

   public final void a(j[] var1) {
      this.a = var1;
      if (this.a != null && var1[3].h == 255) {
         var1[3].h = 0;
         short var4 = 0;

         for (int var2 = 0; var2 < var1.length; var2++) {
            j var3 = var1[var2];
            var4 = (short)(var4 + (var3.a << 8) + (var3.b & '\uffff'));
            var3.a = var3.e;
            var3.b = var3.f;
            var3.e = var4;
         }
      }
   }

   private void b(int var1) {
      if (this.b == null || this.b.length < var1) {
         this.b = new char[var1];
      }
   }

   public final int a(char var1) {
      this.b(1);
      this.b[0] = var1;
      return this.a(this.b, 0, 1);
   }

   private int a(char[] var1, int var2, int var3) {
      if (this.a != null) {
         int var6 = var3 + var2;
         short var4 = 0;

         while (var2 < var6) {
            j var5 = this.a(var1[var2]);
            var4 += var5 == null ? this.a[2].h : var5.g;
            var2++;
         }

         return var4;
      } else {
         return var3 == 0 ? 0 : this.a.charsWidth(var1, var2, var3);
      }
   }

   private j a(char var1) {
      for (int var2 = 0; var2 < this.a.length; var2++) {
         if ((char)this.a[var2].e == var1) {
            return this.a[var2];
         }
      }

      return null;
   }

   public final int a() {
      return this.a != null ? this.a[0].h : this.a.getHeight();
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
      this.b(var15);

      for (int var7 = 0; var7 < var15; var7++) {
         var9.b[var7] = var13.charAt(var7 + 0);
      }

      int var24 = var6;
      int var22 = var20;
      int var21 = var17;
      int var18 = var15;
      int var16 = 0;
      char[] var14 = var9.b;
      Graphics var12 = var11;
      s var10 = var9;
      if ((var24 & 64) != 0) {
         s var23 = var10;
         var22 -= var10.a != null ? var23.a[1].h : var23.a.getBaselinePosition();
      } else if ((var24 & 32) != 0) {
         var22 -= var10.a();
      }

      if ((var24 & 9) != 0) {
         var21 -= var10.a(var14, 0, var18) >> (var24 & 1);
      }

      if (var10.a != null) {
         for (int var19 = var18; var16 < var19; var16++) {
            j var25;
            if ((var25 = var10.a(var14[var16])) != null) {
               var25.a(var12, var21, var22, 0);
               var21 += var25.g;
            } else {
               var21 += var10.a[2].h;
            }
         }
      } else if (var18 != 0) {
         if (var12.getFont() != var10.a) {
            var12.setFont(var10.a);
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
      if (c == null) {
         c = new int[256];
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

         for (byte var20 = 0; var20 < 1024; var20 += 4) {
            c[var20 >> 2] = (((var18[var20] & 255) << 8 | var18[var20 + 1] & 255) << 8 | var18[var20 + 2] & 255) << 8 | var18[var20 + 3] & 255;
         }
      }

      for (int var19 = 0; var19 < var5; var19++) {
         var15 = c[(var15 ^ var17[var4 + var19]) & 0xFF] ^ var15 >>> 8;
      }

      int var16 = ~var15;
      var12[var1] = (byte)(var16 >> 24);
      var12[var1 + 1] = (byte)(var16 >> 16);
      var12[var1 + 2] = (byte)(var16 >> 8);
      var12[var1 + 3] = (byte)var16;
   }

   public final void i(int var1) {
      this.a = r.a(var1);
      this.a = 0;
      this.b = 0;
      boolean var2 = this.a(8) << 24 < 0;
      if (this.a()) {
         this.a(10);
         this.j();
         if (var2) {
            this.a(6);
         }
      }

      if (this.a()) {
         int var10001 = this.a(8);
         int var3 = this.a(12);
         byte var14 = 17;
         int var10002 = this.a(17) << 15 >> 15;
         int var10003 = this.a(10);
         int var10004 = this.a(10);
         if (this.a()) {
            this.a(10);
         }

         boolean var4 = false;
         int var5 = this.a(12);
         this.a(var10001, var10002, var10003, var10004);
         char[] var6 = new char[var5 + 1];
         int var7 = this.a(4);
         int var16 = 0;

         while (var16 <= var3) {
            var6[var16] = (char)(var16++);
         }

         while (var16 < var5) {
            int var8 = this.a(var7) - 1;
            var6[++var16] = (char)(var8 % var3 + 1 | var8 / var3 << 12);
         }

         if (var2) {
            this.a(6);
         }

         int var30 = this.a(12);
         int var9 = this.a(12);
         this.c(var30, var9);
         int var10 = 0;

         for (int var11 = var5; var11 > 0; var11 >>= 1) {
            var10++;
         }

         int var17 = this.a(var10);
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
               if ((var23 = this.a(2)) == 0) {
                  var26 = var36;
               } else if (var23 == 2) {
                  var26 = var34[var36];
               } else {
                  var26 = this.a(var10);
                  if (var23 == 3) {
                     var34[var36] = var26;
                  } else if (var26 == var36) {
                     int var24 = this.a(8);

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

      if (this.a()) {
         int var22 = this.a(16);
         int var25 = this.a(10);
         int var27 = this.a(10);
         int var28 = this.a(10);
         int var29 = this.a(5);

         for (int var31 = 0; var31 < var28; var31++) {
            int var32;
            int var33;
            this.d(var32 = this.a(10), var33 = this.a(12));
            int[] var35 = new int[var33];
            int var37 = 0;

            for (int var19 = 0; var19 < var33; var19++) {
               var35[var19] = var37 += this.a(var29);
            }

            for (int var20 = 0; var20 < var33; var20++) {
               this.c(var32, var25 + var35[var20] % var22, var27 + var35[var20] / var22);
            }

            if (var2) {
               this.a(6);
            }
         }
      }

      this.a = null;
   }

   public final int a(int var1) {
      int var2 = 0;
      int var4 = var1;

      while (var4 > 0) {
         if (this.b == 0) {
            try {
               this.a = this.a.read();
            } catch (Exception var5) {
            }

            this.b = 8;
         }

         int var3 = Math.min(var4, this.b);
         var2 |= (this.a >> (this.b -= var3) & ~(-1 << var3)) << (var4 -= var3);
      }

      return var2;
   }

   public final boolean a() {
      return this.a(1) == 1;
   }

   public void j() {
   }

   public void a(int var1, int var2, int var3, int var4) {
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
      byte[] var1 = this.d;
      this.d = this.e;
      this.e = var1;

      for (int var2 = 0; var2 < 64; var2++) {
         this.e[var2] = (byte)(this.d[var2] & 64);
         if ((this.d[var2] & 63) != 0) {
            this.d[var2] = (byte)(this.d[var2] | 64);
         }
      }

      this.l = this.k;
      this.k = false;
   }

   private void a() {
      for (int var1 = 1; var1 < 64; var1++) {
         if ((this.d[var1] & 64) != 0) {
            this.e[var1] = -128;
         } else {
            this.e[var1] = 0;
         }

         this.d[var1] = 0;
      }

      this.k = false;
      this.l = false;
   }

   public final boolean a(byte var1) {
      return this.a(var1, (byte)63);
   }

   public final boolean b(byte var1) {
      return this.a(var1, (byte)64);
   }

   public final boolean c(byte var1) {
      return this.a(var1, (byte)-128);
   }

   public final boolean b() {
      return this.l;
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
         var3 = var4.d[var7];
      }

      return (var3 & var2) != 0;
   }

   protected void keyPressed(int var1) {
      int var2 = var1;
      int var3 = 0;

      int var10000;
      while (true) {
         if (var3 >= b.length) {
            var10000 = var2;
            break;
         }

         if (var2 == b[var3][0]) {
            var10000 = b[var3][1];
            break;
         }

         var3++;
      }

      int var4 = var10000;
      if (!i) {
         int var7 = var4;
         if (d) {
            for (int var8 = 0; var8 < a.length; var8++) {
               if (var7 == a[var8][b[var8]]) {
                  b[var8]++;
               } else {
                  b[var8] = 0;
               }

               if (b[var8] == a[var8].length) {
                  a[var8] = true;
                  b[var8] = 0;
               }
            }
         }

         int var6 = var4;
         this.a(var6, true);
         super.keyPressed(var6);
      }
   }

   protected void keyReleased(int var1) {
      if (!i) {
         int var3 = var1;
         this.a(var3, false);
         super.keyReleased(var3);
         this.a();
      }
   }

   public void pointerPressed(int var1, int var2) {
      if (!i) {
         if (!g) {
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

         if (!g) {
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
      if (!i) {
         this.a();
      }
   }

   protected void keyRepeated(int var1) {
      super.keyRepeated(var1);
   }

   private void a(int var1, boolean var2) {
      if (var1 != 0) {
         if (var2) {
            boolean var3 = false;
            this.k = true;
         }

         for (int var8 = 1; var8 < 64; var8++) {
            if (a[var8] == var1 && (!var2 || (this.e[var8] & 64) == 0)) {
               boolean var6 = var2;
               int var5 = var8;
               s var4 = this;
               if (var6) {
                  var4.k = true;
               }

               byte var7 = (byte)(var4.e[var5] & 63);
               if (var6) {
                  if (var7 < 63) {
                     var7++;
                  }

                  var4.e[var5] = (byte)(64 | var7);
               } else if ((var4.e[var5] & 64) != 0) {
                  var4.e[var5] = (byte)(-128 | var7);
               }
            }
         }
      }
   }

   public final void j(int var1) {
      this.j = 200;
   }

   public final void k(int var1) {
      this.i = 20;
   }

   public final int b() {
      return this.c;
   }

   public void paint(Graphics var1) {
      if (e && f) {
         var1.setColor(0);
         var1.fillRect(0, 0, 800, 480);
         var1.drawImage(a, 0, 0, 20);
      } else if (var1 == null) {
         this.q = true;
      } else {
         if (800 != this.k || 480 != this.l) {
            if (this.p) {
               int var3 = 480 - this.l + 1 >>> 1;
               var1.setColor(-16777216);
               if (var3 > 0) {
                  if (this.n > 0) {
                     var1.fillRect(0, 0, 800, this.n);
                  }

                  var1.fillRect(0, 480 - var3, 800, var3);
               }

               int var4;
               if ((var4 = 800 - this.k + 1 >>> 1) > 0) {
                  if (this.m > 0) {
                     var1.fillRect(0, this.n, this.m, this.l);
                  }

                  var1.fillRect(800 - var4, this.n, var4, this.l);
               }
            }

            var1.translate(this.m, this.n);
         }

         this.b(var1);
         this.a(var1);
      }
   }

   public final void m() {
      if (e) {
         f = false;
         this.paint(a.getGraphics());
         f = true;
      }

      this.repaint();
      this.serviceRepaints();
   }

   public final void e(int var1, int var2) {
      this.q = true;
      if (var1 <= 0) {
         var1 = 800;
      }

      if (var2 <= 0) {
         var2 = 480;
      }

      this.k = var1;
      this.l = var2;
      this.m = 800 - var1;
      this.n = 480 - var2;
      if (this.m < 0) {
         this.m++;
      }

      if (this.n < 0) {
         this.n++;
      }

      this.m >>= 1;
      this.n >>= 1;
   }

   public final void b(Graphics var1) {
      var1.setClip(0, 0, this.k, this.l);
   }

   public final int c() {
      return this.k;
   }

   public final int d() {
      return this.l;
   }

   public final boolean c() {
      return this.p;
   }

   public final void n() {
      this.q = true;
   }

   public void a(int var1) {
      if (var1 == 3) {
         try {
            if (this.o) {
               return;
            }

            this.o = true;
            if (this.a != null) {
               this.a.a();
            }

            a.notifyDestroyed();
         } catch (Exception var2) {
         }
      }

      if (var1 == 0 || var1 == 1 || var1 == 2) {
         this.q = true;
         this.m = true;
         this.a();
      }
   }

   public final void hideNotify() {
      this.l(1);
   }

   public final void showNotify() {
      this.l(2);
      if (a == null) {
         (a = new Thread(this)).start();
      }

      a = System.currentTimeMillis();
   }

   public final void l(int var1) {
      if (!this.o) {
         if (var1 == 3) {
            this.a(var1);
         } else {
            if (var1 != 1 && var1 != 2) {
               this.a(var1);
            } else if (this.n) {
               if (var1 == 1) {
                  if (this.a != null) {
                     this.a.b();
                  }
               } else if (this.a != null) {
                  this.a.b();
               }

               this.o = var1;
               this.d = System.currentTimeMillis();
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
      if (this.a != null) {
         this.a.b();
      }

      try {
         a.platformRequest(var1);
      } catch (Throwable var3) {
         var2 = false;
      }

      this.l(3);
      return var2;
   }

   public final void run() {
      this.n = true;
      this.a(0);

      for (; !this.o; Thread.yield()) {
         s var1 = this;

         while (var1.o != -1) {
            if (var1.p != 1) {
               var1.a(1);
               var1.p = 1;
            }

            if (var1.o == 1) {
               var1.o = -1;
            }

            while (var1.o == 2 && var1.isShown()) {
               if ((int)(System.currentTimeMillis() - var1.d) < 750) {
                  try {
                     Thread.sleep(250L);
                     Thread.yield();
                  } catch (Exception var13) {
                  }
               } else if (var1.o == 2) {
                  var1.o = -1;
                  var1.a(2);
                  var1.p = 2;
                  var1.a(5);
               }
            }
         }

         if (e > 0) {
            long var5 = System.currentTimeMillis();
            if (!a) {
               a = var5 - b > e;
            }

            b = var5;
         }

         if (a) {
            a = false;
            this.l(1);
            this.showNotify();
         }

         if (this.isShown()) {
            long var8 = System.currentTimeMillis();
            if (this.m) {
               this.m = false;
               this.c = this.i;
            } else {
               int var3;
               if ((var3 = (int)(var8 - this.c)) > this.j || var3 < 0) {
                  var3 = this.j;
               }

               this.c = var3;
               if (this.c < this.i) {
                  int var11;
                  if ((var11 = this.i - this.c) < 10) {
                     var11 = 10;
                  }

                  int var4 = this.i - this.c;
                  this.c += var4;
                  var8 += var4;

                  try {
                     Thread.sleep(var11);
                  } catch (Exception var12) {
                  }
               }
            }

            this.c = var8;
            this.b();
            if (this.o) {
               return;
            }

            if (this.o) {
               return;
            }

            if (this.isShown()) {
               this.p = this.q;
               this.q = false;
               if (a != 0L && System.currentTimeMillis() - a > 4000L) {
                  this.setFullScreenMode(false);
                  this.setFullScreenMode(true);
                  a = 0L;
               }

               this.m();
            }
         } else {
            try {
               Thread.sleep(100L);
            } catch (Exception var14) {
            }

            this.m = true;
         }
      }
   }

   public s(MIDlet var1) {
      this.setFullScreenMode(true);
      System.currentTimeMillis();
      a = var1;
      this.e(-1, -1);
   }

   static {
      (a = new int[64])[1] = -1;
      a[2] = -3;
      a[3] = 35;
      a[4] = -82;
      a[5] = -4;
      a[6] = -2;
      a[8] = -5;
      a[9] = -20;
      a[10] = 42;
      a[13] = -37;
      a[14] = -36;
      a[15] = -11;

      for (int var0 = 0; var0 < 10; var0++) {
         a[var0 + 16] = var0 + 48;
      }

      a[27] = -6;
      a[29] = -7;
   }
}
