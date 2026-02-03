import java.util.Scanner;

public class Registration{
    public static void main (String[]args){
        Scanner sc = new Scanner (System.in);

        System.out.println("enter a username:");
        String username = sc.nextLine();

        System.out.println("enter a password :");
        String password = sc.nextLine();

        System.out.println("enter a age:");
        int age = sc.nextInt();

        if(username.trim().isEmpty()) {
            System.out.println("error:username must not be empty");
        }
        else if(password.length()<8){
            System.out.println("error:password must be at least 8 character ");
        }

        else if (age < 18){
            System.out.println("error:age must not be less than 18");
        }
        else{
            System.out.println("registration successful");
        }
        sc.close();


    }
}