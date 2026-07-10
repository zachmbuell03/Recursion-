package Recursion;

import java.util.Scanner;

public class Recursion {
    public static void readNumbers(int[] nums, int index, Scanner sc) {
        if (index == nums.length) {
            return; 
        }

        System.out.print("Enter number " + (index + 1) + ": ");
        nums[index] = sc.nextInt();

        readNumbers(nums, index + 1, sc); 
    }

    public static int product(int[] nums, int index) {
        if (index == nums.length - 1) {
            return nums[index]; 
        }

        return nums[index] * product(nums, index + 1); 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[5];

        readNumbers(nums, 0, sc);

        int result = product(nums, 0);

        System.out.println("The product of all five numbers is: " + result);
    }
}
