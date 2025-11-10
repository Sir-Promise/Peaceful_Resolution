import java.util.Scanner;
public class LoginPincode {
   public static void main(String[] args) {
   Scanner input = new Scanner(System.in);
   String username = "Richard";
   int pincode = 7112025;
  

      System.out.println("Enter username: ");
      String inputRichard = input.nextLine();
      System.out.println("Enter pin code:");
      int richpassword = input.nextInt();
      if (inputRichard.equals(username) && richpassword == pincode){
      System.out.println("Login successful");
      }else

      System.out.println("Login failed");


   }


}
