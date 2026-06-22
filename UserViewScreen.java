/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Project;

import javax.swing.JScrollPane;
import javax.swing.event.MouseInputListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.table.TableModel;
import java.awt.event.*;
/**
 *
 * @author Shani
 */
public class UserViewScreen implements  ActionListener{
    
    
static ProductGui g;

Complaint c =new Complaint();
Cart ca = new Cart();
Payment p = new Payment();


public UserViewScreen(ProductGui gui) {
    this.g = gui;
}

public UserViewScreen() {
    this.g = new ProductGui();
}
    
    
    
    
    
    
    JFrame frame ,cFrame , paymentFrame;
    JButton button1 , button2   , button3 , button4 ,cButton/*for cart*/ ,cButtonBuy; //  Button1 for View Product , 2 for buy ,3 for serch 
   JButton online,cash , viewCart;
    
    
    DefaultTableModel tableModel;
    JTextField searchField,cTextField;
    JTable table;
    JScrollPane scrollPane;
    JButton Complaint ,Cart;
    JLabel cLabel;
   
    // complaint
    JLabel idLabel,msgLabel,userIdLabel;
    JTextField idTextField,msgTextField,userIdTextField;
    JButton submit;// for submit complaint 
    JFrame comFrame;
    
    
           public void TableData() {
        tableModel.setRowCount(0);  //for clear do not repeat
        if (g != null && g.productList != null) {
            for (int i = 0; i < g.productList.length; i++) {
                if (g.productList[i] != null) {
                    Product p = g.productList[i];
                    
                    Object[] row = new Object[4];
                    row[0] = p.getProductName();
                    row[1] = p.getProductPrice();
                    row[2] = p.getProductId();
                    row[3] = p.getProductQuantity();
                    
                    tableModel.addRow(row);
                }
            }
        }
    }
    
 public void userCall()
    {
       frame = new JFrame("Product List");
       
      
        JLabel searchLabel = new JLabel("Search Product:");
        searchLabel.setBounds(50, 20, 120, 30);
        frame.add(searchLabel);
        
        button2 = new JButton("Buy");
        button2.setBounds(1750,20,80,30);
        button2.addActionListener(this);
        frame.add(button2);

        
          
        button3 = new JButton("Search");
        button3.setBounds(470,20,80,30);
        button3.addActionListener(this);
        frame.add(button3);
        
        button4 = new JButton("Logout");
        button4.setBounds(1750,900,90,30);
        button4.addActionListener(this);
        frame.add(button4);
        
        
        searchField = new JTextField();
        searchField.setBounds(160, 20, 300, 30);
        frame.add(searchField);
        
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Name");
        tableModel.addColumn("Price");
        tableModel.addColumn("ID");
        tableModel.addColumn("Quantity");
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table); 
        scrollPane.setBounds(50, 50, 1800, 850);
        
        Complaint = new JButton(" Complaint");
        Complaint.setBounds(1550, 900, 130, 30);
        Complaint.addActionListener(this);
        frame.add(Complaint);
       
        
       
        frame.add(scrollPane); 
        frame.setSize(2000, 1000);
        frame.setLayout(null);  
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
 
