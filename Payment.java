package Project;

import javax.swing.*;

public class Payment {
    private double Bill;
    private double finalBill;
    private Cart ca = new Cart();
    

    public Payment() {
      
    }

    
    
    
    
 
    public Payment(Cart ca) {
        this.Bill = ca.getTotalPrice();
      
        this.ca = ca; 
    }

    public double getFinalBill() {
        return finalBill;
    }

    public Cart getCa() {
        return ca;
    }

    public void setFinalBill(double finalBill) {
        this.finalBill = finalBill;
    }

    public void setCa(Cart ca) {
        this.ca = ca;
    }
    
    
    

  
    public void cashPayment() {
      double tax = 0.16;
double taxAmount = this.Bill * tax; 

this.finalBill = this.Bill + taxAmount; 
     for (int i = 0; i < ca.cartCount; i++) {
         if (ca.cart[i] != null) {

             ca.cart[i].setProductQuantity(ca.cart[i].getProductQuantity() - 1);
         }
     }

     JOptionPane.showMessageDialog(null, "tax: Rs. " + taxAmount +"\nYour Total bill is:"+ Bill+ "\nYour Final Bill is" +finalBill );
    }


    public void onlinePayment() {
        double tax = 0.05;
double taxAmount = this.Bill * tax; 

this.finalBill = this.Bill + taxAmount; 


        for (int i = 0; i < ca.cartCount; i++) {
            if (ca.cart[i] != null) {
                ca.cart[i].setProductQuantity(ca.cart[i].getProductQuantity() - 1);
            }
        }

        JOptionPane.showMessageDialog(null, "tax: Rs. " + taxAmount +"\nYour Total bill is:"+ Bill+ "\nYour Final Bill is" +finalBill );
    }
}