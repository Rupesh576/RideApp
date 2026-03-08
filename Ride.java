package project;

public class Ride {
    private String source;
    private String destination;
    private User driver;
    private double fare;
    private int availableSeats;
    public Ride(String source,String destination,User driver,double fare,int availableSeats){
        if (driver.getVehicle() == null) {
            throw new IllegalArgumentException("Error: A driver must have a vehicle to offer a ride!");
        }
        this.source=source;
        this.destination=destination;
        this.driver=driver;
        this.fare=fare;
        this.availableSeats=availableSeats;
    }
    public void displayRideDetails(){
        System.out.println("Source: "+this.source);
        System.out.println("Destination: "+this.destination);
        System.out.println("Driver Name: "+this.driver.getName());
        System.out.println("Driver Vehicle: "+this.driver.getVehicle());
        System.out.println("Fare: "+this.fare);
        System.out.println("Available Seats: "+this.availableSeats);
    }
    public void bookSeat(User passenger){ 
        if (this.availableSeats > 0) {
            this.availableSeats--;
            System.out.println("Booking successful for "+passenger.getName()+" with Driver "+this.driver.getName());
        } else {
            System.out.println("Sorry, this ride is full!");
        }
    }
}
