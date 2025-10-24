import java.util.Scanner;

public class Main {

    public static int YearCount (int year){
        int d;
        if (year % 400 == 0) {
            d = 366;
        } else if (year % 100 == 0) {
            d = 365;
        } else if (year % 4 == 0 && year % 100 != 0) {
            d = 366;
        } else {
            d = 365;
        }
        return d;
    }


    public static void main (String [] args) {
        Scanner scanner = new Scanner(System.in);

        int x = 0;

        while (true) {
            System.out.print("Введите год ");
            int year = scanner.nextInt();
            System.out.print("Введите число дней в году ");
            int days = scanner.nextInt();
            if (days == YearCount(year)) {
                x++;
            }
            else if (days != YearCount(year)){
                System.out.println ("Неправильно! Правильный ответ - " + YearCount(year));
                System.out.println ("Твой счет:" + x);
                break;
            }

        }
    }

}
