import java.time.LocalDateTime;

public class ActiveRental {
private String bikeID;
private String userEmail;
private LocalDateTime tripStartTime;
 Stack<ERyderLogs> eryder = new Stack<>();
 
public ActiveRental(String bikeID, String userEmail, LocalDateTime tripStartTime) {
    this.bikeID = bikeID;
    this.userEmail = userEmail;
    this.tripStartTime = tripStartTime;
}
public String getBikeID() {
    return bikeID;
}
public String getUserEmail() {
    return userEmail;
}
public LocalDateTime getTripStartTime() {
    eryder.push(tripStartTime);
    return tripStartTime;
}
public String toString() {
    return "ActiveRental{" +
            "bikeID='" + bikeID + '\'' +
            ", userEmail='" + userEmail + '\'' +
            ", tripStartTime=" + tripStartTime +
            '}';
}

}
