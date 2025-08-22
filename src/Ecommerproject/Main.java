package Ecommerproject;

import java.util.*;

public class Main {
    public static void main(String args[])
    {
        EcommerceManager ecommerceManager=new EcommerceManager();
        Scanner sc=new Scanner(System.in);


        while(true)
        {

            System.out.println("1 - for add the data ");
            System.out.println("2 - for remove the product ");
            System.out.println("3 - shoe all the product ");
            System.out.println("4 - search the product ");
            System.out.println("5 - exit ");
            System.out.println("please enter the number ");
            int n=sc.nextInt();

            switch (n)
            {
                case 1:
                    System.out.print("Enter the type: ");
                    String type = sc.next();

                    System.out.print("Enter the name: ");
                    String name = sc.next();

                    System.out.print("Enter the price: ");
                    int price = sc.nextInt();

                    List<Object> arguments = new ArrayList<>();

                    if (type.equalsIgnoreCase("book")) {
                        System.out.print("Enter the author name: ");
                        String author = sc.next();
                        System.out.print("Enter the pages count: ");
                        int pages = sc.nextInt();
                        arguments.add(author);
                        arguments.add(pages);

                    }
                    else if (type.equalsIgnoreCase("phone")){
                        System.out.println("Enter the brand Name ");
                        String brandName= sc.next();
                        System.out.println("Enter the storage ");
                        int storage= sc.nextInt();
                        arguments.add(brandName);
                        arguments.add(storage);

                    }
                    else{

                        System.out.println("Enter the model ");
                        String model=sc.next();
                        System.out.println("Enter the ram ");
                        int ram= sc.nextInt();
                        System.out.println("Enter the ssd  ");
                        int ssd= sc.nextInt();

                        arguments.add(model);
                        arguments.add(ram);
                        arguments.add(ssd);
                    }
                    ecommerceManager.addProduct(type,name,price, arguments);
                    break;


                case 2:
                    ecommerceManager.showallProduct();
                    System.out.println("Enter the name of the product you like to remove ");
                    String removwProduct = sc.next();
                    ecommerceManager.removeProduct(removwProduct);
                    break;

                case 3:
                    ecommerceManager.showallProduct();
                    break;

                case 4:
                    ecommerceManager.showallProduct();
                    System.out.println("Enter the name of the product you want to search ");
                    String seachProduct= sc.next();
                    ecommerceManager.removeProduct(seachProduct);
                    break;

                case 5:
                    System.out.println("good bye");
                    sc.close();
                    return;
            }

        }
    }
}
