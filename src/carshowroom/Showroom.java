package carshowroom;

import java.util.Scanner;

public class Showroom implements Utility {
   String ShowroomName;
   String ShowroomAddress;
   int totatlEmp;
   int totalCars;
   String ManagerName;

   public Showroom() {
   }

   @Override
   public void getDetails() {
      System.out.println("ShowRoom name: " + this.ShowroomName);
      System.out.println("Showroom Address: " + this.ShowroomAddress);
      System.out.println("Total Employees: " + this.totatlEmp);
      System.out.println("Total cars: " + this.totalCars);
      System.out.println("Manager name: " + this.ManagerName);
   }

   @Override
   public void setDetails(Scanner sc) {
      
      System.out.println("~~~~~~~~~Enter Showroom Details~~~~~~~~~");
      System.out.println();
      sc.nextLine();
      System.out.print("Enter Showroom Name: ");
      ShowroomName = sc.nextLine();
      System.out.print("Enter Showroom Address: ");
      ShowroomAddress = sc.nextLine();
      System.out.print("Enter Total Employees: ");
      totatlEmp = sc.nextInt();
      System.out.print("Enter Total cars: ");
      totalCars = sc.nextInt();
      sc.nextLine();
      System.out.print("Enter Manager Name: ");
      ManagerName = sc.nextLine();
              
   }
}

