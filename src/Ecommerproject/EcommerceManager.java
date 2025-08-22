package Ecommerproject;

import Ecommerproject.interfaces.Product;

import java.util.*;

public class EcommerceManager {
    Map<String,Product> ecommerceManager=new HashMap<>();
    public EcommerceManager(){}

    public void addProduct(String type,String name,int price,List<Object> args)
    {
        Product product=new ecommerfactory().createEcommerfactory(type, name, price, args);
        ecommerceManager.put(type,product);
    }
    public boolean removeProduct(String name)
    {
        Product removeProduct =ecommerceManager.remove(name);
        if(removeProduct!=null)

        {
            System.out.println(name + "Product was removed");
            return true;
        }
        else{
            System.out.println("the given product name was not found");
            return false;

        }
    }
    public void showallProduct()
    {
        if(ecommerceManager.isEmpty())
        {
            System.out.println("there is no produt was found ");
        }
        System.out.println("all product ");

        for(Product product:ecommerceManager.values())
        {
            System.out.println(product.getDisplay());
        }
        System.out.println();

    }


    public void searchTheProducct(String name)
    {
        Product getProduct =ecommerceManager.get(name);
        if(getProduct!=null)
        {
            getProduct.getDisplay();
        }
        else{
            System.out.println("please the name of the product ");
        }
    }
}
