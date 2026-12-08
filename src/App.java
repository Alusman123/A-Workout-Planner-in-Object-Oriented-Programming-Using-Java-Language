import java.util.*;

interface Account { // 08 pre-finals interface
        HashMap<String, String> user = new HashMap<>();
        
        static void username() {
            Scanner s = new Scanner(System.in);
            
            System.out.print("Enter a username: ");
            String name = s.nextLine();
        }
}


abstract class Workout {// 07 pre-finals abstract
    public abstract void doWorkout(Display d);
}

class Calisthenics extends Workout implements Account { // 06 midterms inheritance
    private int days; // 05 midterms encapsulation
    private String difficulty;
    
    public int getDays() {
        return days;
    }
    
    public void setDays(int days) {
    if (days >= 1 && days <= 7) {
        this.days = days;
    } else {
        this.days = 0;
        System.out.println("Please enter a number of days between 1 and 7.");
        }
    }
    
    public String getDifficulty() {
        return difficulty;
    }
    
    public void setDifficulty(String difficulty) {
        if (difficulty.equalsIgnoreCase("Beginner") ||
            difficulty.equalsIgnoreCase("Intermediate") ||
            difficulty.equalsIgnoreCase("Advanced")) {
            this.difficulty = difficulty;
            } else {
                this.difficulty = "";
                System.out.println("Beginner, intermediate, or advanced?");
            }
    }
    
    private void beginnerCalisthenics(int days, Display d) {
        String[] chest = {
            "Push ups - 3x5",
            "Chair dips - 3x5"
        };

        String[] core = {
            "Crunches - 3x8",
            "Mountain climbers - 3x10"
        };
        String[] back = {
            "Dead Hang - 3x15 seconds",
            "Negative pull ups - 3x3",
            "Scapula pull ups - 3x3"
        };
        String[] legs = {
            "Squats - 3x8",
            "Lunges - 3x4 each side"
        };

        String[] full = {
            "Push ups - 2x5",
            "Chair dips - 2x5",
            "Crunches - 2x8",
            "Mountain climbers - 2x10",
            "Dead Hang - 2x15 seconds",
            "Negative pull ups - 2x3",
            "Scapula pull ups - 2x3",
            "Squats - 2x8",
            "Lunges - 2x4 each side"
        };

        print(days, d, chest, core, back, legs, full);
    }

    private void intermediateCalisthenics(int days, Display d) {
        String[] chest = {
            "Push ups - 3x10-15",
            "Dips - 3x5-10"
        };

        String[] core = {
            "Crunches - 3x15-20",
            "Bicycle crunches - 3x20-40",
            "Hollow body hold - 3x10-20 seconds"
        };

        String[] back = {
            "Dead hang - 3x40 seconds",
            "Scapula pull ups - 3x10",
            "Pull ups - 3x5"
        };

        String[] legs = {
            "Squats - 3x15-25",
            "Lunges - 3x10-15 each side",
            "Assisted pistol squats - 3x10 each side"
        };

        String[] full = {
            "Push ups - 2x10-15",
            "Dips - 2x5-10",
            "Crunches - 2x15-20",
            "Bicycle crunches - 2x20-40",
            "Hollow body hold - 2x10-20 seconds",
            "Dead hang - 2x40 seconds",
            "Scapula pull ups - 2x10",
            "Pull ups - 2x5",
            "Squats - 2x15-25",
            "Lunges - 2x10-15 each side",
            "Assisted pistol squats - 2x10 each side"
        };

        print(days, d, chest, core, back, legs, full);
    }

    private void advancedCalisthenics(int days, Display d) {
        String[] chest = {
            "Push ups - 3x30-50",
            "Pike push ups - 3x10-20",
            "Dips - 3x20"
        };

        String[] core = {
            "Hollow body hold - 3x40 seconds",
            "Bicycle crunches - 3x50",
            "Laying leg raises - 3x20"
        };

        String[] back = {
            "Dead hang - 3x1 minute",
            "Scapula pull ups - 3x20",
            "Pull ups - 3x10-20"
        };

        String[] legs = {
            "Squats - 3x40",
            "Assisted pistol squats - 3x15 each side",
            "Pistol squats - 3x5 each side"
        };

        String[] full = {
            "Push ups - 2x30-50",
            "Pike push ups - 2x10-20",
            "Dips - 2x20",
            "Hollow body hold - 2x40 seconds",
            "Bicycle crunches - 2x50",
            "Laying leg raises - 2x20",
            "Dead hang - 2x1 minute",
            "Scapula pull ups - 2x20",
            "Pull ups - 2x10-20",
            "Squats - 2x40",
            "Assisted pistol squats - 2x15 each side",
            "Pistol squats - 2x5 each side"
        };

        print(days, d, chest, core, back, legs, full);
    }

