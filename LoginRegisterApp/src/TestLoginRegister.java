import java.awt.*;       // Using AWT layouts
import java.awt.event.*; // Using AWT event classes and listener interfaces
import javax.swing.*;    // Using Swing components and containers

public class TestLoginRegister {
	// The entry main() method
	   public static void main(String[] args) {
	      // Run the GUI construction in the Event-Dispatching thread for thread-safety
	      SwingUtilities.invokeLater(new Runnable() {
	         @Override
	         public void run() {
	            LoginPage lp = new LoginPage(); // Let the constructor do the job
	         }
	      });
	   }

}
