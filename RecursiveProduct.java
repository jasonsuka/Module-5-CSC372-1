import java.util.Scanner;

public class RecursiveProduct {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] nums = new int[5];

        System.out.println("Enter five numbers:");

        for (int i = 0; i < nums.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            nums[i] = scanner.nextInt();
        }

        int product = recursiveProduct(nums, 0);

        System.out.println("The product of all five numbers is: " + product);
    }

    // Recursive method
    public static int recursiveProduct(int[] numbers, int index) {
        // Base case: last number
        if (index == numbers.length - 1) {
            return numbers[index];
        }

        // Recursive case
        return numbers[index] * recursiveProduct(numbers, index + 1);
    }
}
