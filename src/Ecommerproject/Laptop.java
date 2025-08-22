package Ecommerproject;

import Ecommerproject.interfaces.Product;

public class Laptop implements Product {
    private String name;
    private String model;
    private int price;
    private int ramgb;
    private int ssdgb;

    public Laptop(String name,String model,int price,int ramgb,int ssdgb)
    {
        this.name=name;
        this.model=model;
        this.price=price;
        this.ramgb=ramgb;
        this.ssdgb=ssdgb;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getRamgb() {
        return ramgb;
    }

    public void setRamgb(int ramgb) {
        this.ramgb = ramgb;
    }

    public int getSsdgb() {
        return ssdgb;
    }

    public void setSsdgb(int ssdgb) {
        this.ssdgb = ssdgb;
    }
}
