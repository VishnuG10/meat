package com.example.meat;

/* loaded from: classes3.dex */
public class User {
    String Category;
    Integer Price;
    Integer Quantity;

    public User() {
    }

    public User(Integer price, String quantity, String category) {
        this.Price = price;
        this.Quantity = Integer.valueOf(Integer.parseInt(quantity));
        this.Category = category;
    }

    public String getQuantity() {
        return String.valueOf(this.Quantity);
    }

    public void setQuantity(String quantity) {
        this.Quantity = Integer.valueOf(Integer.parseInt(quantity));
    }

    public String getPrice() {
        return String.valueOf(this.Price);
    }

    public void setPrice(Integer price) {
        this.Price = price;
    }

    public String getCategory() {
        return this.Category;
    }

    public void setCategory(String category) {
        this.Category = category;
    }
}
