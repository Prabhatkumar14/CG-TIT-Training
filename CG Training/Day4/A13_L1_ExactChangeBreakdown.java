/* public class MinimumBreakdown {
    public static void main(String[] args) {

        int paid = 2000;
        int fare = 637;
        int balance = paid - fare;
        System.out.println("Change Owed: Rs " + balance);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {
            int count = balance / notes[i];
            if (count > 0) {
                System.out.print(notes[i] + "x" + count + " | ");
            }
            balance = balance % notes[i];
        }
    }
}*/

public class A13_L1_ExactChangeBreakdown {
    public static void main(String[] args) {
        int ch = 2000 - 637;
        System.out.println("Change Owed: Rs " + ch);
        boolean first = true;

        for (int x : new int[]{500, 200, 100, 50, 20, 10, 5, 2, 1}) {
            int c = ch / x;
            if (c > 0) {
                System.out.print((!first ? " | " : "") + x + "x" + c);
                first = false;
                ch %= x;
            }
        }

        System.out.println();
    }
}