public class eRyder {
private String bikeId;
private int batteryLevel;
private boolean isAvailable;
private double kmDriven;
public static final String COMPANY_NAME = "ERyder";
public static final double BASE_FARE = 1.0;
public static final double PER_MINUTE_FARE = 0.5;
public final String LINKED_ACCOUNT;
public final String LINKED_PHONE_NUMBER;
private double totalUsageInMinutes;
private double totalFare;


public eRyder(String bikeId, int batteryLevel,boolean isAvailable, double kmDriven){
    this.bikeId =bikeId;
    this.batteryLevel =batteryLevel;
    this.isAvailable = isAvailable;
    this.kmDriven =kmDriven;
    LINKED_ACCOUNT =null;
    LINKED_PHONE_NUMBER = null;


}
public eRyder(String bikeId, int batteryLevel,boolean isAvailable, double kmDriven,String account,String phoneNumber){
    this.bikeId = bikeId;
    this.batteryLevel = batteryLevel;
    this.isAvailable = isAvailable;
    this.kmDriven = kmDriven;
    LINKED_ACCOUNT = account;
    LINKED_PHONE_NUMBER = phoneNumber;
}

public String getBikeId(){
    return bikeId;
}
public void setBikeId(String bikeId){
    this.bikeId = bikeId;
}

public int getBatteryLevel(){
    return batteryLevel;
}

public void setBatteryLevel(int b){
if (b<100 && b>0) {
    this.batteryLevel =b;  
}else{
    System.out.println("Battery level is not valid");
}
}
public boolean getIsAvailable(){
    return isAvailable;
}
public void setIsAvailable(boolean isAvailable){
    this.isAvailable = isAvailable;
}
public double getKmDriven(){
    return kmDriven;
}
public void setKmDriven(double kmDriven){
    this.kmDriven = kmDriven;
}
public void printBikeDetails(){
    System.out.println("Bike ID:"+bikeId);
    System.out.println("Battery Lavel:"+batteryLevel);
    System.out.println("Is Available:"+isAvailable);
    System.out.println("Kilometers Driven:"+kmDriven);
}
public void ride(int batteryLevel,boolean isAvailable){

    if (batteryLevel >0 && isAvailable ==true) {
        System.out.println("You can ride the bike");

        
    }else{
        System.out.println("You cannot ride the bike");
    }

}
public void printRideDetails(int usageInMinutes){
     totalFare =  BASE_FARE + (usageInMinutes * PER_MINUTE_FARE);
     totalUsageInMinutes = usageInMinutes;
System.out.println("LINKED_ACCOUNT:"+LINKED_ACCOUNT+", LINKED_PHONE_NUMBER:"+LINKED_PHONE_NUMBER+", bikeId:"+bikeId+", totalFare:"+totalFare+",usageInMinutes:"+usageInMinutes);
}
private  double calculateFare(int usageInMinutes){
      double totalFare =  BASE_FARE + (usageInMinutes * PER_MINUTE_FARE);
    return totalFare;
}
public double totalFare(int usageInMinutes){
    return calculateFare(usageInMinutes);
}


}
