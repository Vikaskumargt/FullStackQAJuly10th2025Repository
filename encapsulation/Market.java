package com.sgtesting.program.encapsulation;

class Flower {
    String name;
}
class Fruits {
    String name;
}
class Vegetable {
    String name;
}
public class Market {
    public static void main(String[] args) {
        Flower f1name=new Flower();
        f1name.name = "rose";

        Fruits fruit1=new Fruits();
        fruit1.name = "watermelon";

        Vegetable vegie1=new Vegetable();
        vegie1.name="brinjal";

        System.out.println("Flower name:"+f1name.name);
        System.out.println("Fruit Name :"+fruit1.name);
        System.out.println("Vegetable name:"+vegie1.name);
    }
}

