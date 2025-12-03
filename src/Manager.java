/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class Manager extends UserRole{
    public Manager(User user) {
        super(user);
    }

    @Override
    public void loginAction() {
        JOptionPane.showMessageDialog(null, "Login Successful as Manager");
        Managerframe M1 = new Managerframe();
        M1.setVisible(true);
    }
    
}
