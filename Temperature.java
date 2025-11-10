import java.util.Scanner;
public class Temperature {
   public static void main(String[] args){
      Scanner input = new Scanner(System.in);

      System.out.print("Enter today's temperature");
      int temperature= input.nextInt();

      if (temperature < 15){
      System.out.println("Cold");
      } else if (temperature >= 15  && temperature < 30 ) {
        System.out.println ("Warm");
      } else
      System.out.println ("Hot");

     
  }
}
