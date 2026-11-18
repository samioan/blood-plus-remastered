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

   /** The screen width the game lays out for. */
   static int width() {
      return screenWidth;
   }

   /** A width chosen while the game runs (the window resized in auto mode): lay out for it now. */
   static void widthChanged() {
      n.f(screenWidth, HEIGHT);
   }
}