    private void print(int days, Display d, String[] chest, String[] core, String[] back, String[] legs, String[] full) {
        switch (days) {
            case 1:
                System.out.println("\nFull body");
                System.out.println("Chest:");
                d.Display(chest);

                System.out.println("Core:");
                d.Display(core);

                System.out.println("Back:");
                d.Display(back);

                System.out.println("Legs:");
                d.Display(legs);
            break;

            case 2:
                System.out.println("\nMonday - Chest and Core:");
                d.Display(chest);
                d.Display(core);

                System.out.println("\nTuesday - Back and Legs:");
                d.Display(back);
                d.Display(legs);
            break;

            case 3:
                System.out.println("\nMonday - Chest and Core:");
                d.Display(chest);
                d.Display(core);

                System.out.println("\nWednesday - Back:");
                d.Display(back);

                System.out.println("\nFriday - Legs:");
                d.Display(legs);
            break;

            case 4:
                System.out.println("\nMonday - Chest:");
                d.Display(chest);

                System.out.println("\nTuesday - Core:");
                d.Display(core);

                System.out.println("\nFriday - Back:");
                d.Display(back);

                System.out.println("\nSaturday - Legs:");
                d.Display(legs);
            break;

            case 5:
                System.out.println("\nMonday - Chest:");
                d.Display(chest);

                System.out.println("\nTuesday - Core:");
                d.Display(core);

                System.out.println("\nWednesday - Back:");
                d.Display(back);

                System.out.println("\nThursday - Legs:");
                d.Display(legs);
                
                System.out.println("\nFriday - Whole Body:");
                d.Display(full);
            break;

            case 6:
                System.out.println("\nMonday - Chest and Core:");
                d.Display(chest);
                d.Display(core);

                System.out.println("\nTuesday - Back and Legs:");
                d.Display(back);
                d.Display(legs);

                System.out.println("\nWednesday - Core:");
                d.Display(core);

                System.out.println("\nThursday - Legs:");
                d.Display(legs);

                System.out.println("\nFriday - Chest and Core:");
                d.Display(chest);
                d.Display(core);

                System.out.println("\nSaturday - Back and Legs:");
                d.Display(back);
                d.Display(legs);
            break;

            case 7:
                System.out.println("\nMonday - Chest and Core:");
                d.Display(chest);
                d.Display(core);

                System.out.println("\nTuesday - Back and Legs:");
                d.Display(back);
                d.Display(legs);

                System.out.println("\nWednesday - Core:");
                d.Display(core);

                System.out.println("\nThursday - Legs:");
                d.Display(legs);

                System.out.println("\nFriday - Chest and Core:");
                d.Display(chest);
                d.Display(core);

                System.out.println("\nSaturday - Back and Legs:");
                d.Display(back);
                d.Display(legs);
                
                System.out.println("\nSunday - Whole Body:");
                d.Display(full);
            break;
        }
    }
    
    public void doWorkout(Display d) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many days do you want to workout? ");
        
        int days = sc.nextInt();
        sc.nextLine();
        setDays(days);
        
        if (getDays() == 0) {
            return;
        }
        
        System.out.println("Are you a beginner, intermediate, or advanced?");
        String difficulty = sc.nextLine();
        setDifficulty(difficulty);
        if (getDifficulty().equals("")) {
            return;
        }

         if (!d.ask()) {
            System.out.println("Alright, next time it is");
            return;
        }
        
        if (getDifficulty().equalsIgnoreCase("Beginner")) {
            beginnerCalisthenics(getDays(), d);
        } else if (getDifficulty().equalsIgnoreCase("Intermediate")) {
            intermediateCalisthenics(getDays(), d);
        } else if (getDifficulty().equalsIgnoreCase("Advanced")) {
            advancedCalisthenics(getDays(), d);
        }
    }
}

