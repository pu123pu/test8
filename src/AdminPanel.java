import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AdminPanel {
    UserService user = new UserService();
    Scanner scanner = new Scanner(System.in);
    ERyderLog eryder = new ERyderLog();
    public void userManagementOptions() {
       System.out.println("Welcome to E-Ryder Admininstrator Panel.\r\n" + //
                      "What doyouwant to do?\r\n" + //
                      "1.Add New Users\r\n"+
                      "2.View Registered Users\r\n" +
                      "3.Remove Registered Users\r\n" +
                      "4.Update Registered Users\r\n" +
                      "5.EXIT\r\n"+
                      "6. Demo the Bike Rental System.\r\n"+
                      "7.ViewSystem Logs\r\n"+
                      "8. ManagePending Bike Requests."

                    );
                      
        while (true) {
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 
            switch (choice) {
                case 1:
                    String id =user.addNewUsers();
                    break;
                case 2:
                    user.viewRegisteredUsers();
                    break;
                case 3:
                    user.removeRegisteredUsers();
                    break;
                case 4:
                    user.updateRegisteredUsers();
                    break;
                case 5:
                    System.out.println("Exiting");
                    return;
                case 6:
                    BikeRental bikeRental =new BikeRental();
                    bikeRental.simulateApplication();
                    break;
                    case 7:
                        for (ERyderLog element : eryder.stk) {
                            System.out.println(element);
                        }
                        break;
                    case 8:
                       
                        Queue<String> bikeRequest = user.getBikeRequestQueue(); 
                        while (true) {
                            System.out.println("1. View Queue");
                            System.out.println("2. Update Queue");
                            System.out.println("3. Exit");
                            System.out.print("Please enter your chpice: ");
                            int subChoice = scanner.nextInt();
                            scanner.nextLine();
                            if (subChoice == 1) {
                                for (String req : bikeRequest) {
                                    System.out.println(req);
                                }
                            } else if (subChoice == 2) {
                                if (!bikeRequest.isEmpty()) {
                                    String removed = bikeRequest.poll();
                                } else {
                                    System.out.println("队列为空，无法移除。");
                                }
                            } else if (subChoice == 3) {
                                break;
                            } else {
                                System.out.println("无效选择，请重试。");
                            }
                        }
                        break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    public void simulateRentalService() {
        RentalService rentalService = new RentalService();
        rentalService.simulateApplicationInput();
    }
}