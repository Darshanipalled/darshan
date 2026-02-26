import java.util.Scanner;

class LoginExample
 {
    public static void main(String[] args) {

        String username, password;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        username = sc.next();

        System.out.print("Enter password: ");
        password = sc.next();

        if (username.equals("Pavitra")) 
	{

            if (password.equals("Pavitra@123456"))
 	{
                System.out.println("Login is success");
            } 
	else
	 {
                System.out.println("Password is wrong");
            }

        sc.close();
    }
}