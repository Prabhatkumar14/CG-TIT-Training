
public class EndingScore {
    public static void main(String[] args) {
        int sub1 = 92;
        int sub2 = 88;
        int sub3 = 90;
        String standing;
        double total = sub1 + sub2 +sub3;
        double percentage = (total /300)*100;
        double score = percentage/10;
        if(sub1 < 40 || sub2 < 40 || sub3 <40){
            standing = "Fail";
        }
        else if(score >= 8.5 && sub1>=50 && sub2>= 50 && sub3>= 50){
            standing = "First Division with Distinction";
        }
        else if(score >= 6.0){
            standing = "First Division";
        }
        else if(score>= 4.0){
            standing = "Pass";
        }
        else{
            standing = "Fail";
        }
        System.out.printf("Percentage: %.2f%%", percentage);
        System.out.printf(" | Score: %.2f/10", score);
        System.out.println(" | Standing: " + standing);

    }
}
