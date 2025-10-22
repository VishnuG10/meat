package com.example.meat;

/* loaded from: classes3.dex */
public class adminuser {
    String Address;
    String Category;
    String Email;
    String Name;
    String Number;
    Integer Price;
    Integer Quantity;

    public adminuser() {
    }

    public adminuser(String name, String number, String email, Integer price, String quantity, String category, String address) {
        this.Name = name;
        this.Number = number;
        this.Email = email;
        this.Price = price;
        this.Quantity = Integer.valueOf(Integer.parseInt(quantity));
        this.Category = category;
        this.Address = address;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public String getNumber() {
        return this.Number;
    }

    public void setNumber(String number) {
        this.Number = number;
    }

    public String getEmail() {
        return this.Email;
    }

    public void setEmail(String email) {
        this.Email = email;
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

    public String getAddress() {
        return this.Address;
    }

    public void setAddresss(String address) {
        this.Address = address;
    }
}
