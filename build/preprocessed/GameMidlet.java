import java.io.IOException;
import java.io.InputStream;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class GameMidlet extends MIDlet {
   public static byte CLIENT_TYPE = 1;
   public static int PORT = 14444;
   public static String IP = "";
   public static byte userProvider = 0;
   public static String clientAgent;
   public static GameMidlet instance;
   public static byte serverLogin = 0;
   public static final String VERSION = "1.8.8";
   public static final boolean NEW_VERSION = false;

   public GameMidlet() {
      Session_ME.gameAA().gameAD = Controller.gameAD();
      instance = this;
      UpdateServer.b1();// nhập ip
        //UpdateServer.a();// nhận qua https
      clientAgent = gameAB("agent.txt");
      userProvider = Byte.parseByte(gameAB("provider.txt"));
      System.out.println("AGENT: " + clientAgent + ", PROVIDER: " + userProvider);
      SplashScr.splashScrStat = 0;
      GameCanvas.currentScreen = new SplashScr();
      MotherCanvas.gI().gameAB = GameCanvas.gameAB();
      if (!MotherCanvas.gameAC) {
         (new Thread(MotherCanvas.gI())).start();
      }
   }

   protected void destroyApp(boolean var1) {
   }

   protected void pauseApp() {
   }

   protected void startApp() {
      Display.getDisplay(this).setCurrent(MotherCanvas.gI());
   }

   public static void gameAA(String var0) {
      if (!var0.equals("")) {
         try {
            instance.platformRequest(var0);
            instance.notifyDestroyed();
            return;
         } catch (ConnectionNotFoundException var1) {
            var1.printStackTrace();
         }
      }

   }

   private static String gameAB(String var0) {
      InputStream var3 = RMS.gameAA("/" + var0);

      try {
         byte[] var1 = new byte[var3.available()];
         var3.read(var1);
         var0 = new String(var1, "UTF-8");
      } catch (IOException var2) {
         var0 = "";
      }

      return var0;
   }
}
