package Ecommerproject;

import Ecommerproject.interfaces.Product;

import java.util.List;


public class
ecommerfactory {

    public Product createEcommerfactory(String type, String name, int price, List<Object> args) {
        if(type.equalsIgnoreCase("book"))
        {
            return new Book(name,price,(String) args.get(0),(int) args.get(1));
        }
        else if(type.equalsIgnoreCase("phone"))
        {
            return new Phone(name,(String) args.get(0),price,(int) args.get(1));
        }
        else{
            return new Laptop(name,(String ) args.get(0),price,(int) args.get(1),(int) args.get(2));
        }

    }

}


