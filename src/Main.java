import java.util.Scanner;

public class Main {
    private static String readOnes(int digit) {
        switch (digit) {
            case 0:
                return "zero";
            case 1:
                return "one";
            case 2:
                return "two";
            case 3:
                return "three";
            case 4:
                return "four";
            case 5:
                return "five";
            case 6:
                return "six";
            case 7:
                return "seven";
            case 8:
                return "eight";
            case 9:
                return "nine";
            default:
                return "";
        }
    }

    private static String readTeens(int number) {
        switch (number) {
            case 10:
                return "ten";
            case 11:
                return "eleven";
            case 12:
                return "twelve";
            case 13:
                return "thirteen";
            case 14:
                return "fourteen";
            case 15:
                return "fifteen";
            case 16:
                return "sixteen";
            case 17:
                return "seventeen";
            case 18:
                return "eighteen";
            case 19:
                return "nineteen";
            default:
                return "";
        }
    }

    private static String readTens(int ten) {
        switch (ten) {
            case 2:
                return "twenty";
            case 3:
                return "thirty";
            case 4:
                return "forty";
            case 5:
                return "fifty";
            case 6:
                return "sixty";
            case 7:
                return "seventy";
            case 8:
                return "eighty";
            case 9:
                return "ninety";
            default:
                return "";
        }
    }

    public static String convert(int number) {
        if (number < 0 || number > 999) {
            return "out of ability";
        }
        if (number < 10) {
            return readOnes(number);
        }
        if (number < 20) {
            return readTeens(number);
        }
        if (number < 100) {
            int ten = number / 10;
            int one = number % 10;
            if (one == 0) {
                return readTens(ten);
            }
            return readTens(ten) + " " + readOnes(one);
        }

        int hundred = number / 100;
        int remainder = number % 100;
        if (remainder == 0) {
            return readOnes(hundred) + " hundred";
        }
        return readOnes(hundred) + " hundred and " + convert(remainder);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your number from 0-999: ");
        int number = scanner.nextInt();
        System.out.println(convert(number));
        scanner.close();
    }
}
