package project;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Vehicle v=new Vehicle("Honda City", "DL-9S AE 3179");
        // User u=new User("Passenger Amrit","9859302043",v);
        // Ride r=new Ride("new delhi","greater Noida",u,250.00,3);
        // r.displayRideDetails();
        // User u2=new User("amam","1234567890");
        // u.getVehicle();
        // r.bookSeat(u2);
        Scanner sc=new Scanner(System.in);
        ArrayList<Ride> allRides = new ArrayList<>();
        while(true){
            System.out.println("Welcome to Bla-Bla Concern");
            System.out.println("Choose Options\n");
            System.out.println("1. Enter for creating a ride");
            System.out.println("2. Enter for booking a ride");
            System.out.println("3. Enter for exit");
            int choice=sc.nextInt();
            sc.nextInt();
            if(choice==1){
                System.out.println("Enter name :");
                String name=sc.nextLine();
                System.out.println("Enter phone number :");
                String phone_no=sc.nextLine();
                System.out.println("Enter vehicle model :");
                String model=sc.nextLine();
                System.out.println("Enter plate No.:");
                String plate=sc.nextLine();
                System.out.println("Enter source: ");
                String source=sc.nextLine();
                System.out.println("Enter destination:");
                String destination=sc.nextLine();
                System.out.println("Enter fare :");
                Double fare=sc.nextDouble();
                System.out.println("Enter available seats :");
                Integer availableSeats=sc.nextInt();
                Vehicle v=new Vehicle(model,plate);
                User c=new User(name, phone_no, v);
                Ride r=new Ride(source, destination, c, fare, availableSeats);
                allRides.add(r);

            }
            if(choice==2){
                System.out.println("Enter source location: ");
                String s1=sc.nextLine();
                System.out.println("Enter destination location: ");
                String s2=sc.nextLine();
                          
            }
            else{
                break;
            }
        }
        sc.close();
    }
}
