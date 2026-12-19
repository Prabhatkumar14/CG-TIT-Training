import java.util.Scanner;

public class Warehouse {
   public Warehouse() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter Zone 1 Coordinates:");
      System.out.print("Enter x1: ");
      int var2 = var1.nextInt();
      System.out.print("Enter y1: ");
      int var3 = var1.nextInt();
      System.out.print("Enter x2: ");
      int var4 = var1.nextInt();
      System.out.print("Enter y2: ");
      int var5 = var1.nextInt();
      System.out.println("Enter Zone 2 Coordinates:");
      System.out.print("Enter x3: ");
      int var6 = var1.nextInt();
      System.out.print("Enter y3: ");
      int var7 = var1.nextInt();
      System.out.print("Enter x4: ");
      int var8 = var1.nextInt();
      System.out.print("Enter y4: ");
      int var9 = var1.nextInt();
      int var10 = Math.min(var4, var8) - Math.max(var2, var6);
      int var11 = Math.min(var5, var9) - Math.max(var3, var7);
      if (var10 > 0 && var11 > 0) {
         int var12 = var10 * var11;
         System.out.println("Zones Overlap: Yes");
         System.out.println("Overlap Area: " + var12 + " sq.m");
      } else {
         System.out.println("Zones Overlap: No");
         System.out.println("Overlap Area: 0 sq.m");
      }

      var1.close();
   }
}
