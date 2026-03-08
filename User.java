package project;
public class User {
    private String name;
    private String phone_no;
    private Vehicle vehicle;
    public User(String name,String phone_no, Vehicle vehicle){
        this.name=name;
        this.phone_no=phone_no;
        this.vehicle=vehicle;
    }
    public User(String name,String phone_no){
        this.name=name;
        this.phone_no=phone_no;
    }
    public String getName(){
        return this.name;
    }
    public String getVehicle(){
        return this.vehicle.getModel();
    }
    public String getPhone_no(){
        return this.phone_no;
    }

}
