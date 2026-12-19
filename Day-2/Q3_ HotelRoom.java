import java.util.Scanner;

public class HotelRoom {
   public HotelRoom() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter Room Type (S/D/U) ");
      char var2 = var1.next().charAt(0);
      System.out.println("Enter Number of Nights: ");
      int var3 = var1.nextInt();
      System.out.print("Peak Season (true/false): ");
      boolean var4 = var1.nextBoolean();
      System.out.print("Weekend (true/false): ");
      boolean var5 = var1.nextBoolean();
      System.out.print("Breakfast (true/false): ");
      boolean var6 = var1.nextBoolean();
      double var7 = (double)0.0F;
      if (var2 == 'S') {
         var7 = (double)2500.0F;
      } else if (var2 == 'D') {
         var7 = (double)4000.0F;
      } else {
         if (var2 != 'U') {
            System.out.println("Invalid Room Type");
            return;
         }

         var7 = (double)7000.0F;
      }

      if (var4) {
         var7 += var7 * (double)25.0F / (double)100.0F;
      }

      if (var5) {
         var7 += (double)500.0F;
      }

      if (var6) {
         var7 += (double)350.0F;
      }

      double var9 = var7 * (double)var3;
      System.out.printf("Nightly Rate : Rs %.2f%n", var7);
      System.out.printf("Total Bill   : Rs %.2f%n", var9);
   }
}
