package Nov_05_2025_Test;

public class HappyNumber_Range {

    public static void main(String[] args) {

        System.out.println("Happy Numbers between 1 to 500:");

        for (int i = 1; i <= 500; i++) {
            int n = i;

            while (true) {
                int sum = 0;

                while (n > 0) {
                    int rem = n % 10;
                    sum += rem * rem;
                    n /= 10;
                }

                if (sum == 1) {
                    System.out.print(i + " ");
                    break;
                }
                else if (sum == 4) {
                    break;
                }

                n = sum;
            }
        }
    }
}
