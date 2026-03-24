package interfaces;
import classes.*;

import javax.swing.*;

public interface SignUpUI {

    
    void initializeUI();

    String getFirstName();

  
    String getLastName();

   
    String getEmail();

    String getPassword();

    void clearFields();

    void signUp();

    
    void customizeButton(JButton button);

    
    JTextField createTextField();
}
