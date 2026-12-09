import java.util.*;

interface Account {
        static void username() {
            Scanner s = new Scanner(System.in);
            
            System.out.print("Enter a username: ");
            String name = s.nextLine();
            System.out.println("Welcome " + name + "\n");
        }
}