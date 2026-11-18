import javax.microedition.lcdui.Graphics;

/**
 * The desktop options screen ("PC options"), drawn with the game's bitmap fonts (f.a: the menu font,
 * f.c: the small font) and the game's own softkey bar, so it reads as part of the original menus.
 *
 * Reached from the Options group of the main menu: menu item 9 (the language submenu, which the game
 * always hides) becomes a visible action with this label when the host installs the desktop menus
 * (PortConfig.desktop; the oracle never does). It runs as game state 60 (n.k): n.b_v hands it the
 * frame's input and n.a(Graphics) draws it; Back returns to the menu it came from. The settings live
 * in the host (PortNative.setting*).
 *
 * Game members used, through helpers patched into n (no fields are added): portState (n.k),
 * portKeys (the frame's menu input: n.k up, l down, m left, n right, o fire, q select, r/s back),
 * portString (the game's strings) and portSoftkeys (n.d, the softkey bar).
 */
final class PortMenu {
   static final int STATE = 60;
   static final int ITEM = 9;
   static final String ENTRY = "PC options";
   private static final String[] PAGES = new String[]{"Display", "Audio", "Keyboard", "Gamepad"};
   private static final int VISIBLE = 12;

   static int returnState;
   /** The canvas the screen was last drawn on (closing asks it for a full repaint). */
   private static n canvas;
   static int page = -1;
   static int row;
   static int topRow;
   static int scroll;

   /** Menu item 9 as loaded: the PC options action when the desktop menus are on, else hidden (as the game does). */
   static int item(int v) {
      if (!PortConfig.desktop) {
         return v & -2049;
      }

      return v & ~61440 & ~0xFF0000 | 4096 | 2048;
   }

   /** The label the menu draws for item index i (the game's string otherwise). */
   static String label(int i, String original) {
      return i == ITEM && PortConfig.desktop ? ENTRY : original;
   }

   static void open() {
      returnState = n.portState();
      page = -1;
      row = 0;
      topRow = 0;
      scroll = 0;
      n.portState(STATE);
   }

   private static void close() {
      PortNative.settingsClosed();
      n.portState(returnState);
      if (canvas != null) {
         canvas.n(); // the menu redraws its backdrop only on a full repaint (s.q)
      }
   }

   private static int count() {
      return page < 0 ? PAGES.length : PortNative.settingCount(page);
   }

   /** n.b_v for state 60: the frame's input. */
   static void update() {
      int keys = n.portKeys();
      int rows = count();
      if (PortNative.settingCapturing()) {
         return;
      }

      if (rows > 0 && (keys & 1) != 0) {
         row = (row + rows - 1) % rows;
      } else if (rows > 0 && (keys & 2) != 0) {
         row = (row + 1) % rows;
      } else if ((keys & 64) != 0) {
         if (page < 0) {
            close();
         } else {
            page = -1;
            row = topRow;
            scroll = 0;
         }
      } else if (page < 0) {
         if ((keys & (16 | 32 | 8)) != 0) {
            topRow = row;
            page = row;
            row = 0;
            scroll = 0;
         }
      } else if (rows > 0) {
         if ((keys & 4) != 0) {
            PortNative.settingChange(page, row, -1);
         } else if ((keys & 8) != 0) {
            PortNative.settingChange(page, row, 1);
         } else if ((keys & (16 | 32)) != 0) {
            PortNative.settingChange(page, row, 0);
         }
      }
   }

   /** n.a(Graphics) for state 60. */
   static void paint(n canvas, Graphics g) {
      PortMenu.canvas = canvas;
      int w = PortConfig.width();
      int h = PortConfig.HEIGHT;
      int rows = count();
      if (row >= rows) {
         row = rows > 0 ? rows - 1 : 0;
      }

      if (row < scroll) {
         scroll = row;
      }

      if (row >= scroll + VISIBLE) {
         scroll = row - VISIBLE + 1;
      }

      g.setClip(0, 0, w, h);
      g.setColor(0);
      g.fillRect(0, 0, w, h);
      canvas.a(f.a_ALj);
      int big = canvas.a_i();
      canvas.a(g, page < 0 ? ENTRY : PAGES[page], w >> 1, 24 + big, 65);
      g.setColor(8392704);
      g.drawLine(w / 6, 34 + big, w - w / 6, 34 + big);
      canvas.a(f.c_ALj);
      int line = canvas.a_i() + 10;
      int top = 60 + big;
      for (int i = scroll; i < rows && i < scroll + VISIBLE; i++) {
         int y = top + (i - scroll) * line + line;
         if (page < 0) {
            canvas.a(f.a_ALj);
            canvas.a(g, i == row ? "< " + PAGES[i] + " >" : PAGES[i], w >> 1, y + 6, 65);
            canvas.a(f.c_ALj);
         } else {
            canvas.a(i == row ? f.a_ALj : f.c_ALj);
            canvas.a(g, PortNative.settingName(page, i), w / 8, y, 36);
            canvas.a(g, PortNative.settingValue(page, i), w - w / 8, y, 40);
         }
      }

      canvas.a(f.c_ALj);
      if (scroll > 0) {
         canvas.a(g, "...", w >> 1, top, 65);
      }

      if (scroll + VISIBLE < rows) {
         canvas.a(g, "...", w >> 1, top + (VISIBLE + 1) * line, 65);
      }

      if (!PortNative.settingCapturing()) {
         n.portSoftkeys(canvas, g);
      }
   }
}
