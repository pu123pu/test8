import java.time.LocalDateTime;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Stack;

public class ERyderLog {
    BikeService bike = new BikeService();
    ActiveRental active = new ActiveRentai();
    Stack<ERyderLog> stk = new Stack<>();
    Deque<ERyderLog> deque =new ArrayDeque<>();
private String log;
private String event;
private LocalDateTime timeStamp;
public String getLog(){
    return log;
}
public String getEvent(){
    return event;
}
public LocalDateTime getTimeStamp(){
    return timeStamp;
}

public void viewSystemLogs(){
    Iterator it = stk.iterator();
    while (it.hasNext()) {
        System.out.println(it.next());
        
    } 
}

public String toString(){
    return "BR156 – Bike with"+ bike.bikeID +"was rented by from "+active.location+" at"+ timeStamp;
    return stk;
}




}