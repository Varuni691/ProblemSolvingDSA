import java.util.Arrays;
import java.util.Scanner;

public class Day10 {
    static Scanner sc = new Scanner(System.in);

    // 1. Print Pascal's Triangle
    static void pascalTriangle(int rows) {
        for (int i = 0; i < rows; i++) {
            long value = 1;

            for (int space = 0; space < rows - i - 1; space++) {
                System.out.print(" ");
            }

            for (int j = 0; j <= i; j++) {
                System.out.print(value + " ");
                value = value * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }

    // 2. Find the largest element
    static int largest(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }

        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // 3. Find the second-largest DISTINCT element
    static Integer secondLargest(int[] arr) {
        Integer largest = null;
        Integer second = null;

        for (int num : arr) {
            if (largest == null || num > largest) {
                second = largest;
                largest = num;
            } else if (num != largest && (second == null || num > second)) {
                second = num;
            }
        }
        return second; // null means no second-largest distinct value exists
    }

    // 4. Remove duplicates while preserving original order
    static int[] removeDuplicates(int[] arr) {
        int[] temp = new int[arr.length];
        int size = 0;

        for (int num : arr) {
            boolean alreadyPresent = false;

            for (int i = 0; i < size; i++) {
                if (temp[i] == num) {
                    alreadyPresent = true;
                    break;
                }
            }

            if (!alreadyPresent) {
                temp[size] = num;
                size++;
            }
        }

        return Arrays.copyOf(temp, size);
    }

    static int[] readArray() {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 0) {
            throw new IllegalArgumentException("Array size cannot be negative.");
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        return arr;
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== DAY 10: ARRAYS AND PATTERNS =====");
            System.out.println("1. Pascal Triangle");
            System.out.println("2. Largest element in an array");
            System.out.println("3. Second-largest DISTINCT element");
            System.out.println("4. Remove duplicates from an array");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of rows: ");
                    int rows = sc.nextInt();
                    if (rows < 0) {
                        System.out.println("Rows cannot be negative.");
                    } else {
                        pascalTriangle(rows);
                    }
                    break;

                case 2: {
                    int[] arr = readArray();
                    if (arr.length == 0) {
                        System.out.println("Array is empty.");
                    } else {
                        System.out.println("Largest = " + largest(arr));
                    }
                    break;
                }

                case 3: {