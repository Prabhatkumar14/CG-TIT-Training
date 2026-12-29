


public class SpiralClockwise {
    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int top = 0;
        int bottom = 2;
        int left = 0;
        int right = 2;

        int i;

        while (top <= bottom && left <= right) {

            //  Top row: Left to Right
            for (i = left; i <= right; i++) {
                System.out.print(arr[top][i] + " ");
            }
            top++;

            //  Right column: Top to Bottom
            for (i = top; i <= bottom; i++) {
                System.out.print(arr[i][right] + " ");
            }
            right--;

            //  Bottom row: Right to Left
            if (top <= bottom) {
                for (i = right; i >= left; i--) {
                    System.out.print(arr[bottom][i] + " ");
                }
                bottom--;
            }

            //  Left column: Bottom to Top
            if (left <= right) {
                for (i = bottom; i >= top; i--) {
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
        }
    }
}
