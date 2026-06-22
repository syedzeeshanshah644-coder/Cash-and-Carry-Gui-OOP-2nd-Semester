package Project;
import javax.swing.JScrollPane;
import javax.swing.event.MouseInputListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.table.TableModel;
import java.awt.event.*;

public class User extends Person implements ActionListener {

   
    private Admin a = new Admin();
    
    
    JFrame frame;
    JPanel panel;
    
    ProductGui g;
    
    public User() {
        super();
    }
    
    
    public User(String Email, String Password) {
      super(Email,Password);
       
    }
    
    

   
    public void setPassword(String Password) {
        super.Password =Password;
    }


    public void setEmail(String Email) {
        super.Email=Email; 
    }


    
    String getPassword() {
        return super.getPassword(); 
    }


    String getEmail() {
        return super.getEmail(); 
    }

 public boolean Signup(String Email, String Password) {

    if (Email.equals("") || Password.equals("")) {
        return false;
    }
    
    else
    {
    super.Email = Email;
    super.Password = Password;
    JOptionPane.showMessageDialog(frame, "Signup Succsesful sho");
    
    }
    return true;

        
        
    }
public boolean Login(String Email, String Password, JFrame frame, JPanel p1, JPanel p2) {

    if (Email.equals("") || Password.equals("")) {
        JOptionPane.showMessageDialog(frame, "Please Fill All Fields");
        return false;
    }

 
   if (Email.equals("User") && Password.equals("User123")) {

        p1.setVisible(false);

  
        UserViewScreen u = new UserViewScreen(FirstScreenGui.sProductGui);
        u.userCall();

        return true;
    }
   else {
        JOptionPane.showMessageDialog(frame, "Invalid Email or Password");
        return false;
    }
   
    
}
   
public void search(int Id, ProductGui g) 
{  
   
    a.search(Id, g);
    
    
}

public void Logout(int response, JFrame userFrame) {
    if (response == JOptionPane.YES_OPTION) {
      
        userFrame.dispose(); 
        
        FirstScreenGui f = new FirstScreenGui();
        f.adminGuiCall();
        
        JOptionPane.showMessageDialog(null, "User Logged Out Successfully!");
    }
}


public void buyProduct(int productId, double price) {
 
    
    for (int i=0; i<g.productCount;i++)
    {
        if(productId == g.productList[i].getProductId())
        {
            
        }
        
    }
    
}



@Override
    public void actionPerformed(ActionEvent e) {
       
    }

    
   




    }
    
  
        
    
    

    
    
    


    
    
    
    
    
    

 

    

