package Ecommerproject;

import Ecommerproject.interfaces.Product;

public class Book implements Product {
    private String title;
    private String Author;
    private int price;
    private int pages;

    public Book(String title,int price,String Author,int pages)
    {
        this.title=title;
        this.Author=Author;
        this.price=price;
        this.pages=pages;
    }
    @Override
    public String getName()
    {
        return this.title;
    }
    @Override
    public int getPrice()
    {
        return this.price;
    }
    @Override
    public String getDisplay()
    {
        return "the name of the book is "+this.title+" and the price is "+this.price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String author) {
        Author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
