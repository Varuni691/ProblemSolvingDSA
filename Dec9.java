import java.util.Scanner;

public class Dec9 {
    static Scanner sc = new Scanner(System.in);

    // 1. Greatest Common Divisor (Euclidean algorithm)
    static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // 2. Least Common Multiple
    static long lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs((long) a / gcd(a, b) * b);
    }

    // 3. Binary to Decimal
    static long binaryToDecimal(String binary) {
        long decimal = 0;

        for (int i = 0; i < binary.length(); i++) {
            char bit = binary.charAt(i);

            if (bit != '0' && bit != '1') {
                throw new IllegalArgumentException("Input must contain only 0 and 1.");
            }

            decimal = decimal * 2 + (bit - '0');
        }
        return decimal;
    }

    // 4. Decimal to Binary
    static String decimalToBinary(int number) {
        if (number == 0) return "0";

        StringBuilder result = new StringBuilder();

        while (number > 0) {
            int remainder = number % 2;
            result.append(remainder);
            number /= 2;
        }

        return result.reverse().toString();
    }

    // 5. Decimal to Octal
    static String decimalToOctal(int number) {
        if (number == 0) return "0";

        StringBuilder result = new StringBuilder();

        while (number > 0) {
            int remainder = number % 8;
            result.append(remainder);
            number /= 8;
        }

        return result.reverse().toString();
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== DAY 9: NUMBER CONVERSION =====");
            System.out.println("1. GCD");
            System.out.println("2. LCM");
            System.out.println("3. Binary to Decimal");
            System.out.println("4. Decimal to Binary");
            System.out.println("5. Decimal to Octal");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter two integers: ");
                    int a = sc.nextInt();
                    int b = sc.nextInt();
                    System.out.println("GCD = " + gcd(a, b));
                    break;

                case 2:
                    System.out.print("Enter two integers: ");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    System.out.println("LCM = " + lcm(x, y));
                    break;

                case 3:
                    System.out.print("Enter a binary number: ");
                    String binary = sc.next();
                    try {
                        System.out.println("Decimal = " + binaryToDecimal(binary));
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Enter a non-negative decimal integer: ");
                    int decimal1 = sc.nextInt();
                    if (decimal1 < 0) {
                        System.out.println("Please enter a non-negative number.");
                    } else {
                        System.out.println("Binary = " + decimalToBinary(decimal1));
                    }
                    break;

                case 5:
                    System.out.print("Enter a non-negative decimal integer: ");
                    int decimal2 = sc.nextInt();
                    if (decimal2 < 0) {
                        System.out.println("Please enter a non-negative number.");
                    } else {
                        System.out.println("Octal = " + decimalToOctal(decimal2));
                    }
                    break;

                case 0:
                    System.out.println("Day 9 practice completed!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
