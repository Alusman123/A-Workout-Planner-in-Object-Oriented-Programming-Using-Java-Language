import java.util.*;

class Gym extends Workout {
    private int days;
    private String difficulty;
    
    public int getDays() {
        return days;
    }
    
    public void setDays(int days) {
        if (days >= 1 && days <= 7) {
            this.days = days;
        } else {
            this.days = 0;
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

    @Override
    public void doWorkout(Display d) {
        Scanner sc = new Scanner(System.in);
        
        for (;;) {
        System.out.print("How many days do you want to workout? ");
        
        try {
            int days = sc.nextInt();
            sc.nextLine();
            setDays(days);
            
            if (getDays() != 0) {
                break;
                }
            } catch (InputMismatchException e){
                sc.nextLine(); 
            }
        }
        
        for(;;) {
        System.out.print("Are you a beginner, intermediate, or advanced? ");
        try {
            String difficulty = sc.nextLine();
            setDifficulty(difficulty);
            if (!getDifficulty().equals("")) {
                break;
                }
            } catch (InputMismatchException e) {
                sc.nextLine();
            }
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