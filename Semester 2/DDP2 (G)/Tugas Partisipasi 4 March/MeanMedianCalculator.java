import java.util.Arrays;
import java.util.Scanner;

public class MeanMedianCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Fixed maximum size
        int[] numbers = new int[100];
        int count = 0;

        System.out.println("Write down some positive integers.");
        System.out.print("To finish, write down a negative integer: ");

        while (true) {
            int num = scanner.nextInt();
            if (num < 0) {
                break; // stop when a negative integer is entered
            }
            if (count < numbers.length) {
                numbers[count++] = num;
            } else {
                System.out.println("Maximum input size reached!");
                break;
            }
        }

        if (count == 0) {
            System.out.println("No positive integers were entered.");
            return;
        }

        // Calculate mean
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += numbers[i];
        }
        double mean = sum / count;

        // Copy only the filled portion and sort
        int[] sorted = Arrays.copyOf(numbers, count);
        Arrays.sort(sorted);

        // Calculate median
        double median;
        if (count % 2 == 0) {
            median = (sorted[count / 2 - 1] + sorted[count / 2]) / 2.0;
        } else {
            median = sorted[count / 2];
        }

        // Output results
        System.out.print("Your numbers: ");
        for (int i = 0; i < count; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        System.out.printf("Mean: %.2f%n", mean);
        System.out.printf("Median: %.2f%n", median);
    }
}