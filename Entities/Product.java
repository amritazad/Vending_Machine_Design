package Entities;

import java.util.Date;

public class Product {
    private String id;
    private String name; 
    private int price;
    private Date expiry;

    public Product(String id, String name, int price, Date expiry) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.expiry = expiry;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public Date getExpiry() {
        return expiry;
    }
}
