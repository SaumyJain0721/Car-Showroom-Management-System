package carshowroom;
import java.util.Scanner;
import java.util.UUID;

public class Employees extends Showroom {
   String empID;
   String empName;
   int empAge;
   String empDepartment;

   public Employees() {
   }

   @Override
   public void getDetails() {
      System.out.println("ID: " + this.empID);
      System.out.println("Name: " + this.empName);
      System.out.println("Age: " + this.empAge);
      System.out.println("Department: " + this.empDepartment);
      System.out.println("Showroom Name: " + this.ShowroomName);
   }

   @Override
   public void setDetails(Scanner sc) {
      
      UUID id = UUID.randomUUID();
      empID = String.valueOf(id);
      System.out.print("~~~~~~~~~Enter Employee Details~~~~~~~~~");
      System.out.println();
      sc.nextLine();
      System.out.print("Employee Name: ");
      empName = sc.nextLine();
      System.out.print("Employee Age: ");
      empAge = sc.nextInt();
      sc.nextLine();
      System.out.print("Department: ");
      empDepartment = sc.nextLine();
      System.out.print("Showroom Name: ");
      ShowroomName = sc.nextLine();
   
   }
}