        TableData();
     
        
        frame.setVisible(true);
        
        
    }
    
        
        
            
        
    
    
    
    
 
    
    
    
    
    
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==button2)
        {
          cFrame = new JFrame("Remove Product");
            
                 
            cLabel = new JLabel("Enter Product Id");
            cLabel.setBounds(50, 30, 180, 30);
            cFrame.add(cLabel);
            
            
            cTextField = new JTextField();
            cTextField.setBounds(180, 30, 200, 30);
           cFrame.add(cTextField);
        
           
            cButton = new JButton(" Add To Cart");
            cButton.setBounds(50, 150, 130, 30);
            cButton.addActionListener(this);
            cFrame.add(cButton);
           
            
            cButtonBuy = new JButton("Buy");
            cButtonBuy.setBounds(250, 150, 130, 30);
            cButtonBuy.addActionListener(this);
            cFrame.add(cButtonBuy);
           
            viewCart = new JButton("Remove from  Cart");
            viewCart.setBounds(170, 200, 130, 30);
            viewCart.addActionListener(this);
            cFrame.add(viewCart);
            
            
            cFrame.setSize(500, 300);
            cFrame.setLayout(null);
            cFrame.setLocationRelativeTo(frame); 
            cFrame.setVisible(true);
            
            
           
         
            
        }
        
        
        if(e.getSource()==cButtonBuy)
        {
            paymentFrame = new JFrame("Payment Method");
            
            online = new JButton("Online");
            online.setBounds(250, 50, 130, 30);
            online.addActionListener(this);
            paymentFrame.add(online);
            
            
            
             cash = new JButton("Cash");
            cash.setBounds(50, 50, 130, 30);
            cash.addActionListener(this);
            paymentFrame.add(cash);
            
            
            
            cFrame.dispose();
            paymentFrame.setSize(450, 180);
            paymentFrame.setLayout(null);
            paymentFrame.setLocationRelativeTo(frame); 
            paymentFrame.setVisible(true);
        }
      
        
        if(e.getSource()== online)
        {
            Payment payment = new Payment(ca);
            
            payment.onlinePayment();
            paymentFrame.dispose();
            
            
        }
        
        if(e.getSource()==cash)
        {
            Payment payment = new Payment(ca);
            
            payment.cashPayment();
            paymentFrame.dispose();
        }
        
        if(e.getSource()==viewCart)
        {
              int id = Integer.parseInt(cTextField.getText());
            
            ca.addToCart(id, g);
            ca.removeFromCart(id, g);
             TableData();
              JOptionPane.showMessageDialog(null, "Product Removed from Cart ");
             
        }
        
        if(e.getSource()==cButton)
        {
            int id = Integer.parseInt(cTextField.getText());
            
            ca.addToCart(id, g);
             TableData();
          
       
        }
        
        
        
        if(e.getSource()==button3)

        {
            int Id = Integer.parseInt(searchField.getText());
            User u = new User();
            u.search(Id, g);
            TableData();
        }
        
       
        
   
        if(e.getSource()==button4)
        {
            int response = JOptionPane.showConfirmDialog(null, "Do you want to logout?", "Logout Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (response == JOptionPane.YES_OPTION) {
              
                frame.dispose(); 
                
            
                FirstScreenGui f = new FirstScreenGui();
                f.adminGuiCall();
            }
        }
        
        if(e.getSource()==Complaint)
        {
            comFrame = new JFrame("Complaint");

            userIdLabel = new JLabel("Enter Your Id");
            userIdLabel.setBounds(50, 30, 180, 30);
            comFrame.add(userIdLabel);
            
            
            userIdTextField = new JTextField();
            userIdTextField.setBounds(180, 30, 200, 30);
           comFrame.add(userIdTextField);
           
           
           msgLabel = new JLabel("Enter Your Message");
            msgLabel.setBounds(50, 90, 180, 30);
            comFrame.add(msgLabel);
            
            msgTextField = new JTextField();
            msgTextField.setBounds(180,90 , 200, 90);
           comFrame.add(msgTextField);
        
           
            submit = new JButton("Submit");
            submit.setBounds(180, 210, 130, 30);
            submit.addActionListener(this);
            comFrame.add(submit);
            
            
            comFrame.setSize(450, 350);
            comFrame.setLayout(null);
            comFrame.setLocationRelativeTo(frame); 
            comFrame.setVisible(true);
            
            
           
        }
        
        if(e.getSource()==submit)
        {
            int userId = Integer.parseInt(userIdTextField.getText());
            String Msg =   msgTextField.getText();
          
            c.submitComplaint(Msg, userId);
            userIdTextField.setText("");
            msgTextField.setText("");
            comFrame.dispose();
            
        }
        
        
        
    }
    
       
   
        public static void main (String[] args)
        {
        UserViewScreen u = new UserViewScreen(FirstScreenGui.sProductGui); 
        u.userCall();
        }
}