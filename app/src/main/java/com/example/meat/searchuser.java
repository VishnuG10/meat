package com.example.meat;

/* loaded from: classes3.dex */
public class searchuser {
    String Category;
    String Image;

    public searchuser() {
    }

    public searchuser(String category, String image) {
        this.Category = category;
        this.Image = image;
    }

    public String getCategory() {
        return this.Category;
    }

    public void setCategory(String category) {
        this.Category = category;
    }

    public String getImage() {
        return this.Image;
    }

    public String setImage(String image) {
        this.Image = image;
        return this.Image;
    }
}
