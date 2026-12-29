import java.util.Scanner;

public class Main {
    private static final String[] ones = {
            "", "One", "Two", "Three", "Four", "Five",
            "Six", "Seven", "Eight", "Nine", "Ten",
            "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen",
            "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] tens = {
            "", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety"
    };

    public static String convert(long number) {
        if (number == 0)
            return "Zero";
        if (number < 0)
            return "Negative " + convert(-number);

        String result = "";

        if (number >= 1_000_000_000) {
            result += convert(number / 1_000_000_000) + " Billion and ";
            number %= 1_000_000_000;
        }
        if (number >= 1_000_000) {
            result += convert(number / 1_000_000) + " Million and ";
            number %= 1_000_000;
        }
        if (number >= 1_000) {
            result += convert(number / 1_000) + " Thousand and ";
            number %= 1_000;
        }
        if (number >= 100) {
            result += ones[(int) number / 100] + " Hundred and ";
            number %= 100;
        }
        if (number >= 20) {
            result += tens[(int) number / 10] + " ";
            number %= 10;
        }
        if (number > 0) {
            result += ones[(int) number];
        }
        return result.trim();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your number from 0-999: ");
        long number = scanner.nextInt();
        if (number < 0 || number > 999) {
            System.out.println("Invalid number. Please enter a number between 0 and 999.");
        } else {
            System.out.println(convert(number));
        }
        scanner.close();
    }
}
