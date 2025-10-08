import java.net.SocketTimeoutException;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Home_work1 {
    public static void main(String[] args) {
        System.out.println("Hello world");

        String numberOfLions;

        final int NUM = 5;

        String word = "Lion";

        numberOfLions = NUM + word;

        System.out.println(NUM);
        System.out.println(word);
        System.out.println(numberOfLions);



        if (NUM < 0) {
            System.out.println("Отрицательное число");
        }else if (NUM > 0) {
            System.out.println("Положительное число");
        }else {
            System.out.println("Ноль");
        }


        System.out.println("Введите ваше имя");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        System.out.println("Привет" + name + "!");







        }



    }

