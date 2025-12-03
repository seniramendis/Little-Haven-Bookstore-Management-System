/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author User
 */
public abstract class UserRole {
    private User user;

    public UserRole(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public abstract void loginAction();
}
