/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Project;

import javax.swing.JOptionPane;


public class Complaint {
private static int userId;
private static String Msg;
    
    public Complaint()
    {
        
    }
    


    public Complaint(int Id, int userId, String Msg) {
     
        this.userId = userId;
        this.Msg = Msg;
    }

    
    //settre

  

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setMsg(String Msg) {
        this.Msg = Msg;
    }

    
    // getter

    

    public int getUserId() {
        return userId;
    }

    public String getMsg() {
        return Msg;
    }
    
    
    public void submitComplaint( String Msg, int userId)
 
    {
     this.userId = userId;
     this.Msg = Msg;
     JOptionPane.showMessageDialog(null, "Complint Sucsesfully Submitted");
     
     
     
       
    }
   
  
    
    
}
