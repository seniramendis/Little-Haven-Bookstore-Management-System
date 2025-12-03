/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public class Cashier extends UserRole{
    public Cashier(User user) {
        super(user);
    }

    @Override
    public void loginAction() {
        JOptionPane.showMessageDialog(null, "Login Successful as Cashier");
        Cashierframe c4 = new Cashierframe();
        c4.setVisible(true);
    }
}
