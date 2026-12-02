package p1;

import java.util.Scanner;

interface Rentable{
    void rentVehicle(int days);
}

abstract class Vehicle implements Rentable{
    String name;
    double pricePerDay;

    Vehicle(String name,double pricePerDay){
        this.name=name;
        this.pricePerDay=pricePerDay;
    }
    public double getPricePerDay(){
        return pricePerDay;
    }
    abstract void displayDetails();
    void showName(){
        System.out.print("Vehicle -> "+name);
    }
}

class Car extends Vehicle{
    Car(String name,double price){
        super(name,price);
    }

    @Override
    void displayDetails() {
        System.out.println("Car: "+name);
        System.out.println("Price: "+pricePerDay);
    }

    @Override
    public void rentVehicle(int days) {
        System.out.println("Car Rent: "+pricePerDay*days);
    }
}
class Bike extends Vehicle{
    Bike(String name,double price){
        super(name,price);
    }

    @Override
    void displayDetails() {
        System.out.println("Bike: "+name);
        System.out.println("Price: "+pricePerDay);
    }

    @Override
    public void rentVehicle(int days) {
        System.out.println("Bike Rent: "+pricePerDay*days);
    }
}
class Scooter extends Vehicle{
    Scooter(String name,double price){
        super(name,price);
    }

    @Override
    void displayDetails() {
        System.out.println("Scooter: "+name);
        System.out.println("Price: "+pricePerDay);
    }

    @Override
    public void rentVehicle(int days) {
        System.out.println("Scooter Rent: "+pricePerDay*days);
    }
}

class Main  {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Vehicle[] vehicles={new Car("Swift",2000),new Bike("Royal Enfield",800),new Scooter("Ola Electric",500)};
        System.out.println("==== VEHICLE RENTAL SYSTEM  ====");
        System.out.println("\nAvailable Vehicles: ");

        for(int i=0;i<vehicles.length;i++){
            System.out.println("\noption "+(i+1));
            vehicles[i].displayDetails();
        }
        System.out.println("\nEnter your choice(1-3): ");
        int choice=sc.nextInt();
        if(choice<1 || choice>=3){
            System.out.println("Invalid choice");
            return;
        }
        System.out.println("Enter number of rental days: ");
        int days=sc.nextInt();
        if(days<=0){
            System.out.println("Invalid number of days! ");
            return;
        }
        //selected vehicle
        Vehicle selectedVehicle=vehicles[choice-1];
        System.out.println("\n========= Rental Bill");
        selectedVehicle.displayDetails();
        double total=selectedVehicle.getPricePerDay()*days;
        //discount
        if(days>5){
            double discount=total*0.10;
            total=total-discount;
            System.out.println("Discount: Rs. "+discount);
        }
        System.out.println("Rental Days "+days);
        System.out.println("Final Amount: Rs. "+total);
        System.out.println("\nThank you for using our services! ");

    }
}
