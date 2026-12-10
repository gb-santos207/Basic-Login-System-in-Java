import java.util.Scanner;

public class Main {
    static void main() {
        Configure c = new Configure();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Basic Login System in Java");
        System.out.println("--------------------------");
        boolean active = true;

        while(active){
            System.out.println("Choose an option: " +
                    "\n1) Register: " +
                    "\n2) Login: " +
                    "\n3) Exit: ");

            int choose = scanner.nextInt();
            if (choose == 3) break;
            switch(choose){
                case 1 -> {
                    System.out.println("--- Create Account ---");
                    System.out.println("Enter a name: ");
                    String name = scanner.next();

                    System.out.println("Enter your password: ");
                    String password = scanner.next();

                    try {
                        boolean logged = c.registerAutenticator(name);
                        if (logged) {System.out.println("This name is already in use");}
                        else {c.createAccount(name, password);
                        System.out.println("Account created successfully!");}
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error creating account: " + e.getMessage());
                    }
                }
                case 2 -> {
                    System.out.println("\n--- Login ---");
                    System.out.print("Enter a name: ");
                    String name = scanner.next();

                    System.out.print("Enter your password: ");
                    String password = scanner.next();

                    boolean logged = c.autenticator(name, password);
                    if (logged) {
                        System.out.println("Login successful! Welcome " + name + ".");
                    } else {
                        System.out.println("Invalid name or password.");
                    }
                }
                default -> System.out.println("Invalid option!");
            }

        }

        scanner.close();
    }
}