class Gym extends Workout implements Account { // 06 midterms inheritance
    private int days; // 05 midterms encapsulation
    private String difficulty;
    
    public int getDays() {
        return days;
    }
    
    public void setDays(int days) {
        if (days >= 1 && days <= 7) {
            this.days = days;
        } else {
            this.days = 0;
            System.out.println("Please enter a number of days between 1 and 7.");
            }
    }
    
    public String getDifficulty() {
        return difficulty;
    }
    
    public void setDifficulty(String difficulty) {
        if (difficulty.equalsIgnoreCase("Beginner") ||
            difficulty.equalsIgnoreCase("Intermediate") ||
            difficulty.equalsIgnoreCase("Advanced")) {
                this.difficulty = difficulty;
            } else {
                this.difficulty = "";
                System.out.println("Please type beginner, intermediate, or advanced.");
            }
    }
    
    private void beginnerGym(int days, Display d) {
        System.out.println("Sets per exercise: 2 - 3\nReps: 8 - 12\nWeight: 5lbs - 20lbs");
        print(days, d);
    }

    private void intermediateGym(int days, Display d) {
        System.out.println("Sets per exercise: 2 - 3\nReps: 8 - 12\nWeight: 25lbs - 45lbs");
        print(days, d);
    }

    private void advancedGym(int days, Display d) {
        System.out.println("Sets per exercise: 2 - 3\nReps: 8 - 12\nWeight: 50lbs and up");
        print(days, d);
    }

    private void print(int days, Display d) {
        String[] chest = {
            "Incline Press",
            "High-to-Low Cable Fly",
            "Flat Bench Press"
        };

        String[] back = {
            "Lat Pulldown",
            "Seated Cable Row",
            "Single-Arm Dumbbell Row",
            "Seated Underhand Grip Row"
        };

        String[] shoulder = {
            "Seated Dumbbell Overhead Press",
            "Bent-Over Dumbbell Reverse Fly",
            "Alternating Dumbbell Front Raise"
        };

        String[] tricep = {
            "Cable Rope",
            "V-Bar Pushdown"
        };

        String[] bicep = {
            "Incline Dumbbell Curl",
            "Preacher Curl (Machine, Cable, or Dumbbell)"
        };
        
        String[] leg = {
            "Barbell Back Squat",
            "Romanian Deadlift",
            "Seated Leg Curl",
            "Lying Leg Curl"
        };
        
        String[] core = {
            "Cable Crunch",
            "Hanging Leg Raise",
            "Dumbbell Side Bend"
        };

        switch(days) {
            case 1:
                System.out.println("\nMonday - Full Body Workout:");
                d.Display("Chest", chest);
                d.Display("Back", back);
                d.Display("Shoulder", shoulder);
                d.Display("Tricep", tricep);
                d.Display("Bicep", bicep);
                d.Display("Leg", leg);
                d.Display("Core", core);
                System.out.println("\nTuesday to Sunday: Rest");
            break;

            case 2:
                System.out.println("\nMonday - Chest:");
                d.Display(chest);

                System.out.println("\nTuesday - Back:");
                d.Display(back);

                System.out.println("\nWednesday to Sunday: Rest");
            break;

            case 3:
                System.out.println("\nMonday - Chest:");
                d.Display(chest);

                System.out.println("\nTuesday - Back:");
                d.Display(back);

                System.out.println("\nWednesday - Shoulder:");
                d.Display(shoulder);

                System.out.println("\nThursday to Sunday: Rest");
            break;

            case 4:
                System.out.println("\nMonday - Chest:");
                d.Display(chest);

                System.out.println("\nTuesday - Back:");
                d.Display(back);

                System.out.println("\nWednesday: Rest");
                
                System.out.println("\nThursday - Back and Bicep:");
                d.Display(back);
                d.Display("Bicep", bicep);

                System.out.println("\nFriday - Leg & Core:");
                d.Display("Leg", leg);
                d.Display("Core", core);

                System.out.println("\nSaturday and Sunday: Rest");
            break;

            case 5:
                System.out.println("\nMonday - Chest and Bicep:");
                d.Display(chest);
                d.Display("Bicep", bicep);

                System.out.println("\nTuesday - Back and Tricep:");
                d.Display(back);
                d.Display("Tricep", tricep);

                System.out.println("\nWednesday - Tricep & Core:");
                d.Display("Tricep", tricep);
                d.Display("Core", core);

                System.out.println("\nThursday - Chest & Shoulder:");
                d.Display("Chest", chest);
                d.Display("Shoulder", shoulder);

                System.out.println("\nFriday - Shoulder, Leg & Core:");
                d.Display("Shoulder", shoulder);
                d.Display("Leg", leg);
                d.Display("Core", core);

                System.out.println("\nSaturday and Sunday: Rest");
            break;

            case 6:
                System.out.println("\nMonday - Chest:");
                d.Display(chest);

                System.out.println("\nTuesday - Back:");
                d.Display(back);

                System.out.println("\nWednesday - Tricep & Core:");
                d.Display("Tricep", tricep);
                d.Display("Core", core);

                System.out.println("\nThursday - Shoulder:");
                d.Display(shoulder);

                System.out.println("\nFriday - Back, Leg & Core:");
                d.Display("Back", back);
                d.Display("Leg", leg);
                d.Display("Core", core);

                System.out.println("\nSaturday - Bicep, Leg & Core:");
                d.Display("Bicep", bicep);
                d.Display("Leg", leg);
                d.Display("Core", core);

                System.out.println("\nSunday: Rest");
            break;

            case 7:
                System.out.println("\nMonday - Chest:");
                d.Display(chest);

                System.out.println("\nTuesday - Back:");
                d.Display(back);

                System.out.println("\nWednesday - Tricep & Core:");
                d.Display("Tricep", tricep);
                d.Display("Core", core);

                System.out.println("\nThursday - Shoulder:");
                d.Display(shoulder);
                
                System.out.println("\nFriday - Back, Leg & Core:");
                d.Display("Back", back);
                d.Display("Leg", leg);
                d.Display("Core", core);

                System.out.println("\nSaturday - Bicep, Leg & Core:");
                d.Display("Bicep", bicep);
                d.Display("Leg", leg);
                d.Display("Core", core);

                System.out.println("\nSunday - Bicep, Leg & Core:");
                d.Display("Bicep", bicep);
                d.Display("Leg", leg);
                d.Display("Core", core);
            break;
        }
    }

