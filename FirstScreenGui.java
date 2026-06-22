package Project;
import javax.swing.JScrollPane;
import javax.swing.event.MouseInputListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.table.TableModel;
import java.awt.event.*;

public class FirstScreenGui implements ActionListener  {
    
    
    JLabel Label1 , Label2,Label3;  // 1 for Email ,2:Password 3:AdminId
    JPasswordField PasswordField;
    JTextField TextField1; // 1 :EMail, 2: Password
    JButton Button1 , Button2 , Button3, button4  ; // 1: SignUp 2 : Login 3: Admin 4: button 4 User Login 
    JFrame Frame;
    JPanel Panel1, Panel2;
    JTextField AdminId;
  
public static ProductGui sProductGui = new ProductGui();
    
    
  
   public void adminGuiCall ()
    {  
        Frame = new JFrame("Cash And Carry");
        Panel1 = new JPanel();
        Panel1.setLayout(null);
        Panel1.setBounds(50, 50, 1800, 900); 
        Panel1.setBackground(Color.GRAY);
        
        Panel2 = new JPanel();
        Panel2.setLayout(null);
        Panel2.setBounds(900, 300, 300, 150); 
        Panel2.setBackground(Color.green);
        Panel2.setVisible(false);
        Label3 = new JLabel("Enter Your Admin Id");
        Label3.setBounds(50,30,200,30);
        Button3 = new JButton("Login");
        Button3.setBounds(100, 100,80 ,  30);
        Button3.addActionListener(this);
        
        AdminId = new JTextField();
        AdminId.setBounds(50,60,200,30);
        Panel2.add(Label3);
        Panel2.add(AdminId);
        Panel2.add(Button3);
        
        
        Label1 = new JLabel("Enter Your Email");
        Label1.setBounds(900, 450, 200, 30);
        TextField1 = new JTextField();
       
        TextField1.setBounds(900,480,200,30);
        Panel1.add(TextField1);
        Panel1.add(Label1);  
        
        Label2 = new JLabel("Enter Your Password");
        Label2.setBounds(900, 510, 200, 30);
        PasswordField = new JPasswordField();
        PasswordField.setBounds(900, 540, 200, 30);
        Panel1.add(Label2);
        Panel1.add(PasswordField);
        
        Button1 = new JButton("Signup");
        Button1.setBounds(900, 590, 80, 30);
        Panel1.add(Button1);
        Button1.addActionListener(this);
        
        Button2 = new JButton("Login");
        Button2.setBounds(1020,590,80,30);
        Panel1.add(Button2);
        Button2.addActionListener(this);
        
        
        Frame.add(Panel2);
        
        Frame.add(Panel1);
        
        
        Frame.setSize(1800, 1500);
        Frame.setLayout(null);        
        Frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Frame.setVisible(true);
        
    }
   
@Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Button1) {
            SignUpGui s1 = new SignUpGui();
            s1.singUPCall();
        }
            
        if (e.getSource() == Button2) {
            String userEmail = TextField1.getText();
            String userPassword = new String(PasswordField.getPassword());
           
            if(userEmail.equals("Admin") && userPassword.equals("Admin123")) {
             
                Panel1.setVisible(false);
                Panel2.setVisible(true); 
            }
            else {

                User u = new User();
                u.Login(userEmail, userPassword, Frame, Panel1, Panel2);
            }
        }

        if (e.getSource() == Button3) {
            Admin a1 = new Admin();
            String adminId = AdminId.getText();
            a1.verifyAdminId(adminId, Frame);
        }
    }
}