import java.io.ByteArrayInputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class l {
   // $VF: renamed from: a s
   private s a_Ls;
   // $VF: renamed from: a int
   private int a_i;
   // $VF: renamed from: a boolean
   private volatile boolean a_z;
   // $VF: renamed from: b int
   private int b_i;
   // $VF: renamed from: a int[]
   private int[] a_Ai;
   // $VF: renamed from: b int[]
   private int[] b_Ai;
   private int c;
   // $VF: renamed from: a javax.microedition.media.Player[]
   private Player[] a_ALPlayer;
   // $VF: renamed from: a javax.microedition.media.Player
   private Player a_LPlayer;
   private static int d = 70;

   // $VF: renamed from: a () void
   public final synchronized void a_v() {
      if (!this.a_z) {
         this.a_z = true;
         this.b(-1);
      }
   }

   // $VF: renamed from: a () boolean
   private boolean a_z() {
      return !this.a_z && this.a_Ls.j_z;
   }

   public final void a(boolean var1) {
      if (!this.a_z()) {
         this.b();
         this.a_Ls.j_z = true;
         this.a_Ls.k();
      }
   }

   public final synchronized void a(int var1, int var2, int var3, int var4) {
      if (!this.a_z) {
         if (this.a_ALPlayer[var1] != null) {
            this.b(var1);
         }

         this.a_Ai[var1] = -1;
         this.b_Ai[var1] = 1;

         try {
            this.a_ALPlayer[var1] = a_LPlayer(var2);
            return;
         } catch (Exception var5) {
         }
      }
   }

   // $VF: renamed from: a (int) javax.microedition.media.Player
   private static Player a_LPlayer(int var0) {
      Player var1 = null;

      try {
         byte[] var2 = r.b(var0);
         byte var3;
         String var4 = (var3 = r.a_Ab[var0 & 1023]) == 1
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
         for (int var2 = 0; var2 < this.a_i; var2++) {
            this.b(var2);
         }
      } else {
         if (this.c == var1 || this.b_i == var1) {
            this.b();
         }

         if (this.a_ALPlayer[var1] != null) {
            this.a_ALPlayer[var1].close();
            this.a_ALPlayer[var1] = null;
         }
      }
   }

   // $VF: renamed from: a (int) void
   public final synchronized void a_v(int var1) {
      if (this.a_z() && (this.b_i < 0 || this.b_Ai[this.b_i] <= this.b_Ai[var1])) {
         if (this.c >= 0) {
            this.b();
         }

         Player var2 = this.a_ALPlayer[var1];
         this.b_i = -1;
         if (var2 != null) {
            try {
               var2.setLoopCount(this.a_Ai[var1]);
            } catch (Exception var4) {
            }

            try {
               var2.start();
            } catch (Exception var3) {
            }

            this.a_LPlayer = var2;
            this.b_i = var1;
         }
      }
   }

   public final synchronized void b() {
      if (this.a_LPlayer != null) {
         try {
            if (this.a_LPlayer.getState() == 400) {
               this.a_LPlayer.stop();
            }
         } catch (Throwable var1) {
         }

         this.a_LPlayer = null;
      }

      this.b_i = -1;
      this.c = -1;
   }

   public l(s var1, int var2) {
      this.a_Ls = var1;
      this.b_i = -1;
      this.a_i = 5;
      this.a_Ai = new int[5];
      this.b_Ai = new int[5];
      this.c = -1;
      this.a_ALPlayer = new Player[5];
      var1.a_Ll = this;
   }
}
