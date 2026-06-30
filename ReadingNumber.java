import java.util.Scanner;
public class ReadingNumber {
    public static void main(String[] agrs) {
        Scanner scanner = new Scanner (System.in);
        System.out.print("Nhập số cần đọc: ");
        int number = scanner.nextInt();
        if (number == 0) {
            System.out.println("zero");
            return;
        }
        if (number < 0 || number > 999) {
            System.out.println("Out of ability");
            return;
        }
        int hundreds = number / 100;
        int lastTwo = number % 100;
        int tens = (number % 100) / 10;
        int ones = number % 10;
        if (hundreds > 0) {
            switch (hundreds) {
            case 1:
                System.out.print("one hundred");
                break;
            case 2:
                System.out.print("two hundred");
                break;
            case 3:
                System.out.print("three hundred");
                break;
            case 4:
                System.out.print("four hundred");
                break;
            case 5:
                System.out.print("five hundred");
                break;
            case 6:
                System.out.print("six hundred");
                break;
            case 7:
                System.out.print("seven hundred");
                break;
            case 8:
                System.out.print("eight hundred");
                break;
            case 9:
                System.out.print("nine hundred");
                break;
            }
            if (hundreds > 0 && lastTwo > 0) {
                System.out.print(" and");
            }
        }
        if (tens == 1) {
            switch (lastTwo) {
            case 10: 
                System.out.print("ten");
                break;
            case 11:
                System.out.print("eleven");
                break;
            case 12:
                System.out.print("twelve");
                break;
            case 13:
                System.out.print("thirteen");
                break;
            case 14:
                System.out.print("fourteen");
                break;
            case 15:
                System.out.print("fifteen");
                break;
            case 16:
                System.out.print("sixteen");
                break;
            case 17:
                System.out.print("seventeen");
                break;
            case 18:
                System.out.print("eighteen");
                break;
            case 19:
                System.out.print("nineteen");
                break;
            }
        } else {
            switch (tens) {
            case 2: 
                System.out.print(" twenty");
                break;
            case 3:
                System.out.print(" thirty");
                break;
            case 4:
                System.out.print(" forty");
                break;
            case 5:
                System.out.print(" fifty");
                break;
            case 6:
                System.out.print(" sixty");
                break;
            case 7:
                System.out.print(" seventy");
                break;
            case 8:
                System.out.print(" eighty");
                break;
            case 9:
                System.out.print(" ninety");
                break;
            }
            switch (ones) {
                case 1:
                    System.out.print(" one");
                    break;
                case 2:
                    System.out.print(" two");
                    break;
                case 3:
                    System.out.print(" three");
                    break;
                case 4:
                    System.out.print(" four");
                    break;
                case 5:
                    System.out.print(" five");
                    break;
                case 6:
                    System.out.print(" six");
                    break;
                case 7:
                    System.out.print(" seven");
                    break;
                case 8:
                    System.out.print(" eight");
                    break;
                case 9:
                    System.out.print(" nine");
                    break;
            }
        }
    }
}
