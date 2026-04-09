package config;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import main.LoginFrame;

public class SessionGuard {

    public static boolean checkAccess(JFrame frame) {
        if (session.getInstance().getUserId() == 0) {
            JOptionPane.showMessageDialog(frame, "Please login first!");
            frame.dispose();
            return false;
        }
        return true;
    }
    
     
}
