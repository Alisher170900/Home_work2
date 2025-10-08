import java.util.Random;

public class Home_work_2 {
   public static String permission(int age, int temperature) {
      if (age >= 20 && age <= 45 && temperature >= -20 && temperature <= 30) {
         return "Можно идти гулять";
      } else if (age < 20 && temperature >= 0 && temperature <= 28) {
         return "Можно идти гулять";
      } else if (age > 45 && temperature >= -10 && temperature <= 25) {
         return "Можно идти гулять";
      } else {
         return "Оставайтесь дома";
      }
   }
public static int generateRandomAge () {
   Random random = new Random();
   return random.nextInt(100);
}

public static void main (String[] args){
   int age1 = generateRandomAge();
   System.out.println("Возвраст: " + age1 + ", Температура: 10 => " + permission(age1, 10));
   int age2 = generateRandomAge();
   System.out.println("Возвраст: " + age2 + ", Температура: -15 => " + permission(age2, -15));
   int age3 = generateRandomAge();
   System.out.println("Возвраст: " + age3 + ", Температура: 25 => " + permission(age3, 25));
   int age4 = generateRandomAge();
   System.out.println("Возвраст: " + age4 + ", Температура: 30 => " + permission(age4, 30));
   int age5 = generateRandomAge();
   System.out.println("Возвраст: " + age5 + ", Температура: 5 =>" + permission(age5, 5));
   
   }
}