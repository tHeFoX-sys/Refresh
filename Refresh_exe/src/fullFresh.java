import java.awt.*;
import java.awt.event.KeyEvent;

public class fullFresh {

    private boolean t = true;


    public fullFresh() throws AWTException {

        Robot robot = new Robot();



        while (isT()){

            robot.keyPress(KeyEvent.VK_WINDOWS);
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_SHIFT);
            robot.keyPress(KeyEvent.VK_B);
            robot.keyRelease(KeyEvent.VK_WINDOWS);
            robot.keyRelease(KeyEvent.VK_CONTROL);
            robot.keyRelease(KeyEvent.VK_SHIFT);
            robot.keyRelease(KeyEvent.VK_B);



         if(!isT()){

             setT(false);
          }
        }
      }


    public boolean isT() {
        return t;
    }

    public void setT(boolean t) {
        this.t = t;
    }
}
