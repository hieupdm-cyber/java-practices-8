import java.util.Scanner;

public class Main {
    private static String getOnes(int number) {
        switch (number) {
            case 1:
                return "One";
            case 2:
                return "Two";
            case 3:
                return "Three";
            case 4:
                return "Four";
            case 5:
                return "Five";
            case 6:
                return "Six";
            case 7:
                return "Seven";
            case 8:
                return "Eight";
            case 9:
                return "Nine";
            case 10:
                return "Ten";
            case 11:
                return "Eleven";
            case 12:
                return "Twelve";
            case 13:
                return "Thirteen";
            case 14:
                return "Fourteen";
            case 15:
                return "Fifteen";
            case 16:
                return "Sixteen";
            case 17:
                return "Seventeen";
            case 18:
                return "Eighteen";
            case 19:
                return "Nineteen";
            default:
                return "";
        }
    }

    private static String getTens(int number) {
        switch (number) {
            case 2:
                return "Twenty";
            case 3:
                return "Thirty";
            case 4:
                return "Forty";
            case 5:
                return "Fifty";
            case 6:
                return "Sixty";
            case 7:
                return "Seventy";
            case 8:
                return "Eighty";
            case 9:
                return "Ninety";
            default:
                return "";
        }
    }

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
            result += getOnes((int) (number / 100)) + " Hundred and ";
            number %= 100;
        }
        if (number >= 20) {
            result += getTens((int) (number / 10)) + " ";
            number %= 10;
        }
        if (number > 0) {
            result += getOnes((int) number);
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
