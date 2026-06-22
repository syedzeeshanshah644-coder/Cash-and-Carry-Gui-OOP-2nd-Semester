package Project;

import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Admin extends Person implements ActionListener {

    private String adminId = "F122";
    private ProductGui p;
    private Complaint c = new Complaint();
    
   
    public Admin() 
    {
        this.adminId = "F122";
    }
    
    public Admin(String Email, String Password)
    {
        super(Email, Password);
    }

    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    @Override
    String getEmail() {
        return super.getEmail();
    }

    @Override
    public void setPassword(String Password) {
        super.setPassword(Password);
    }

    @Override
    public void setEmail(String Email) {
        super.setEmail(Email);
    }

    @Override
    String getPassword() {
        return super.getPassword();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
    }

    public boolean Signup(String Email, String Password) {
        super.Email = Email;
        super.Password = Password;
        return true;
    }
public void verifyAdminId(String inputId, JFrame currentFrame) {
        if (inputId.equals(this.getAdminId())) {
           
            AdminViewScreen a = new AdminViewScreen(FirstScreenGui.sProductGui);
            a.adminCall();
        } else {
            JOptionPane.showMessageDialog(currentFrame, "Invalid Admin ID");
        }
    }

  public void Logout(int response, JFrame adminFrame) {
    if (response == JOptionPane.YES_OPTION) {
      
        adminFrame.dispose(); 
        
     
        FirstScreenGui f = new FirstScreenGui();
        f.adminGuiCall();
        
        JOptionPane.showMessageDialog(null, "Admin Logged Out Successfully!");
    }
}
    
    
    
    public boolean Login(String Email, String Password, JFrame frame, JPanel p1, JPanel p2) {
        if (Email.equals("") || Password.equals("")) {
            JOptionPane.showMessageDialog(frame, "Please Fill All Fields");
            return false;
        }

        if (Email.equals("Admin") && Password.equals("Admin123")) {
            p1.setVisible(false);
            p2.setVisible(true);
            return true;
        } else {
            JOptionPane.showMessageDialog(frame, "Invalid Email or Password");
            return false;
        }
    }
   
    
    
   public void AddProduct(String name, double price, int quantity, ProductGui gui) {
    if (gui.productCount < gui.productList.length) {
        
        int autoId = 101 + gui.productCount; 
        
       
        Product p = new Product(autoId, name, price, quantity);
        
       
        gui.productList[gui.productCount] = p; 
        gui.productCount++;
        
        JOptionPane.showMessageDialog(null, "Product Added Successfully");
    } else {
        JOptionPane.showMessageDialog(null, "Inventory is Full");
    }
} 
    
   
   public void updateProduct(int Id, String Name ,double Price , int Quantity, ProductGui gui)
   {
      for(int i = 0 ; i < gui.productCount; i++)
          if (gui.productList[i] != null)
          {
      {
          if(Id== gui.productList[i].getProductId())
          {
           
              gui.productList[i].setProductName(Name);
              gui.productList[i].setProductPrice(Price);
              gui.productList[i].setProductQuantity(Quantity);
          break;
          }
      }
          }
       
       
   }
    
  public void removeProduct(int Id, ProductGui g) {
    int found = 0;
    
    for (int i = 0; i < g.productCount; i++) {
        if (g.productList[i] != null) {
            if (Id == g.productList[i].getProductId()) {
                int response = JOptionPane.showConfirmDialog(null,"Are You Sure To Remove This Product","Product Remove Confirmation", 
                    JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE
                );
                
                if (response == JOptionPane.YES_OPTION) {
                   
                   
                    g.productList[i].setProductName("Removed");
                    g.productList[i].setProductPrice(0.0);
                    g.productList[i].setProductQuantity(0);
                   
                    
                    JOptionPane.showMessageDialog(null, "Product Removed");
                    found++;
                } else {
                    found++; 
                }
                break; 
            }
        }
    }
    
    if (found == 0) {
        JOptionPane.showMessageDialog(null, "Invalid Product Id");
    }
} 
      public void search(int Id , ProductGui g)
    {int found = 0;
        for (int i=0;i<g.productCount;i++)
        {
            if(Id == g.productList[i].getProductId() && g.productList[i].getProductName() == "Removed")
            {
                   JOptionPane.showMessageDialog(null, "This Item Is Removed");
                   found++;
                   break;
                
              
                
            }
           
            
            else if(Id == g.productList[i].getProductId())
            {
                
               JOptionPane.showMessageDialog(null, "This Item Is Available \n" + "Product Name: " + g.productList[i].getProductName()
               +"\nProduct Price:"+g.productList[i].getProductPrice()+"\nProduct Quantity:"+g.productList[i].getProductQuantity());
              
                found++;
                break;
                
                
            }
       
        }
        
         if (found==0)
        {
            JOptionPane.showMessageDialog(null, "This  Id Item Is not Availible");
            
        }
        
    }
    
        public void viewComplaint()
    {
        JOptionPane.showMessageDialog(null,"User Id is: "+ c.getUserId() + "\nThe complaint is:\n "+c.getMsg());
        
        
    }
      
      
}