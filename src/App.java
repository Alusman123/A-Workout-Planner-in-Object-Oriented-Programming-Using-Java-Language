import java.util.*;

public class App implements Account {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
		Workout c = new Calisthenics();
		Workout g = new Gym();
        		Display d = new Display();
		
		Account.username();
		
        for (;;) {
        System.out.println("What workout do you want to do?");
		System.out.print("Calisthenics or Gym? ");
		
		String choice = sc.nextLine();
		
		if (choice.equalsIgnoreCase("Calisthenics")) {
		    c.doWorkout(d);
		    break;
		} else if (choice.equalsIgnoreCase("Gym")) {
		    g.doWorkout(d);
		    break;
		    }
        }

        // * Hello good day po student sorry for being a burden as a teacher i really
        // want all of you to be good if not good knowledgable in programming so i decided
        // to make this to challange you to be better, im very much sorry for this i hope one day 
        // you all understand that im doing this to prepare you for the future <3   *//
    }
}