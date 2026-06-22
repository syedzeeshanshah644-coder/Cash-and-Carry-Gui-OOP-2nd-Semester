package Project;

import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class AdminViewScreen implements ActionListener {
    Complaint c =new Complaint();
    
    JFrame frame1;
    JButton button1, button2, button3, button4, button5, button6;
    DefaultTableModel tableModel;
    JTextField searchField;
    JTable table;
    JScrollPane scrollPane;
    
    JFrame frame2;
    JLabel label1, label2, label3;
    JTextField textField1, textField2, textField3;
    JButton saveButton ,viewRemovedItem;
    
    // update product 
     JFrame frame3; //  updatte product
    JLabel  labelSearch,labelName, labelPrice, labelQuantity;
    JTextField textFieldName, textFieldPrice, textFieldQuantity,textFieldSearchId;
    JButton updateButton;
    
    // remove product 
    JLabel rLabel;
    JTextField rTextField;
    JFrame rFrame;
    JButton rButton;
    
    JButton viewComplain;
    
    
    Admin a = new Admin();
    

    ProductGui g;

    public AdminViewScreen(ProductGui gui) {
        this.g = gui;
    }

    public AdminViewScreen() {
        this.g = new ProductGui(); 
    }

    public void adminCall() {
        frame1 = new JFrame("DashBoard");
        
        
        JLabel searchLabel = new JLabel("Search Product:");
        searchLabel.setBounds(50, 20, 120, 30);
        frame1.add(searchLabel);
        
        button2 = new JButton("Remove Product");
        button2.setBounds(1750, 20, 150, 30);
        button2.addActionListener(this);
        frame1.add(button2);

        button4 = new JButton("Update Product");
        button4.setBounds(1550, 20, 150, 30);
        button4.addActionListener(this);
        frame1.add(button4);
         
        button5 = new JButton("Add Product");
        button5.setBounds(1350, 20, 150, 30);
        button5.addActionListener(this);
        frame1.add(button5);
        
        button6 = new JButton("Logout");
        button6.setBounds(1750, 900, 90, 30);
        button6.addActionListener(this);
        frame1.add(button6);
        
        viewComplain = new JButton("View Complain");
        viewComplain.setBounds(1550, 900, 130, 30);
        viewComplain.addActionListener(this);
        frame1.add(viewComplain);
        
        
        viewRemovedItem = new JButton("View Removed Item");
        viewRemovedItem.setBounds(1350, 900, 170, 30);
        viewRemovedItem.addActionListener(this);
        frame1.add(viewRemovedItem);
        
        
        
        button3 = new JButton("Search");
        button3.setBounds(470, 20, 80, 30);
        button3.addActionListener(this);
        frame1.add(button3);
        
        searchField = new JTextField();
        searchField.setBounds(160, 20, 300, 30);
        frame1.add(searchField);
        
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Name");
        tableModel.addColumn("Price");
        tableModel.addColumn("ID");
        tableModel.addColumn("Quantity");
        
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table); 
        scrollPane.setBounds(50, 50, 1800, 850);

        loadTableData();
        
        frame1.add(scrollPane); 
        frame1.setSize(2000, 1000); 
        frame1.setLayout(null);  
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setVisible(true);
    }
    
  
    public void loadTableData() {
        tableModel.setRowCount(0);  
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
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == button5) {
            frame2 = new JFrame("Add New Product");
            
            label1 = new JLabel("Enter Product Name");
            label1.setBounds(50, 50, 150, 30);
            frame2.add(label1);
            
            textField1 = new JTextField();
            textField1.setBounds(220, 50, 200, 30);
            frame2.add(textField1);
            
            label2 = new JLabel("Enter Product Quantity ");
            label2.setBounds(50, 100, 150, 30);
            frame2.add(label2);
            
            textField2 = new JTextField();
            textField2.setBounds(220, 100, 200, 30);
            frame2.add(textField2);
            
            label3 = new JLabel("Enter Product Price");
            label3.setBounds(50, 150, 150, 30);
            frame2.add(label3);
            
            textField3 = new JTextField();
            textField3.setBounds(220, 150, 200, 30);
            frame2.add(textField3);
            
            saveButton = new JButton("Save Product");
            saveButton.setBounds(180, 230, 130, 30);
            saveButton.addActionListener(this);
            frame2.add(saveButton);
            
            frame2.setSize(500, 380);
            frame2.setLayout(null);
            frame2.setLocationRelativeTo(frame1); 
            frame2.setVisible(true);
        }
        
       if (e.getSource() == saveButton) {
    
        String name = textField1.getText();
        int quantity = Integer.parseInt(textField2.getText());
        double price = Double.parseDouble(textField3.getText());
        
       
        a.AddProduct(name, price, quantity, g);
        

        loadTableData();
        
      
        frame2.dispose();
        
       }
        if (e.getSource() == button4) {
frame3 = new JFrame("Update  Product");
            
           
            labelSearch = new JLabel("Enter Product Id");
            labelSearch.setBounds(50, 30, 180, 30);
            frame3.add(labelSearch);
            
            textFieldSearchId = new JTextField();
            textFieldSearchId.setBounds(240, 30, 200, 30);
            frame3.add(textFieldSearchId);
            
            labelName = new JLabel("Enter New Product Name");
            labelName.setBounds(50, 80, 180, 30);
            frame3.add(labelName);
            
            textFieldName = new JTextField();
            textFieldName.setBounds(240, 80, 200, 30);
            frame3.add(textFieldName);
            
            labelQuantity = new JLabel("Enter New Product Quantity ");
            labelQuantity.setBounds(50, 130, 180, 30);
            frame3.add(labelQuantity);
            
            textFieldQuantity = new JTextField();
            textFieldQuantity.setBounds(240, 130, 200, 30);
            frame3.add(textFieldQuantity);
            
            labelPrice = new JLabel("Enter New Product Price");
            labelPrice.setBounds(50, 180, 180, 30);
            frame3.add(labelPrice);
            
            textFieldPrice = new JTextField();
            textFieldPrice.setBounds(240, 180, 200, 30);
            frame3.add(textFieldPrice);
            
            updateButton = new JButton("Update Product");
            updateButton.setBounds(180, 250, 130, 30);
            updateButton.addActionListener(this);
            frame3.add(updateButton);
         
            
            
            frame3.setSize(520, 380);
            frame3.setLayout(null);
            frame3.setLocationRelativeTo(frame1); 
            frame3.setVisible(true);
            
        }
        
           if(e.getSource()==updateButton)
            {
        int quantity = Integer.parseInt(textFieldQuantity.getText());
        double price = Double.parseDouble(textFieldPrice.getText());
        int Id = Integer.parseInt(textFieldSearchId.getText());
       String Name = textFieldName.getText();
       
    
       Admin a = new Admin();
       
       a.updateProduct(Id, Name, price, quantity, g);
       loadTableData();
       frame3.dispose();
        
            }
        
        
    
        if (e.getSource() == button6)
        {
            int response = JOptionPane.showConfirmDialog(null, "Do you want to logout?", "Logout Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (response == JOptionPane.YES_OPTION) {
       
                frame1.dispose(); 
                
            
                FirstScreenGui f = new FirstScreenGui();
                f.adminGuiCall();
            }
        }
        
        if(e.getSource()==button2)
        {   rFrame = new JFrame("Remove Product");
            
                 
            rLabel = new JLabel("Enter Product Id");
            rLabel.setBounds(50, 30, 180, 30);
            rFrame.add(rLabel);
            
            
            rTextField = new JTextField();
            rTextField.setBounds(180, 30, 200, 30);
           rFrame.add(rTextField);
        
           
            rButton = new JButton("Remove Product");
            rButton.setBounds(180, 150, 130, 30);
            rButton.addActionListener(this);
            rFrame.add(rButton);
            
            
            rFrame.setSize(450, 300);
            rFrame.setLayout(null);
            rFrame.setLocationRelativeTo(frame1); 
            rFrame.setVisible(true);
            
            
            
            
        }
        if (e.getSource()==rButton)
        {
            int Id = Integer.parseInt(rTextField.getText());
            Admin a = new Admin();
            a.removeProduct(Id, g);
            loadTableData();
        }
        
        
        if(e.getSource()==button3)
        {
            int id = Integer.parseInt(searchField.getText());
            Admin a = new Admin();
            a.search(id, g);
            loadTableData();
                 
            
        }
        
        if(e.getSource()==viewComplain)
        {
         a.viewComplaint();
         
            
        }
        
        if(e.getSource()==viewRemovedItem)
        { int found= 0;
        
            for(int i=0;i<g.productCount;i++)
            {
               
                if(g.productList[i].getProductName().equals("Removed")|| g.productList[i].getProductPrice()==0 || g.productList[i].getProductQuantity()==0)
                {
                    JOptionPane.showMessageDialog(null, "removed Item are Below\n"+ g.productList[i].getProductId()     );
                
                    found++;
                }
             
            }
                    if(found==0)
                {
                    JOptionPane.showMessageDialog(null, "All Item Are Availible");
              
            }
        
        }
    }
    
    
 
    
    
    
    
   
    public static void main(String[] args) {
        ProductGui myGuiStorage = new ProductGui();
        AdminViewScreen p = new AdminViewScreen(myGuiStorage);
        p.adminCall();
    }
}