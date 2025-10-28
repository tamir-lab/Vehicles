package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("","",0,0,0,0,0);
        car.setColor("Blue");
        car.setFuelCapacity(60);
        car.openTrunk();
        System.out.println(car.getColor());


        Moped moped = new Moped("","",0,0,0,0,0);
        moped.setMaxWeight(1000);
        moped.ride();
        System.out.printf("with capacity of %s lbs", moped.getMaxWeight());


        SemiTruck semiTruck = new SemiTruck("","",0,0,0,0,0);
        semiTruck.setCargoCapacity(30000);
        System.out.println("Your truck is able to pull" + semiTruck.getCargoCapacity()+"lbs");
        semiTruck.setNumberOfTrailers(1);

        HoverCraft hoverCraft = new HoverCraft("","",0,0,0,0,0);
        hoverCraft.setAirCushionPressure(14561864);
        hoverCraft.setModel("Tesla");
        System.out.println(hoverCraft.getModel());
    }
}
