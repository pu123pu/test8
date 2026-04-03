import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class UserRegistration {
    public static final double VIP_DISCOUNT_UNDER_18_BIRTHDAY = 25.0;
    public static final double VIP_DISCOUNT_UNDER_18 = 20.0;
    public static final double  VIP_BASE_FEE = 100.0;
    private String fullName;
    private String emailAddress;
    private String dateOfBirth;
    private long cardNumber;
    private String cardExpiryDate;
    private double feeToCharge;
    private int cvv;
    private String userType;
    private boolean emailValid;
    private boolean minorAndBirthday;
    private boolean minor;
    private boolean ageValid;
    private boolean cardNumberValid;
    private boolean cardStillValid;
    private boolean validCVV;
    private String choice;
    private String cardProvider;
    private final Scanner scanner = new Scanner(System.in) ;  
    public void registration(){
    System.out.println("Welcome to the ERyder Registration.\r\n" + //
                "Here are your two options:\r\n" + //
                "1. Register as a Regular User\r\n" + //
                "2. Register as a VIP User\r\n" +  "Please enter your choice (1 or 2):");
                                                                                                          
     choice =  scanner.nextLine();    
       if ( choice.equals("1")) {
        userType ="Regular User";
       } else{
        userType ="VIP User";
       }
    System.out.println("Please enter your fullName:");
    this.fullName  = scanner .nextLine();
    System.out.println("Please enter your emailAddress:");
    this.emailAddress =scanner.nextLine();
    emailValid = analyseEmail(emailAddress); 
    if(!emailValid){
        System.out.println("Your emailAddress is not true");
    }
    System.out.println("Pleare input your date of birth in the format YYYY-MM-DD");
    this.dateOfBirth = scanner.nextLine();
    LocalDate dob = LocalDate.parse(dateOfBirth);
    this.ageValid = analyseAge(dob);
    System.out.println(" Please enter their card number, only Visa, MasterCard, and American Express cards are accepted.");
    this.cardNumber = scanner.nextLong();
    cardNumberValid = analyseCardNumber(cardNumber);
    System.out.println("Please enter your card expiry date");
    this.cardExpiryDate = scanner.nextLine();
    analyseCardExpiryDate(cardExpiryDate);
    System.out.println("Please input your cvv");
    this.cvv = scanner.nextInt();
    validCVV=analyseCVV(cardProvider,cvv);
    finalCheckPoint();
    scanner.close();
}
   private boolean analyseEmail(String emailAddress){
    if (emailAddress.contains("@") && emailAddress.contains(".")) {
        System.out.println("Email is valid");
        return true;
    } else {
        System.out.println("Invalid email address.Going back to the start of the registration");
        return false;
    }
   
   }
   private boolean analyseAge(LocalDate dob){
    LocalDate currentDate = LocalDate.now();
    Period period = Period.between(dob, currentDate);
    int age = period.getYears();
    boolean isBirthday = dob.getMonth()== currentDate.getMonth() && dob.getDayOfMonth() == currentDate.getDayOfMonth()&&age>=18;
    if (userType.equals("VIP 用户")) {
     if (isBirthday && age<=18 && age >12) {
        System.out.println("Happy Birthday!You get 25% discount on the VIP subscription fee for being born today and being under 18!");
        minorAndBirthday =true;
     }else if(!isBirthday && age<=18 && age >12){
        System.out.println("You get 20% discount on the VIP subscription fee for being under 18!");
        minor =true;
     }else if ( age<=12 || age >120) {
        System.out.println("Looks like you are either too young or already dead. Sorry, you can’t be our user. Have a nice day");

    }
        System.exit(0);
    }
    return isBirthday;
   }

   private boolean analyseCardNumber(long cardNumber){
    String cardNumberStr = String.valueOf(cardNumber);
    int firstTwoDigits = Integer.parseInt(cardNumberStr.substring(0, 2));
    int firstFourDigits = Integer.parseInt(cardNumberStr.substring(0, 4));
    if (cardNumberStr.length()==13 ||cardNumberStr.length() ==15 && cardNumberStr.startsWith("4")) {
        String cardProvider = "VISA";
      
    }else if (cardNumberStr.length() == 16 && (firstTwoDigits >= 51 && firstTwoDigits <=55 || firstTwoDigits >=2221 && firstTwoDigits <=2720)) {
        String cardProvider = "MasterCard";
    }else if (cardNumberStr.length() == 15 && cardNumberStr.startsWith("34") || cardNumberStr.startsWith("37")) {
        String cardProvider = "American Express";
    }else{
        System.out.println("Sorry, but we accept only VISA, MasterCard, or American Express cards. Please try again with a valid card.Going back to the start of the registration. ");
        
    }
    registration();
   return true;
   }
   private boolean analyseCardExpiryDate(String cardExpiryDateString){
    int month = Integer.parseInt(cardExpiryDateString.substring(0, 2));
    int year = Integer.parseInt(cardExpiryDateString.substring(3, 5))+2000;
    LocalDate currentDate = LocalDate.now();
    int currentYear = currentDate.getYear();
    int currentMonth = currentDate.getMonthValue();
    if (year > currentYear || (year == currentYear && month >= currentMonth)) {
        System.out.println("The card is still valid.");
    } else {
        System.out.println("Sorry,your card has expired. Please use a different card. Going back to the start of the registration process.");
    }
    registration();
    return true;
   }
   private boolean analyseCVV(String cardProvider, int cvv){
    String cvvStr = String.valueOf(cvv);
    if(cardProvider.equals("American Express")&& cvvStr.length()==4 || cardProvider.equals("VISA") && cvvStr.length()==3){
        System.out.println("Card CVV is valid");
    }else{
        System.out.println("Invalid CVV for the given card.  Going back to the start of the registration process.");
    }
registration();
    return true;
    }

   private void finalCheckPoint(){
    if (emailValid && ageValid && cardNumberValid && cardStillValid && validCVV) {
        chargeFees();
        

    }else{
        System.out.println("Sorry, your registration was unsuccessful due to the following reason(s)");
        if (!emailValid) {
            System.out.println("Invalid email address");
        }
        if (!ageValid) {
            System.out.println("Invalid age");
        }
        if (!cardNumberValid) {
            System.out.println("Invalid card number");
        }
        if (!cardStillValid) {
            System.out.println("Expired card");
        }
        if (!validCVV) {
            System.out.println("Invalid CVV");
        }
        System.out.println("Going back to the start of the registration process.");
        registration();
    }
    }
    private void chargeFees(){
if (minorAndBirthday==true ) {
    feeToCharge = VIP_BASE_FEE * (1 - VIP_DISCOUNT_UNDER_18_BIRTHDAY / 100);
    
}else{
    feeToCharge = VIP_BASE_FEE;
   

    }
    String cardLastFourDigits = String.valueOf(cardNumber).substring(String.valueOf(cardNumber).length() - 4, String.valueOf(cardNumber).length()-1);
    System.out.println("Thank you for your payment. \r\n" + //
                "A fee of " + feeToCharge + " has been charged to your card ending with "+ cardLastFourDigits + feeToCharge+"Value stored in feeToCharge" +cardLastFourDigits+"  The last four digits of the card.");
}
@Override
public String toString(){
String cardNumberStr = String.valueOf(cardNumber);
String censoredPart = cardNumberStr.replaceAll(cardNumberStr.substring(0,cardNumberStr.length() - 4), "****");
String lastFourDigits = cardNumberStr.substring(cardNumberStr.length() - 4, cardNumberStr.length()-1);
String censoredNumber = censoredPart + lastFourDigits;
return "Registration successful! Here are your details:\r\n" + //
        "Email Address:"+ emailAddress + "\r\n" + //
        "Date of Birth: " + dateOfBirth + "\r\n" + //
        "Card Number: " + censoredNumber + "\r\n" + //
        "Card Provider: " + cardProvider + "\r\n" + //
        "Card Expiry Date: " + cardExpiryDate + "\r\n" + //
        "User Type: " + userType + "\r\n" + //
        "Full Name: "+ fullName + "\r\n" + //
        "Email Address: " + emailAddress + "\r\n" + //
        "Date of Birth: " + dateOfBirth + "\r\n" + //
        "Card Number: " + censoredNumber + "\r\n" + //
        "Card Provider: " + cardProvider + "\r\n" + //
        "Card Expiry Date: " + cardExpiryDate;
}
   }