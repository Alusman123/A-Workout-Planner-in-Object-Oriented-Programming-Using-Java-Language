import java.util.*;

class Calisthenics extends Workout {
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

                System.out.println("\n7 days of rest before next workout");
            break;

            case 2:
                System.out.println("\nMonday - Chest and Core:");
                d.Display(chest);
                d.Display(core);

                System.out.println("\nTuesday - Back and Legs:");
                d.Display(back);
                d.Display(legs);

                System.out.println("\nWednesday - Sunday: Rest");
            break;

            case 3:
                System.out.println("\nMonday - Chest and Core:");
                d.Display(chest);
                d.Display(core);

                System.out.println("\nTuesday: Rest");

                System.out.println("\nWednesday - Back:");
                d.Display(back);

                System.out.println("\nThursday: Rest");

                System.out.println("\nFriday - Legs:");
                d.Display(legs);

                System.out.println("\nSaturday to Sunday: Rest");
            break;

            case 4:
                System.out.println("\nMonday - Chest:");
                d.Display(chest);

                System.out.println("\nTuesday - Core:");
                d.Display(core);

                System.out.println("\nWednesday: Rest");

                System.out.println("\nThursday: Rest");

                System.out.println("\nFriday - Back:");
                d.Display(back);

                System.out.println("\nSaturday - Legs:");
                d.Display(legs);

                System.out.println("\nSunday: Rest");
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

                System.out.println("\nSaturday - Sunday: Rest");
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

                System.out.println("\nSunday: Rest");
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
            System.out.println("Maybe next time");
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