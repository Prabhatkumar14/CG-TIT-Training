import java.util.Scanner;

public class QuadraticRoots {
   public QuadraticRoots() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      double var2 = var1.nextDouble();
      double var4 = var1.nextDouble();
      double var6 = var1.nextDouble();
      double var8 = var4 * var4 - (double)4.0F * var2 * var6;
      System.out.printf("Discriminant: %.2f", var8);
      if (var8 > (double)0.0F) {
         double var10 = (-var4 + Math.sqrt(var8)) / ((double)2.0F * var2);
         double var12 = (-var4 - Math.sqrt(var8)) / ((double)2.0F * var2);
         System.out.println(" | Nature: Two Real Roots");
         System.out.printf("Root 1: %.2f | Root 2: %.2f%n", var10, var12);
      } else if (var8 == (double)0.0F) {
         double var14 = -var4 / ((double)2.0F * var2);
         System.out.println(" | Nature: One Repeated Root");
         System.out.printf("Root: %.2f%n", var14);
      } else {
         System.out.println(" | Nature: Complex (No Real Roots)");
      }

      var1.close();
   }
}
