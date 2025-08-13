package com.sgtesting.program.encapsulation;

class TwoWheeler {
    String name;
}
class FourWheeler {
    String name;
}
class HeavyVehicle {
    String name;
}
public class Vehicles {
    public static void main(String[] args) {
        TwoWheeler twowheelername=new TwoWheeler();
        twowheelername.name = "Hero";

        FourWheeler fourwheelername=new FourWheeler();
        fourwheelername.name = "Mercedes";

        HeavyVehicle heavywehiclename=new HeavyVehicle();
        heavywehiclename.name="Truck";

        System.out.println("twowheeler name:"+twowheelername.name);
        System.out.println("fourwheeler Name :"+fourwheelername.name);
        System.out.println("heavywehicle Name:"+heavywehiclename.name);
    }
}

