import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class l {
   private s a;
   private int a;
   private volatile boolean a;
   private int b;
   private int[] a;
   private int[] b;
   private int c;
   private Player[] a;
   private Player a;
   private static int d = 70;

   public final synchronized void a() {
      if (!this.a) {
         this.a = true;
         this.b(-1);
      }
   }

   private boolean a() {
      return !this.a && this.a.j;
   }

   public final void a(boolean var1) {
      if (!this.a()) {
         this.b();
         this.a.j = true;
         this.a.k();
      }
   }

   public final synchronized void a(int var1, int var2, int var3, int var4) {
      if (!this.a) {
         if (this.a[var1] != null) {
            this.b(var1);
         }

         this.a[var1] = -1;
         this.b[var1] = 1;

         try {
            this.a[var1] = a(var2);
            return;
         } catch (Exception var5) {
         }
      }
   }

   private static Player a(int var0) {
      Player var1 = null;

      try {
         byte[] var2 = r.b(var0);
         byte var3;
         String var4 = (var3 = r.a[var0 & 1023]) == 1
            ? "audio/x-wav"
            : (var3 == 2 ? "audio/mpeg" : (var3 == 3 ? "audio/amr" : (var3 == 8 ? "audio/x-tone-seq" : (var3 == 9 ? "audio/imelody" : "audio/midi"))));
         (var1 = Manager.createPlayer(new ByteArrayInputStream(var2), var4)).realize();
         VolumeControl var5;
         if ((var5 = (VolumeControl)var1.getControl("VolumeControl")) != null) {
            var5.setLevel(d);
         }
      } catch (Exception var6) {
      }

      return var1;
   }

   private synchronized void b(int var1) {
      if (var1 == -1) {
         for (int var2 = 0; var2 < this.a; var2++) {
            this.b(var2);
         }
      } else {
         if (this.c == var1 || this.b == var1) {
            this.b();
         }

         if (this.a[var1] != null) {
            this.a[var1].close();
            this.a[var1] = null;
         }
      }
   }

   public final synchronized void a(int var1) {
      if (this.a() && (this.b < 0 || this.b[this.b] <= this.b[var1])) {
         if (this.c >= 0) {
            this.b();
         }

         Player var2 = this.a[var1];
         this.b = -1;
         if (var2 != null) {
            try {
               var2.setLoopCount(this.a[var1]);
            } catch (Exception var4) {
            }

            try {
               var2.start();
            } catch (Exception var3) {
            }

            this.a = var2;
            this.b = var1;
         }
      }
   }

   public final synchronized void b() {
      if (this.a != null) {
         try {
            if (this.a.getState() == 400) {
               this.a.stop();
            }
         } catch (Throwable var1) {
         }

         this.a = null;
      }

      this.b = -1;
      this.c = -1;
   }

   public l(s var1, int var2) {
      this.a = var1;
      this.b = -1;
      this.a = 5;
      this.a = new int[5];
      this.b = new int[5];
      this.c = -1;
      this.a = new Player[5];
      var1.a = this;
   }
}
