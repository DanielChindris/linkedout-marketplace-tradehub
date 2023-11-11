import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.println("Enter 1 to create a new account. \n " +
                    "Enter 2 to log in to an existing account");
            String account = s.nextLine();
            if (account.equals("1")) {
                System.out.println("Please enter your email");
                String email = s.nextLine();
                System.out.println("Please enter your password. Passwords should be between 3-14 characters");
                String password = s.nextLine();
                boolean validPassword = false;
                while (validPassword) {
                    if (password.length() < 3) {
                        System.out.println("Password is Too Short! Please try again.");
                        password = s.nextLine();
                    } else if (password.length() > 14) {
                        System.out.println("Password is Too Long! Please try again!");
                        password = s.nextLine();
                    } else {
                        validPassword = true;
                    }
                }
                System.out.println("Please choose your user type:" +
                                    "\n By Entering 1: Customer\n By Entering 2: Seller");
                String userType = s.nextLine();
                while (true) {
                    if (userType.equals("1")) {
                        //TODO: implement parameters
                        Customer newCustomer = new Customer();
                        break;
                    } else if (userType.equals("2")) {
                        //TODO: implement parameters
                        Seller newSeller = new Seller();
                        break;
                    } else {
                        System.out.println("Please Enter either 1 for Customer or 2 for Seller!");
                    }
                }
            } else if (account.equals("2")) {
                System.out.println("Please enter your email");
                String email = s.nextLine();
                System.out.println("Please enter your password. Passwords should be between 3-14 characters");
                String password = s.nextLine();
            }
        }












        s.close();
    }
}
