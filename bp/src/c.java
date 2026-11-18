public final class c {
   // $VF: renamed from: a byte[]
   private byte[] a_Ab;
   // $VF: renamed from: a int
   private int a_i;
   // $VF: renamed from: a boolean
   public boolean a_z;

   public c() {
   }

   public c(byte[] var1) {
      this.a(var1);
   }

   public final void a(byte[] var1) {
      this.a_Ab = new byte[var1.length];
      System.arraycopy(var1, 0, this.a_Ab, 0, var1.length);
      this.a_i = 0;
   }

   public final int a(n var1) {
      boolean var2 = true;

      int var3;
      for (var3 = 0; var2; var3++) {
         boolean var7 = false;
         int var8;
         if ((var8 = this.a()) == Integer.MIN_VALUE) {
            this.a_z = true;
            break;
         }

         int var4 = 1;
         if (var8 == 2) {
            var4 += 2;
         } else if (var8 == 5) {
            var4 += 3;
         } else if (var8 == 6) {
            var4 += 2;
         } else if (var8 == 7) {
            var4 += 2;
         } else if (var8 == 8) {
            var4++;
         } else if (var8 == 9) {
            var4 += 2;
         } else if (var8 == 10) {
            var4++;
         } else if (var8 == 11) {
            var4++;
         } else if (var8 == 13) {
            var4 += 2;
         } else if (var8 == 14) {
            var4++;
         } else if (var8 == 17) {
            var4++;
         } else if (var8 == 18) {
            var4++;
         } else if (var8 == 19) {
            var4 += 4;
         } else if (var8 == 20) {
            var4++;
         } else if (var8 == 21) {
            var4++;
         } else if (var8 == 24) {
            var4 += 5;
         } else if (var8 == 26) {
            var4++;
         } else if (var8 == 28) {
            var4++;
         } else if (var8 == 29) {
            var4 += 2;
         } else if (var8 == 30) {
            var4 += 2;
         } else if (var8 == 31) {
            var4 += 2;
         } else if (var8 == 34) {
            var4 += 4;
         } else if (var8 == 36) {
            var4 += 3;
         }

         int[] var5;
         (var5 = new int[var4])[0] = var8;

         for (int var9 = 1; var9 < var4; var9++) {
            var5[var9] = this.a();
         }

         int[] var13 = var5;
         n var10 = var1;
         int var14 = var13[0];
         byte var6 = -1;
         if (var14 == 1) {
            var10.d_v();
            var6 = 1;
         } else if (var14 == 3) {
            var10.e();
            var6 = 1;
         } else if (var14 == 2) {
            var10.a(var13[1], var13[2]);
            n.g(2);
            var6 = 1;
         } else if (var14 == 5) {
            a var15;
            if ((var15 = n.a_La(var13[1])) != null) {
               n.b(var15, var13[2] * q.b_i, var13[3] * q.c_i);
            }

            var6 = 0;
         } else if (var14 == 6) {
            n.a(n.a_La, var13[1] * q.b_i, var13[2] * q.c_i);
            var6 = 0;
         } else if (var14 == 7) {
            a var16;
            if ((var16 = n.a_La(var13[1])) != null) {
               n.a(var16, var13[2]);
               var10.c(var16, 30);
            }

            var6 = 0;
         } else if (var14 == 8) {
            int var17 = var13[1];
            if (var13[1] == 0 || var13[1] == 1) {
               var17 = n.c_i;
            }

            var10.c_v(var17);
            var6 = 0;
         } else if (var14 == 9) {
            a var18;
            if ((var18 = n.a_La(var13[1])) != null) {
               var18.a(var13[2] == 1);
            }

            var6 = 0;
         } else if (var14 == 10) {
            n.a_La.a(var13[1] == 1);
            var6 = 0;
         } else if (var14 == 19) {
            var10.a_La(var13[1], var13[2], var13[3] * q.b_i, var13[4] * q.c_i);
            var6 = 0;
         } else if (var14 == 20) {
            a var19;
            if ((var19 = n.a_La(var13[1])) != null) {
               var10.c(var19, 12);
            }

            var6 = 0;
         } else if (var14 == 11) {
            n.b(false);
            a var20;
            if ((var20 = n.a_La(var13[1])) != null) {
               e.a(var20.e() - n.a_i, var20.f() - n.b_i);
            }

            var6 = 0;
         } else if (var14 == 12) {
            n.b(false);
            e.a(n.a_La.e() - n.a_i, n.a_La.f() - n.b_i);
            var6 = 0;
         } else if (var14 == 13) {
            n.b(false);
            e.a(var13[1] * q.b_i - n.a_i, var13[2] * q.c_i - n.b_i);
            var6 = 0;
         } else if (var14 == 14) {
            n.b(true);
            a var21;
            if ((var21 = n.a_La(var13[1])) != null) {
               n.a_v(var21);
            }

            var6 = 0;
         } else if (var14 == 15) {
            n.b(true);
            n.a_v(n.a_La);
            var6 = 0;
         } else if (var14 == 16) {
            n.a_v(null);
            n.b(true);
            var6 = 0;
         } else if (var14 == 17) {
            e.a_z = var13[1] == 1;
            var6 = 0;
         } else if (var14 == 21) {
            var10.a(var13[1] == 1);
            var6 = 1;
         } else if (var14 == 22) {
            var10.f();
            var6 = 1;
         } else if (var14 == 23) {
            var10.g();
            var6 = 1;
         } else if (var14 == 18) {
            n.f(var13[1]);
            var6 = 1;
         } else if (var14 == 24) {
            n.a(var13[1] * q.b_i, var13[3] * q.b_i, var13[2] * q.c_i, var13[4] * q.c_i, var13[5]);
            var6 = 0;
         } else if (var14 == 25) {
            n.c_v();
            var6 = 0;
         } else if (var14 == 26) {
            var10.d(var13[1]);
            var6 = 0;
         } else if (var14 == 29) {
            a var22;
            if ((var22 = n.a_La(var13[1])) != null) {
               n.b(var22, var13[2]);
            }

            var6 = 0;
         } else if (var14 == 30) {
            a var23;
            if ((var23 = n.a_La(var13[1])) != null) {
               var23.b_b = (byte)var13[2];
            }

            var6 = 0;
         } else if (var14 == 31) {
            a var24;
            if ((var24 = n.a_La(var13[1])) != null) {
               var24.b_s = (short)var13[2];
            }

            var6 = 0;
         } else if (var14 == 28) {
            var10.b_v(var13[1] - 1);
            var6 = 0;
         } else if (var14 == 27) {
            n.a_v();
            n.a_z = true;
            var6 = 0;
         } else if (var14 == 33) {
            var10.i();
            var6 = 1;
         } else if (var14 == 32) {
            var10.h();
            var6 = 1;
         } else if (var14 == 34) {
            n.b(var13[1], var13[2] << 16 | var13[3] << 8 | var13[3]);
            var6 = 0;
         } else if (var14 == 35) {
            n.b_z = false;
            var6 = 0;
         } else if (var14 == 36) {
            n.a(var13[1], var13[2] * q.b_i, var13[3] * q.c_i);
            var6 = 0;
         } else if (var14 == 37) {
            n.e(0);
            var6 = 0;
         }

         byte var12 = var6;
         if (var6 < 0) {
            break;
         }

         var2 = var12 == 0;
      }

      return var3;
   }

   private int a() {
      if (this.a_i < this.a_Ab.length - 1) {
         int var2 = (this.a_Ab[this.a_i] & 255) << 8 | this.a_Ab[this.a_i + 1] & 255;
         this.a_i += 2;
         return (short)var2;
      } else {
         return Integer.MIN_VALUE;
      }
   }
}
