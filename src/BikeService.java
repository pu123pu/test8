import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
public class BikeService {
private boolean isRegisteredUser;
private String emailAddress;
private String location;
private String bikeID;
private LocalDateTime tripStartTime;
private boolean locationValid;
Scanner scanner = new Scanner(System.in);
 UserRegistration userRegistration = new UserRegistration();
 Stack<ERyderLogs> eryder = new Stack<>();
 Queue<BikeRequest> bikeRequest = new ArrayDeque<>();
BikeRental(){
    UserRegistration userRegistration = new UserRegistration();
}
private ActiveRental activeRental;
public void simulateApplicationInput(){
    System.out.println(" This is the simulation of the e-bike rental process.");
    isRegisteredUser = scanner.nextBoolean();
    emailAddress = scanner.nextLine();
    location = scanner.nextLine();
    eryder.push(location);
    System.out.println(" Simulating the analysis of the rental request.");
    bikeID=analyseRequest(isRegisteredUser, emailAddress, location);
    eryder.push(bikeID);
    if(locationValid !=true){
        return;
    }
    System.out.println(" Displaying the active rentals");
    viewActiveRentals();
    System.out.println(" Simulating the end of the trip…");
    removeTrip(bikeID);
    System.out.println("Displaying the active rentals after trip end…");
    viewActiveRentals();
}
private void validateLocation(String location){
   
    for(Bike bike: BikeDatabase.bikes){
        if(bike.getLocation().equals(location)){
            System.out.println("a bike is available at this location.");
            locationValid = true;
            return bike.getBikeId();
        }

    }
            System.out.println(" Sorry, no bikes are available at the location you requested. Please try again later.");
     
        
    }
private void reserveBike(String bikeID){
    if(bikeID != null){
    for(Bike bike: BikeDatabase.bikes){
        if(bike.getBikeId().equals(bikeID)){
        tripStartTime = LocalDateTime.now();
        setIsAvailable(false);
        setLastUsedTime(tripStartTime);
        System.out.println(" Reserving the bike with the (bikeID). Please following the on-screen instructions to locate the bike and start your pleasant journey.");
        ActiveRental activeRental = new ActiveRental(bikeID, emsiAddress,tripStartTime);
        activeRentalsList.add(activeRental);
        return;

    }
    }
}else{
    System.out.println("Sorry, we’re unable to reserve a bike at this time. Please try again later");
BikeRequest bikeRequest = new BikeRequest(emailAddress, location, LocalDateTime.now());

bikeRequest.add(bikeRequest);
System.out.println("您的请求已排队。我们将在有可用自行车时通知您。");
}
}
private void removeTrip(String bikeID){
   Iterator<ActiveRental> it = activeRentalsList.iterator;
   while (it.hasNext()) {
       ActiveRental activeRental = it.next();
       if (activeRental.getBikeID().equals(bikeID)) {
           it.remove();
       }
   }
  for(Bike bike: BikeDatabase.bikes){
        if(bike.getBikeId().equals(bikeID)){
            setIsAvailability(true);
            setLastUseredTime(LocalDateTime.now());
            System.out.println(" Your trip has ended. Thank you for riding with us");
            break;

}

   }
if (!bikeRequest.isEmpty()) {
    BikeRequest nextRequest = bikeRequest.poll();
    System.out.println("有新的排队请求，正在为下一个用户分配自行车: " + nextRequest.getEmailAddress());
    String nextBikeID = bikeID; // 这里假设同一辆车分配给下一个用户
    reserveBike(nextBikeID);
}

}
}
