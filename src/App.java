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
        sc.nextLine();
        
        switch (days) {
            case 1:
                System.out.println("Once a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty = sc.nextLine();
                
                if (difficulty.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 2:
                System.out.println("Twice a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty2 = sc.nextLine();
                
                if (difficulty2.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty2.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty2.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 3:
                System.out.println("Thrice a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty3 = sc.nextLine();
                
                if (difficulty3.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty3.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty3.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 4:
                System.out.println("Four times a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty4 = sc.nextLine();
                
                if (difficulty4.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty4.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty4.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 5:
                System.out.println("Five times a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty5 = sc.nextLine();
                
                if (difficulty5.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty5.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty5.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 6:
                System.out.println("Six times a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty6 = sc.nextLine();
                
                if (difficulty6.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty6.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty6.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 7:
                System.out.println("Seven times a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty7 = sc.nextLine();
                
                if (difficulty7.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty7.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty7.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
        }
    }
    @Override
    public void TimeSetter() {
        
    }
}

class Gym extends Workout implements Time { // 06 midterms inheritance
    private int kg; // 05 midterms encapsulation
    private int reps;
    
    public void doWorkout() {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many days do you want to workout? ");
        
        int days = sc.nextInt();
        sc.nextLine();
        
        switch (days) {
            case 1:
                System.out.println("Once a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty = sc.nextLine();
                
                if (difficulty.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 2:
                System.out.println("Twice a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty2 = sc.nextLine();
                
                if (difficulty2.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty2.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty2.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 3:
                System.out.println("Thrice a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty3 = sc.nextLine();
                
                if (difficulty3.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty3.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty3.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 4:
                System.out.println("Four times a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty4 = sc.nextLine();
                
                if (difficulty4.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty4.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty4.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 5:
                System.out.println("Five times a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty5 = sc.nextLine();
                
                if (difficulty5.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty5.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty5.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 6:
                System.out.println("Six times a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty6 = sc.nextLine();
                
                if (difficulty6.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty6.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty6.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
            break;
            
            case 7:
                System.out.println("Seven times a week");
                System.out.print("Beginner, Intermediate or Advanced? ");
                String difficulty7 = sc.nextLine();
                
                if (difficulty7.equalsIgnoreCase("Beginner")) {
                    System.out.println("YES");
                } else if (difficulty7.equalsIgnoreCase("Intermediate")) {
                    System.out.println("YEA");
                } else if (difficulty7.equalsIgnoreCase("Advanced")) {
                    System.out.println("YUH");
                }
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
		Workout g = new Gym();

        System.out.println("What workout do you want to do?");
		System.out.print("Calisthenics or Gym? ");
		
		String choice = sc.nextLine();
		
		if (choice.equalsIgnoreCase("Calisthenics")) {
		    c.doWorkout();
		} else if (choice.equalsIgnoreCase("Gym")) {
		    g.doWorkout();
		}

        // * Hello good day po student sorry for being a burden as a teacher i really
        // want all of you to be good if not good knowledgable in programming so i decided
        // to make this to challange you to be better, im very much sorry for this i hope one day 
        // you all understand that im doing this to prepare you for the future <3   *//
    }
}
