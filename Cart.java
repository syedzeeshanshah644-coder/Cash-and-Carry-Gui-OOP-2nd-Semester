package Project;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Cart {
    
 
    private double totalPrice;
    Product cart[] = new Product[1000];
    int cartCount = 0;
    

    public Cart() {
        this.totalPrice = 0.0;
        this.cartCount = 0;
    }

    // Parametrized Constructor
    public Cart(double totalPrice) {
        this.totalPrice = totalPrice;
    }
    
    // Getters and Setters
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setCart(Product[] cart) {
        this.cart = cart;
    }

    public void setCartCount(int cartCount) {
        this.cartCount = cartCount;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public Product[] getCart() {
        return cart;
    }

    public int getCartCount() {
        return cartCount;
    }


    public void addToCart(int id, ProductGui p) {
        int found = 0;
        for (int i = 0; i < p.productList.length; i++) {
            if (p.productList[i] != null && p.productList[i].getProductId() == id) {
              
                if (p.productList[i].getProductQuantity() > 0) {
                    
                    cart[cartCount] = p.productList[i];
                    this.totalPrice += p.productList[i].getProductPrice();
                    
                 
                    p.productList[i].setProductQuantity(p.productList[i].getProductQuantity() - 1);
                    found++;
                    cartCount++;
                    JOptionPane.showMessageDialog(null, " Product Add to cart!");
                     break;
                } 
               
            }
        }
        if (found==0) {
                    JOptionPane.showMessageDialog(null, "Sorrry this item is not Availble.");
                }
    }
  

    public void removeFromCart(int id, ProductGui p) {
        for (int i = 0; i < cartCount; i++) {
            if (cart[i] != null && cart[i].getProductId() == id) {
                this.totalPrice -= cart[i].getProductPrice();
                
              
                for(int j = 0; j < p.productList.length; j++) {
                    if(p.productList[j] != null && p.productList[j].getProductId() == id) {
                        p.productList[j].setProductQuantity(p.productList[j].getProductQuantity() + 1);
                        break;
                    }
                }
                
          
                for (int k = i; k < cartCount - 1; k++) {
                    cart[k] = cart[k + 1];
                }
                cart[cartCount - 1] = null;
                cartCount--;
                break;
            }
        }
    }
}