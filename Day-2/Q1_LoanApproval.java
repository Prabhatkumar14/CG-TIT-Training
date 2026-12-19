import java.util.Scanner;

public class LoanApproval {
   public LoanApproval() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      short var2 = 780;
      double var3 = (double)900000.0F;
      double var5 = (double)32.0F;
      if (var2 < 600) {
         System.out.println("Loan Decision: Rejected");
      } else if (var2 >= 750 && var5 <= (double)40.0F) {
         System.out.println("Loan Decision: Approved (Prime 9.0%)");
      } else if (var2 >= 600 && var2 <= 749 && var5 <= (double)35.0F && var3 >= (double)400000.0F) {
         System.out.println("Loan Decision: Approved (Standard 11.5%)");
      } else {
         System.out.println("Loan Decision: Manual Review");
      }

      var1.close();
   }
}
