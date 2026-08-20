public class Pattern39 {
    public static void main(String[] args) {
        int rows = 3;
        int num = 1;

        for (int i = 1; i <= rows; i++) {

            // Print spaces
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("  ");
            }

            // Number of elements in each row (1, 3, 5)
            int count = 2 * i - 1;

            int temp = num;

            for (int j = 1; j <= count; j++) {
                System.out.print(temp + " ");

                // Alternate increasing and decreasing
                if (j % 2 == 1) {
                    temp++;
                } else {
                    temp--;
                }
            }

            num += count;  // Update starting number for next row
            System.out.println();
        }
    }
}
