import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class GameMIDletBLOOD extends MIDlet {
   private volatile s a;

   public void startApp() {
      if (this.a == null) {
         this.a = new n(this);
         Display.getDisplay(this).setCurrent(this.a);
      } else {
         this.a.showNotify();
      }
   }

   public void destroyApp(boolean var1) {
      this.a.l(3);
   }

   public void pauseApp() {
      this.a.hideNotify();
   }
}
