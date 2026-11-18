import javax.microedition.lcdui.Graphics;

public final class t {
   // $VF: renamed from: a s
   private s a_Ls;
   // $VF: renamed from: a int
   private int a_i;
   private int b;
   // $VF: renamed from: a java.lang.String
   private String a_LString;
   // $VF: renamed from: a short[]
   private short[] a_As;
   // $VF: renamed from: a char[]
   private char[] a_Ac;
   private int c;
   private int d;
   private int e;

   public t(s var1) {
      this.a_Ls = var1;
      this.a_i = 0;
      this.d = 0;
      this.b = 0;
      this.c = 0;
      this.e = 0;
      this.a_Ac = new char[]{' ', '@', '-', '_'};
   }

   public final void a(Graphics var1, int var2, int var3, int var4, int var5) {
      int var11 = var3 + var4 - this.e;
      int var6 = var3;
      int[] var7;
      (var7 = new int[4])[0] = var1.getClipX();
      var7[1] = var1.getClipY();
      var7[2] = var1.getClipWidth();
      var7[3] = var1.getClipHeight();
      var1.setClip(10, var3, this.c, var4);
      int var12 = 0;
      int var13 = this.a_As.length;
      int var8 = 10;
      if ((var5 & 1) > 0) {
         var8 = 10 + (this.c >> 1);
      } else if ((var5 & 8) > 0) {
         var8 = 10 + this.c;
      }

      while (var12 < var13 && var6 <= var11) {
         short var9 = this.a_As[var12];
         short var10;
         if ((var10 = this.a_As[var12 + 1]) > 0) {
            String var14;
            if (this.a_LString.charAt(var9 + var10 - 1) == '\r') {
               var14 = this.a_LString.substring(var9, var9 + var10 - 1);
            } else {
               var14 = this.a_LString.substring(var9, var9 + var10);
            }

            this.a_Ls.a(var1, var14, var8, var6 + this.e, var5);
         }

         var6 += this.d;
         var12 += 2;
      }

      var1.setClip(var7[0], var7[1], var7[2], var7[3]);
   }

   public final int a(String var1, int var2) {
      this.a_LString = var1;
      this.c = var2;
      int var3 = var1.length();
      this.d = this.a_Ls.a_i();
      short[] var4 = null;

      for (int var5 = 0; var5 < 2; var5++) {
         int var6 = 0;
         int var7 = 0;

         while (var7 < var3) {
            int var8 = 0;
            int var9 = var7;
            boolean var10 = false;

            while (var8 <= var2 && var9 < var3) {
               char var11;
               for (var11 = var1.charAt(var9); var7 == var9 && var11 == ' '; var11 = var1.charAt(++var9)) {
                  var7++;
               }

               if (var11 == '\n') {
                  var10 = true;
                  break;
               }

               int var12 = this.a_Ls.a_i(var11);
               if (var8 + var12 > var2) {
                  break;
               }

               var8 += var12;
               var9++;
            }

            if (!var10 && var9 < var3) {
               int var15 = -1;

               for (int var16 = 0; var16 < this.a_Ac.length; var16++) {
                  var15 = Math.max(var1.lastIndexOf(this.a_Ac[var16], var9), var15);
               }

               if (var15 != -1 && var15 > var7 && var15 < var9) {
                  var9 = var15;
                  if (var1.charAt(var15) == ' ') {
                     var10 = true;
                  } else {
                     var9++;
                     var10 = false;
                  }
               }
            }

            if (var4 != null) {
               var4[var6] = (short)var7;
               var4[var6 + 1] = (short)(var9 - var7);
            }

            var6 += 2;
            var7 = var9 + (var10 ? 1 : 0);
         }

         if (var5 == 0) {
            var4 = new short[var6];
         }
      }

      this.a_As = var4;
      return this.a_As.length >> 1;
   }

   // $VF: renamed from: a () int
   public final int a_i() {
      return this.a_As.length >> 1;
   }

   public final int b() {
      return this.d;
   }

   // $VF: renamed from: a (int) java.lang.String
   public final String a_LString(int var1) {
      int var4 = var1 << 1;
      short var2 = this.a_As[var4];
      short var5;
      if ((var5 = this.a_As[var4 + 1]) > 0) {
         String var3;
         if (this.a_LString.charAt(var2 + var5 - 1) == '\r') {
            var3 = this.a_LString.substring(var2, var2 + var5 - 1);
         } else {
            var3 = this.a_LString.substring(var2, var2 + var5);
         }

         return var3;
      } else {
         return "";
      }
   }

   // $VF: renamed from: a (int) void
   public final void a_v(int var1) {
      this.e += var1;
   }

   // $VF: renamed from: a () void
   public final void a_v() {
      this.b = 0;
      this.e = 0;
   }
}
