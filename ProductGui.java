/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Project;

import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Shani
 */
public class ProductGui {
    
    private DefaultTableModel tableModel;
    private JTable table;
    private JScrollPane scrollPane;
    
 
  public  static  Product[] productList = new Product[1000];
  public static int productCount = 0;


    public ProductGui() {
        // Snacks & Confectionery (101 - 110)
        productList[0] = new Product(101, "Lays", 50.0, 10);
        productList[1] = new Product(102, "Juice", 30.0, 15);
        productList[2] = new Product(103, "Biscuit", 40.0, 20);
        productList[3] = new Product(104, "Chocolate", 10.0, 25); 
        productList[4] = new Product(105, "Kurkure", 40.0, 30);
        productList[5] = new Product(106, "Wavy Chips", 60.0, 15);
        productList[6] = new Product(107, "Cheetos", 50.0, 22);
        productList[7] = new Product(108, "Popcorn", 35.0, 40);
        productList[8] = new Product(109, "Candy Pack", 20.0, 50);
        productList[9] = new Product(110, "Bubble Gum", 5.0, 100);

        // Drinks & Beverages (111 - 120)
        productList[10] = new Product(111, "Pepsi 1.5L", 180.0, 12);
        productList[11] = new Product(112, "Coca Cola 500ml", 90.0, 24);
        productList[12] = new Product(113, "Sprite Zero", 90.0, 18);
        productList[13] = new Product(114, "Mineral Water", 60.0, 40);
        productList[14] = new Product(115, "Sting Energy", 120.0, 30);
        productList[15] = new Product(116, "Red Bull", 350.0, 15);
        productList[16] = new Product(117, "Apple Juice", 70.0, 20);
        productList[17] = new Product(118, "Mango Shake Box", 85.0, 15);
        productList[18] = new Product(119, "Green Tea Bag", 250.0, 8);
        productList[19] = new Product(120, "Coffee Jar", 850.0, 5);

        // Dairy & Bakery (121 - 130)
        productList[20] = new Product(121, "Milk Pack 1L", 290.0, 25);
        productList[21] = new Product(122, "Butter 200g", 450.0, 10);
        productList[22] = new Product(123, "Cheese Slices", 550.0, 12);
        productList[23] = new Product(124, "Yogurt Cup", 60.0, 30);
        productList[24] = new Product(125, "Bread Large", 160.0, 14);
        productList[25] = new Product(126, "Bun Maska", 50.0, 20);
        productList[26] = new Product(127, "Chocolate Cake", 450.0, 6);
        productList[27] = new Product(128, "Plain Cake", 220.0, 8);
        productList[28] = new Product(129, "Eggs Dozen", 280.0, 15);
        productList[29] = new Product(130, "Fresh Cream", 170.0, 18);

        // Grocery & Pantry (131 - 140)
        productList[30] = new Product(131, "Cooking Oil 1L", 520.0, 20);
        productList[31] = new Product(132, "Ghee 1kg", 500.0, 15);
        productList[32] = new Product(133, "Flour 10kg Bag", 1400.0, 10);
        productList[33] = new Product(134, "Sugar 1kg", 150.0, 50);
        productList[34] = new Product(135, "Rice 1kg Premium", 320.0, 30);
        productList[35] = new Product(136, "Salt Pack", 60.0, 40);
        productList[36] = new Product(137, "Red Chili Powder", 180.0, 25);
        productList[37] = new Product(138, "Ketchup Bottle", 340.0, 15);
        productList[38] = new Product(139, "Mayonnaise Jar", 420.0, 12);
        productList[39] = new Product(140, "Noodles Pack", 60.0, 60);

        // Household & Personal Care (141 - 150)
        productList[40] = new Product(141, "Hand Soap Bar", 110.0, 35);
        productList[41] = new Product(142, "Shampoo Bottle", 580.0, 12);
        productList[42] = new Product(143, "Toothpaste Tube", 260.0, 20);
        productList[43] = new Product(144, "Dishwash Liquid", 240.0, 15);
        productList[44] = new Product(145, "Washing Powder", 490.0, 10);
        productList[45] = new Product(146, "Tissue Box", 190.0, 25);
        productList[46] = new Product(147, "Hand Sanitizer", 150.0, 30);
        productList[47] = new Product(148, "Face Wash", 380.0, 15);
        productList[48] = new Product(149, "Glass Cleaner", 210.0, 8);
        productList[49] = new Product(150, "Floor Cleaner", 320.0, 10);

        productCount = 50; 
    }

   
    public void addNewProduct(Product p) {
        if (productCount < productList.length) {
            productList[productCount] = p;
            productCount++;
        } else {
            JOptionPane.showMessageDialog(null, "Inventory is full!");
        }
    }
}