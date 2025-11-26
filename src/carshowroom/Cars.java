package carshowroom;
import java.util.Scanner;

public class Cars extends Showroom{
    String car_name;
    String car_color;
    String car_fuel_type;
    int car_price;
    String car_type;
    String car_transmission;

    @Override
    public void getDetails(){
        System.out.println("NAME: "+car_name);
        System.out.println("COLOR: "+car_color);
        System.out.println("FUEL TYPE: "+car_fuel_type);
        System.out.println("PRICE: "+car_price);
        System.out.println("CAR TYPE: "+car_type);
        System.out.println("TRANSMISSION: "+car_transmission);
    }

    @Override
    public void setDetails(Scanner sc){

        System.out.println("~~~~~~~~~Enter Car Details~~~~~~~~~");
        System.out.println();
        sc.nextLine();
        System.out.print("Car Name: ");
        car_name = sc.nextLine();
        System.out.print(("Car Colour: "));
        car_color = sc.nextLine();
        System.out.print("Car Fuel Type (PETROL/DIESEL): ");
        car_fuel_type = sc.nextLine();
        System.out.print("Car Price: ");
        car_price = sc.nextInt();
        sc.nextLine();
        System.out.print("Car Type(SEDAN/SUV/HATCHBACK): ");
        car_type = sc.nextLine();
        System.out.print("Transmission Type(AUTOMATIC/MANUAL): ");
        car_transmission = sc.nextLine();
        totalCars++;
            
    }
}