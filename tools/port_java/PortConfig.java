/**
 * Desktop configuration, read by the patched game (tools/port_patches.py).
 *
 * Blood+ lays out every screen from the static screen size n.p_i x n.r_i (n.f(w, h), called with
 * 800 x 480 when the game starts), so the wide screen is that size with a larger width: menus, the
 * HUD and the camera follow it. The canvas itself keeps reporting 800 (the game ignores input and
 * shows its "turn the phone" screen at any other getWidth()), and the few places that hard-code 800
 * (the parallax backdrops' tiling) use the screen width instead.
 *
 * At screenWidth 800 every helper returns the original value, the configuration j2pk oracle compares
 * with the original class files. A width chosen while the game runs re-runs n.f (widthChanged).
 */
final class PortConfig {
   static final int BASE = 800;
   static final int HEIGHT = 480;

   static int screenWidth = BASE;
   /** The host installed the desktop menus (the PC options entry); never in the oracle's runs. */
   static boolean desktop;

   /** The screen width the game lays out for. */
   static int width() {
      return screenWidth;
   }

   // ---- smooth motion: labels for the host's in-between frames (they never change game state)
   //
   // Gameplay (n.a, state 6) draws the scrolling layers (v, ring buffers), then the world translated
   // by the camera (e.a_i, e.b_i) with its actors, then the HUD. Each layer is labelled with where it
   // is on screen; between two ticks the host moves its draws part of the way. Off when smooth motion
   // is off (the host's interpolation setting), so the buffers are not snapshotted for nothing.

   static boolean smooth;
   private static int tiles;

   /** The top of the game's paint: scrolling layers are numbered from here. */
   static void beginFrame() {
      tiles = 0;
      if (smooth) {
         PortNative.layerScreen();
      }
   }

   /** A scrolling layer (v): a ring buffer scrolled to (x, y), or drawn tile by tile when not a ring. */
   static void tiles(javax.microedition.lcdui.Image buffer, int w, int h, int x, int y, boolean ring) {
      int id = tiles++;
      if (smooth) {
         if (ring) {
            PortNative.tileBuffer(buffer, w, h);
         }

         PortNative.layerTiles(id, -x, -y);
      }
   }

   /** Following draws move with the camera. */
   static void world() {
      if (smooth) {
         PortNative.layerWorld(-e.a_i, -e.b_i);
      }
   }

   /** Following draws are one actor (until world() or screen()). */
   static void actor(o actor) {
      if (smooth) {
         PortNative.layerActor(actor, actor.e() - e.a_i, actor.f() - e.b_i);
      }
   }

   /** Following draws are fixed to the screen. */
   static void screen() {
      if (smooth) {
         PortNative.layerScreen();
      }
   }

   /** A width chosen while the game runs (the window resized in auto mode): lay out for it now. */
   static void widthChanged() {
      n.f(screenWidth, HEIGHT);
   }
}
