public class Main {
    public static void main(String[] args) {
        eRyder bike = new eRyder("12345678",80,true,15.5);
         bike.printBikeDetails();
        bike.ride(80, true);
        bike.printRideDetails(3);
        eRyder bike2 = new eRyder("87654321",80,false,15.5,"KIKI","1234567890");
        bike2.printBikeDetails();
        bike2.ride(80, false);
        bike2.printRideDetails(20);
        double totalFare=bike2.totalFare(20);
        String str1 = "我对服务非常满意";
        String str2 = "这两电动车骑起来相当舒服";
        String str3 ="这辆电动自行车的电池续航令人印象深刻"; 
        String str4 = "客户支持很有帮助且响应迅速";
        String str5 ="我会想我的朋友和家人推荐这辆电动自行车";
        Feedback feedback =new Feedback("Jiang", "Meiqi", "2249831949@qq.com");
        feedback.analyseFeedback(true, str1, str2, str3, str4, str5);
        System.out.println(feedback.toString());
        UserRegistration userRegistration = new UserRegistration();
        userRegistration.registration();
        System.out.println(userRegistration);
        AdminPanel adminPanel = new AdminPanel();
        adminPanel.userManagementOptions();
    }
}    















