
package Project;

import javax.swing.JScrollPane;
import javax.swing.event.MouseInputListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.table.TableModel;
import java.awt.event.*;

public class SignUpGui implements ActionListener {
        JLabel Label1, Label2 ;
        JFrame Frame;
        JPanel Panel1;
        JTextField TextField1; 
        JPasswordField PasswordField;
        JButton Button1,Button2;
        
    
    
    void singUPCall()
    {
        
        Frame = new JFrame("Cash And Carry");
        Panel1 = new JPanel();
        Panel1.setLayout(null);
        Panel1.setBounds(50, 50, 1800, 900); 
        Panel1.setBackground(Color.GRAY);
        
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
        
        Button1 = new JButton("Save");
        Button1.setBounds(900, 590, 80, 30);
        Panel1.add(Button1);
        Button1.addActionListener(this);
        
        Button2 = new JButton("Back");
        Button2.setBounds(1020,590,80,30);
        Panel1.add(Button2);
        Button2.addActionListener(this);
        
        
        Frame.add(Panel1);
        
        
        Frame.setSize(1800, 1500);
        Frame.setLayout(null);        
        Frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Frame.setVisible(true);
        
       
        
    }
    
    
    
    
    
@Override  
public void actionPerformed(ActionEvent e) {

    if(e.getSource() == Button1)
    {
      
        

        String userEmail = TextField1.getText();
        String userPassword = new String(PasswordField.getPassword());
        
          User  s = new User();
         s.Signup(userEmail, userPassword);

    }

    if(e.getSource() == Button2) {
        Frame.dispose();
    }
}
    public static void main(String[] args)
    {
     
        SignUpGui s = new SignUpGui();
        s.singUPCall();
        
    }
    
    
    
}
