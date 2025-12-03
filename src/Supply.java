/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Supply {
    private final String title;
    private final String author;
    private final String price;
    private final String quantity;
    private final String category;
    

    public Supply(String title, String author, String category, String price, String quantity) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
             
    }

    public String getId() {
        return title;
    }

    public String getName() {
        return author;
    }
    
    public String getPrice() {
        return price;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getCategory() {
        return category;
    }

    

    public String toCSV() {
        return title + "," + author + "," + price + "," + quantity + "," + category;
    }

    public String[] toArray() {
        return new String[]{title, author, price, quantity, category};
    }
}
