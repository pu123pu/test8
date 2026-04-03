import java.lang.invoke.StringConcatFactory;
import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.Queue;

public class BikeRequest {
private String userEmail;
private String location;
private LocalDateTime requestTime;
public String getUserEmail(){
    return userEmail;
}
public String getLoaction(){
    return location;
}
public LocalDateTime getRequestTime(){
    return requestTimel;
}
public String toString(){
    return userEmail+location+requestTime;
}
Queue<BikeRequest> bikeRequest = new ArrayDeque<>();

}
