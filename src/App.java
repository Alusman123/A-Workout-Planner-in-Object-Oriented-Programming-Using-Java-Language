import java.util.*;

interface Time { // 08 pre-finals interface
    public void TimeSetter();
}


abstract class Workout {// 07 pre-finals abstract
    public abstract void doWorkout();
}

class Calisthenics extends Workout implements Time { // 06 midterms inheritance
    private String type; // 05 midterms encapsulation
    private int reps;
    
    public void doWorkout() {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many days do you want to workout? ");
        
        int days = sc.nextInt();
        
        switch (days) {
            case 1:
                System.out.println("Once a week");
            break;
            
            case 2:
                System.out.println("Twice a week");
            break;
            
            case 3:
                System.out.println("Thrice a week");
            break;
            
            case 4:
                System.out.println("Four times a week");
            break;
            
            case 5:
                System.out.println("Five times a week");
            break;
            
            case 6:
                System.out.println("Six times a week");
            break;
            
            case 7:
                System.out.println("Seven times a week");
            break;
        }
    }
    @Override
    public void TimeSetter() {
        
    }
}

class Weights extends Workout implements Time { // 06 midterms inheritance
    private int kg; // 05 midterms encapsulation
    private int reps;
    
    public void doWorkout() {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many days do you want to workout? ");
        
        int days = sc.nextInt();
        
        switch (days) {
            case 1:
                System.out.println("Once a week");
            break;
            
            case 2:
                System.out.println("Twice a week");
            break;
            
            case 3:
                System.out.println("Thrice a week");
            break;
            
            case 4:
                System.out.println("Four times a week");
            break;
            
            case 5:
                System.out.println("Five times a week");
            break;
            
            case 6:
                System.out.println("Six times a week");
            break;
            
            case 7:
                System.out.println("Seven times a week");
            break;
        }
    }
    @Override
    public void TimeSetter() {
        
    }
}

class Display { // 04 midterms constructor
    void Display() {
        // dito narin mag polymorphism cguro, figure out nalang
    }
}

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
		Workout c = new Calisthenics();
		Workout w = new Weights();

        System.out.println("What workout do you want to do?");
		System.out.print("Calisthenics or Weightlifting? ");
		
		String choice = sc.nextLine();
		
		if (choice.equalsIgnoreCase("Calisthenics")) {
		    c.doWorkout();
		} else if (choice.equalsIgnoreCase("Weightlifting")) {
		    w.doWorkout();
		}

        // * Hello good day po student sorry for being a burden as a teacher i really
        // want all of you to be good if not good knowledgable in programming so i decided
        // to make this to challange you to be better, im very much sorry for this i hope one day 
        // you all understand that im doing this to prepare you for the future <3   *//
    }
}
