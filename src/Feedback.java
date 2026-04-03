public class Feedback {
    private String firstName;
    private String lastName;
    private String email;
    private StringBuilder completeFeedback;
    private String reviewID;
    private boolean longFeedback;
    public Feedback(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
   public void analyseFeedback(boolean isConcation,String sent1,String sent2,String sent3,String sent4,String sent5) {
    if(isConcation ==true){
       completeFeedback = feedbackUsingConcatenation(sent1,sent2,sent3,sent4,sent5);
       checkFeedbackLength(completeFeedback);
       creatReviewID(firstName,lastName,completeFeedback);
    }else{
        completeFeedback = feedbackUsingStringBuilder(sent1,sent2,sent3,sent4,sent5);
        longFeedback=checkFeedbackLength(completeFeedback);
        creatReviewID(firstName,lastName,completeFeedback);


    }

   }
private StringBuilder feedbackUsingConcatenation(String sent1,String sent2,String sent3,String sent4,String sent5) {
    StringBuilder concatenedFeedback=new StringBuilder();
    concatenedFeedback.append(sent1).append(sent2).append(sent3).append(sent4).append(sent5);
    return concatenedFeedback;
}
private StringBuilder feedbackUsingStringBuilder(String sent1,String sent2,String sent3,String sent4,String sent5) {
    StringBuilder sb = new StringBuilder();
    sb.append(sent1).append(sent2).append(sent3).append(sent4).append(sent5);
    return sb;

}
private boolean checkFeedbackLength(StringBuilder completeFeedback){
if(completeFeedback.length() >500){
return true;
}else{
    return false;

}
}
private void creatReviewID(String firstName, String lastName, StringBuilder completeFeedback){
    reviewID = firstName.substring(2, 4).toUpperCase() + lastName.substring(2, 4).toUpperCase() + completeFeedback.substring(10,15).toLowerCase()+completeFeedback.length()+"_";
   reviewID = reviewID + System.currentTimeMillis();
    reviewID = reviewID.replace(" ", "");
 
}
public String toString(){
    return "First Name:" + firstName + ", Last Name:" + lastName + ", Email:" + email + ", Complete Feedback:" + completeFeedback +"longFeedback:" + longFeedback + ", Review ID:" + reviewID;
}

}