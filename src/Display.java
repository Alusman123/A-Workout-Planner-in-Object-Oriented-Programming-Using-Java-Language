import java.util.*;


class Display implements Account { 
    public boolean ask() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Do you want to view your workout plan?: ");
            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase("yes")) {
                return true;
            } else if (answer.equalsIgnoreCase("no")) {
                System.out.print("");
            } else {
                System.out.print("");
            }
        }
    }

    public void Display(String[] exercises) {
        for (String exercise : exercises) {
            System.out.println(exercise);
        }
    }

    public void Display(String type, String[] exercises) {
        System.out.println(type + ":");
        Display(exercises);
    }
}
