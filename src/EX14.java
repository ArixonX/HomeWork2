import java.util.Scanner;
public class EX14 {
public static void printAboveAverage() {
    Scanner scanner = new Scanner(System.in);
    int[] numbers = new int[10];
    int sum = 0;

    for (int i = 0; i < 10; i++) {
        System.out.print("Enter number " + (i + 1) + ": ");
        numbers[i] = scanner.nextInt();
        sum += numbers[i];
    }

    double average = (double) sum / 10;

    System.out.println("Average: " + average);
    System.out.println("Numbers greater than the average:");

    for (int i = 0; i < 10; i++) {
        if (numbers[i] > average) {
            System.out.print(numbers[i] + " ");
        }
    }
}
}
