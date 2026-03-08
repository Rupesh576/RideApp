package project;

public class Vehicle {
    private String model;
    private String Plate_no;
    public Vehicle(String model, String Plate_no){
        this.model=model;
        this.Plate_no=Plate_no;
    }
    public String getModel(){
        return this.model;
    }
    public String Plate_no(){
        return Plate_no;
    }
}
