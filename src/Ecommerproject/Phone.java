package Ecommerproject;

import Ecommerproject.interfaces.Product;

public class Phone implements Product {
    private String name;
    private String brand;
    private int price;
    private int storageGb;

    public Phone(String name,String brand,int price,int storageGb)
    {
        this.name=name;
        this.brand=brand;
        this.price=price;
        this.storageGb=storageGb;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getStorageGb() {
        return storageGb;
    }

    public void setStorageGb(int storageGb) {
        this.storageGb = storageGb;
    }

    @Override
    public String getName()
    {
        return this.name;
    }
    @Override
    public int getPrice()
    {
        return this.price;
    }
    @Override
    public String getDisplay()
    {
        return "the name of the book is "+this.name+"and the price is "+this.price;
    }
}
