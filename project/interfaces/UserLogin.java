package interfaces;
import classes.*;
import javax.swing.JButton;



public interface UserLogin {

    
    void handleLogin(String userType, String username, String password);

    
    boolean checkEmployeeLogin(String username, String password);

    
    void customizeButton(JButton button);
}
