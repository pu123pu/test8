import java.time.LocalDateTime;
import java.util.List;

public class Bike {
    private String bikeID;
    private boolean isAvailable;
    private int batteryLevel;
    private LocalDateTime lastUsedTime;
    private String location;

    public Bike(String bikeId,boolean isAvailable, int batteryLevel, LocalDateTime lastUsedTime, String location) {
        this.bikeID = bikeId;
        this.isAvailable = isAvailable;
        this.batteryLevel = batteryLevel;
        this.lastUsedTime = lastUsedTime;
        this.location = location;
      
    }

    public String getBikeId() {
        return bikeID;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

     public String getLocation() {
        return location;
    }


    public LocalDateTime getLastUsedTime() {
        return lastUsedTime;
    }

    public void setBikeId(String bikeID) {
        this.bikeID = bikeID;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public void setLastUsedTime(LocalDateTime lastUsedTime) {
        this.lastUsedTime = lastUsedTime;
    }

    public void setLocation(String location) {
        this.location = location;
    }

   public String toString() {
        return "Bike ID: " + bikeID + ", Available: " + isAvailable + ", Battery Level: " + batteryLevel + "%, Last Used Time: " + lastUsedTime + ", Location: " + location;
    }

}
