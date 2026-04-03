import java.util.Stack;

public class RentalService {
   List<ActiveRental> activeRentalsList = new LinkedList<>();
   private ActiveRental activeRental;
  Stack<ERyderLogs> eryder = new Stack<>();
  private static final double BASE_FARE = 3.0;
  private boolean isRegisteredUser;
private String emailAddress;
private String location;
private String bikeID;
private void viewActiveRentals(){
    if (activeRentalsList==null) {
        System.out.println("No active rentals at the moment.");
    }else{
        for(ActiveRental activeRental: activeRentalsList){
            System.out.println(activeRental.toString());
        }
    }
}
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
            RegisteredUsers user = new RegisteredUsers();
            user.calculateFare();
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