    public void doWorkout(Display d) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many days do you want to workout? ");
        
        int days = sc.nextInt();
        sc.nextLine();
        setDays(days);
        
        if (getDays() == 0) {
            return;
        }
        
        System.out.println("Are you a beginner, intermediate, or advanced?");
        String difficulty = sc.nextLine();
        setDifficulty(difficulty);
        if (getDifficulty().equals("")) {
            return;
        }

        if (!d.ask()) {
            System.out.println("Alright, next time it is");
            return;
        }
        
        if (getDifficulty().equalsIgnoreCase("Beginner")) {
            beginnerGym(getDays(), d);
        } else if (getDifficulty().equalsIgnoreCase("Intermediate")) {
            intermediateGym(getDays(), d);
        } else if (getDifficulty().equalsIgnoreCase("Advanced")) {
            advancedGym(getDays(), d);
        }
    }
}

class Display { // 04 midterms constructor
    public boolean ask() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Do you want to view your workout plan?: ");
            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase("yes")) {
                return true;
            } else if (answer.equalsIgnoreCase("no")) {
                return false;
            } else {
                System.out.println("Please type yes or no.");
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

public class App implements Account {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
		Workout c = new Calisthenics();
		Workout g = new Gym();
        Display d = new Display();
		
		Account.username();

        System.out.println("What workout do you want to do?");
		System.out.print("Calisthenics or Gym? ");
		
		String choice = sc.nextLine();
		
		if (choice.equalsIgnoreCase("Calisthenics")) {
		    c.doWorkout(d);
		} else if (choice.equalsIgnoreCase("Gym")) {
		    g.doWorkout(d);
		}

        // * Hello good day po student sorry for being a burden as a teacher i really
        // want all of you to be good if not good knowledgable in programming so i decided
        // to make this to challange you to be better, im very much sorry for this i hope one day 
        // you all understand that im doing this to prepare you for the future <3   *//
    }
}