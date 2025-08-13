package com.sgtesting.program.encapsulation;

class Product {
    String name;
}
class Customer {
    String name;
}
class Purchase {
    String name;
}
class Sales {
    int saleno;
}
public class Shopping {
    public static void main(String[] args) {
        Product prodname=new Product();
        prodname.name = "Shirt";

        Customer cust1=new Customer();
        cust1.name = "Jhoncena";

        Purchase purchase1=new Purchase();
        purchase1.name="10 Shirts";

        Sales sale1=new Sales();
        sale1.saleno=1001;

        System.out.println("Product Name:"+prodname.name);
        System.out.println("Customer Name :"+cust1.name);
        System.out.println("Purchase :"+purchase1.name);
        System.out.println("sales:"+sale1.saleno);
    }
}

