import java.util.*;

interface Time { // 08 pre-finals interface
    public void TimeSetter();
}


abstract class Workout {// 07 pre-finals abstract
    public abstract void doWorkout();
}

class Calisthenics extends Workout implements Time { // 06 midterms inheritance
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
            return;
            }
    }
    
    private void beginnerCalisthenics(int days) {
        switch(days) {
            case 1:
                System.out.println("Full Body:");
                System.out.println("Push ups - 3x5");
                System.out.println("Chair dips - 3x5");
                System.out.println("Squats - 3x8");
                System.out.println("Lunges - 3x4 each side");
                System.out.println("Dead Hang - 3x15 seconds");
                System.out.println("Negative pull ups - 3x3");
                System.out.println("Scapula pull ups - 3x3");
                System.out.println("Crunches - 3x8");
                System.out.println("Mountain climbers - 3x10");
            break;
            
            case 2:
                System.out.println("Monday - Chest and Core:");
                System.out.println("Push ups - 3x5");
                System.out.println("Chair dips - 3x5");
                System.out.println("Crunches - 3x8");
                System.out.println("Mountain climbers - 3x10");
                System.out.println("\nTuesday - Back and Legs:");
                System.out.println("Dead Hang - 3x15 seconds");
                System.out.println("Negative pull ups - 3x3");
                System.out.println("Scapula pull ups - 3x3");
                System.out.println("Squats - 3x8");
                System.out.println("Lunges - 3x4 each side");
            break;
            
            case 3:
                System.out.println("Monday - Chest and Core:");
                System.out.println("Push ups - 3x5");
                System.out.println("Chair dips - 3x5");
                System.out.println("Crunches - 3x8");
                System.out.println("Mountain climbers - 3x10");
                System.out.println("\nWednesday - Back:");
                System.out.println("Dead Hang - 3x15 seconds");
                System.out.println("Negative pull ups - 3x3");
                System.out.println("Scapula pull ups - 3x3");
                System.out.println("\nFriday - Legs:");
                System.out.println("Squats - 3x8");
                System.out.println("Lunges - 3x4 each side");
            break;
            
            case 4:
                System.out.println("Monday - Chest:");
                System.out.println("Push ups - 3x5");
                System.out.println("Chair dips - 3x5");
                System.out.println("\nTuesday - Core:");
                System.out.println("Crunches - 3x8");
                System.out.println("Mountain climbers - 3x10");
                System.out.println("\nFriday - Back:");
                System.out.println("Dead Hang - 3x15 seconds");
                System.out.println("Negative pull ups - 3x3");
                System.out.println("Scapula pull ups - 3x3");
                System.out.println("\nSaturday - Legs:");
                System.out.println("Squats - 3x8");
                System.out.println("Lunges - 3x4 each side");
            break;

            case 5:
                System.out.println("Monday - Chest:");
                System.out.println("Push ups - 3x5");
                System.out.println("Chair dips - 3x5");
                System.out.println("\nTuesday - Core:");
                System.out.println("Crunches - 3x8");
                System.out.println("Mountain climbers - 3x10");
                System.out.println("\nWednesday - Back:");
                System.out.println("Dead Hang - 3x15 seconds");
                System.out.println("Negative pull ups - 3x3");
                System.out.println("Scapula pull ups - 3x3");
                System.out.println("\nThursday - Legs:");
                System.out.println("Squats - 3x8");
                System.out.println("Lunges - 3x4 each side");
                System.out.println("\nFriday - Whole Body (2 Sets):");
                System.out.println("Push ups - 2x5");
                System.out.println("Chair dips - 2x5");
                System.out.println("Crunches - 2x8");
                System.out.println("Mountain climbers - 2x10");
                System.out.println("Dead Hang - 2x15 seconds");
                System.out.println("Negative pull ups - 2x3");
                System.out.println("Scapula pull ups - 2x3");
                System.out.println("Squats - 2x8");
                System.out.println("Lunges - 2x4 each side");
            break;

            case 6:
                System.out.println("Monday - Chest and Core:");
                System.out.println("Push ups - 3x5");
                System.out.println("Chair dips - 3x5");
                System.out.println("Crunches - 3x8");
                System.out.println("Mountain climbers - 3x10");
                System.out.println("\nTuesday - Back and Legs:");
                System.out.println("Dead Hang - 3x15 seconds");
                System.out.println("Negative pull ups - 3x3");
                System.out.println("Scapula pull ups - 3x3");
                System.out.println("Squats - 3x8");
                System.out.println("Lunges - 3x4 each side");
                System.out.println("\nWednesday - Core:");
                System.out.println("Crunches - 3x8");
                System.out.println("Mountain climbers - 3x10");
                System.out.println("\nThursday - Legs:");
                System.out.println("Squats - 3x8");
                System.out.println("Lunges - 3x4 each side");
                System.out.println("\nFriday - Chest and Core:");
                System.out.println("Push ups - 3x5");
                System.out.println("Chair dips - 3x5");
                System.out.println("Crunches - 3x8");
                System.out.println("Mountain climbers - 3x10");
                System.out.println("\nSaturday - Back and Legs:");
                System.out.println("Dead Hang - 3x15 seconds");
                System.out.println("Negative pull ups - 3x3");
                System.out.println("Scapula pull ups - 3x3");
                System.out.println("Squats - 3x8");
                System.out.println("Lunges - 3x4 each side");
            break;

            case 7:
                beginnerCalisthenics(6);
                System.out.println("\nSunday - Whole Body (2 Sets):");
                System.out.println("Push ups - 2x5");
                System.out.println("Chair dips - 2x5");
                System.out.println("Crunches - 2x8");
                System.out.println("Mountain climbers - 2x10");
                System.out.println("Dead Hang - 2x15 seconds");
                System.out.println("Negative pull ups - 2x3");
                System.out.println("Scapula pull ups - 2x3");
                System.out.println("Squats - 2x8");
                System.out.println("Lunges - 2x4 each side");
            break;
        }
    }

    private void intermediateCalisthenics(int days) {
        switch(days) {
            case 1:
                System.out.println("Full Body:");
                System.out.println("Push ups - 3x10-15");
                System.out.println("Dips - 3x5-10");
                System.out.println("Squats - 3x15-25");
                System.out.println("Lunges - 3x10-15 each side");
                System.out.println("Assisted pistol squats - 3x10 each side");
                System.out.println("Dead hang - 3x40 seconds");
                System.out.println("Scapula pull ups - 3x10");
                System.out.println("Pull ups - 3x5");
                System.out.println("Crunches - 3x15-20");
                System.out.println("Bicycle crunches - 3x20-40");
                System.out.println("Hollow body hold - 3x10-20 seconds");
            break;
            
            case 2:
                System.out.println("Monday - Chest and Core:");
                System.out.println("Push ups - 3x10-15");
                System.out.println("Dips - 3x5-10");
                System.out.println("Crunches - 3x15-20");
                System.out.println("Bicycle crunches - 3x20-40");
                System.out.println("Hollow body hold - 3x10-20 seconds");
                System.out.println("\nTuesday - Back and Legs:");
                System.out.println("Dead hang - 3x40 seconds");
                System.out.println("Scapula pull ups - 3x10");
                System.out.println("Pull ups - 3x5");
                System.out.println("Squats - 3x15-25");
                System.out.println("Lunges - 3x10-15 each side");
                System.out.println("Assisted pistol squats - 3x10 each side");
            break;
            
            case 3:
                System.out.println("Monday - Chest and Core:");
                System.out.println("Push ups - 3x10-15");
                System.out.println("Dips - 3x5-10");
                System.out.println("Crunches - 3x15-20");
                System.out.println("Bicycle crunches - 3x20-40");
                System.out.println("Hollow body hold - 3x10-20 seconds");
                System.out.println("\nWednesday - Back:");
                System.out.println("Dead hang - 3x40 seconds");
                System.out.println("Scapula pull ups - 3x10");
                System.out.println("Pull ups - 3x5");
                System.out.println("\nFriday - Legs:");
                System.out.println("Squats - 3x15-25");
                System.out.println("Lunges - 3x10-15 each side");
                System.out.println("Assisted pistol squats - 3x10 each side");
            break;
            
            case 4:
                System.out.println("Monday - Chest:");
                System.out.println("Push ups - 3x10-15");
                System.out.println("Dips - 3x5-10");
                System.out.println("\nTuesday - Core:");
                System.out.println("Crunches - 3x15-20");
                System.out.println("Bicycle crunches - 3x20-40");
                System.out.println("Hollow body hold - 3x10-20 seconds");
                System.out.println("\nFriday - Back:");
                System.out.println("Dead hang - 3x40 seconds");
                System.out.println("Scapula pull ups - 3x10");
                System.out.println("Pull ups - 3x5");
                System.out.println("\nSaturday - Legs:");
                System.out.println("Squats - 3x15-25");
                System.out.println("Lunges - 3x10-15 each side");
                System.out.println("Assisted pistol squats - 3x10 each side");
            break;

            case 5:
                System.out.println("Monday - Chest:");
                System.out.println("Push ups - 3x10-15");
                System.out.println("Dips - 3x5-10");
                System.out.println("\nTuesday - Core:");
                System.out.println("Crunches - 3x15-20");
                System.out.println("Bicycle crunches - 3x20-40");
                System.out.println("Hollow body hold - 3x10-20 seconds");
                System.out.println("\nWednesday - Back:");
                System.out.println("Dead hang - 3x40 seconds");
                System.out.println("Scapula pull ups - 3x10");
                System.out.println("Pull ups - 3x5");
                System.out.println("\nThursday - Legs:");
                System.out.println("Squats - 3x15-25");
                System.out.println("Lunges - 3x10-15 each side");
                System.out.println("Assisted pistol squats - 3x10 each side");
                System.out.println("\nFriday - Whole Body (2 Sets):");
                System.out.println("Push ups - 2x10-15");
                System.out.println("Dips - 2x5-10");
                System.out.println("Crunches - 2x15-20");
                System.out.println("Bicycle crunches - 2x20-40");
                System.out.println("Hollow body hold - 2x10-20 seconds");
                System.out.println("Dead hang - 2x40 seconds");
                System.out.println("Scapula pull ups - 2x10");
                System.out.println("Pull ups - 2x5");
                System.out.println("Squats - 2x15-25");
                System.out.println("Lunges - 2x10-15 each side");
                System.out.println("Assisted pistol squats - 2x10 each side");
            break;

            case 6:
                System.out.println("Monday - Chest and Core:");
                System.out.println("Push ups - 3x10-15");
                System.out.println("Dips - 3x5-10");
                System.out.println("Crunches - 3x15-20");
                System.out.println("Bicycle crunches - 3x20-40");
                System.out.println("Hollow body hold - 3x10-20 seconds");
                System.out.println("\nTuesday - Back and Legs:");
                System.out.println("Dead hang - 3x40 seconds");
                System.out.println("Scapula pull ups - 3x10");
                System.out.println("Pull ups - 3x5");
                System.out.println("Squats - 3x15-25");
                System.out.println("Lunges - 3x10-15 each side");
                System.out.println("Assisted pistol squats - 3x10 each side");
                System.out.println("\nWednesday - Core:");
                System.out.println("Crunches - 3x15-20");
                System.out.println("Bicycle crunches - 3x20-40");
                System.out.println("Hollow body hold - 3x10-20 seconds");
                System.out.println("\nThursday - Legs:");
                System.out.println("Squats - 3x15-25");
                System.out.println("Lunges - 3x10-15 each side");
                System.out.println("Assisted pistol squats - 3x10 each side");
                System.out.println("\nFriday - Chest and Core:");
                System.out.println("Push ups - 3x10-15");
                System.out.println("Dips - 3x5-10");
                System.out.println("Crunches - 3x15-20");
                System.out.println("Bicycle crunches - 3x20-40");
                System.out.println("Hollow body hold - 3x10-20 seconds");
                System.out.println("\nSaturday - Back and Legs:");
                System.out.println("Dead hang - 3x40 seconds");
                System.out.println("Scapula pull ups - 3x10");
                System.out.println("Pull ups - 3x5");
                System.out.println("Squats - 3x15-25");
                System.out.println("Lunges - 3x10-15 each side");
                System.out.println("Assisted pistol squats - 3x10 each side");
            break;

            case 7:
                intermediateCalisthenics(6);
                System.out.println("\nSunday - Whole Body (2 Sets):");
                System.out.println("Push ups - 2x10-15");
                System.out.println("Dips - 2x5-10");
                System.out.println("Crunches - 2x15-20");
                System.out.println("Bicycle crunches - 2x20-40");
                System.out.println("Hollow body hold - 2x10-20 seconds");
                System.out.println("Dead hang - 2x40 seconds");
                System.out.println("Scapula pull ups - 2x10");
                System.out.println("Pull ups - 2x5");
                System.out.println("Squats - 2x15-25");
                System.out.println("Lunges - 2x10-15 each side");
                System.out.println("Assisted pistol squats - 2x10 each side");
            break;
        }
    }

    private void advancedCalisthenics(int days) {
        switch(days) {
            case 1:
                System.out.println("Full Body:");
                System.out.println("Push ups - 3x30-50");
                System.out.println("Pike push ups - 3x10-20");
                System.out.println("Dips - 3x20");
                System.out.println("Squats - 3x40");
                System.out.println("Assisted pistol squats - 3x15 each side");
                System.out.println("Pistol squats - 3x5 each side");
                System.out.println("Dead hang - 3x1 minute");
                System.out.println("Scapula pull ups - 3x20");
                System.out.println("Pull ups - 3x10-20");
                System.out.println("Hollow body hold - 3x40 seconds");
                System.out.println("Bicycle crunches - 3x50");
                System.out.println("Laying leg raises - 3x20");
            break;
            
            case 2:
                System.out.println("Monday - Chest/Shoulders and Core:");
                System.out.println("Push ups - 3x30-50");
                System.out.println("Pike push ups - 3x10-20");
                System.out.println("Dips - 3x20");
                System.out.println("Hollow body hold - 3x40 seconds");
                System.out.println("Bicycle crunches - 3x50");
                System.out.println("Laying leg raises - 3x20");
                System.out.println("\nTuesday - Back and Legs:");
                System.out.println("Dead hang - 3x1 minute");
                System.out.println("Scapula pull ups - 3x20");
                System.out.println("Pull ups - 3x10-20");
                System.out.println("Squats - 3x40");
                System.out.println("Assisted pistol squats - 3x15 each side");
                System.out.println("Pistol squats - 3x5 each side");
            break;
            
            case 3:
                System.out.println("Monday - Chest/Shoulders and Core:");
                System.out.println("Push ups - 3x30-50");
                System.out.println("Pike push ups - 3x10-20");
                System.out.println("Dips - 3x20");
                System.out.println("Hollow body hold - 3x40 seconds");
                System.out.println("Bicycle crunches - 3x50");
                System.out.println("Laying leg raises - 3x20");
                System.out.println("\nWednesday - Back:");
                System.out.println("Dead hang - 3x1 minute");
                System.out.println("Scapula pull ups - 3x20");
                System.out.println("Pull ups - 3x10-20");
                System.out.println("\nFriday - Legs:");
                System.out.println("Squats - 3x40");
                System.out.println("Assisted pistol squats - 3x15 each side");
                System.out.println("Pistol squats - 3x5 each side");
            break;
            
            case 4:
                System.out.println("Monday - Chest/Shoulders:");
                System.out.println("Push ups - 3x30-50");
                System.out.println("Pike push ups - 3x10-20");
                System.out.println("Dips - 3x20");
                System.out.println("\nTuesday - Core:");
                System.out.println("Hollow body hold - 3x40 seconds");
                System.out.println("Bicycle crunches - 3x50");
                System.out.println("Laying leg raises - 3x20");
                System.out.println("\nFriday - Back:");
                System.out.println("Dead hang - 3x1 minute");
                System.out.println("Scapula pull ups - 3x20");
                System.out.println("Pull ups - 3x10-20");
                System.out.println("\nSaturday - Legs:");
                System.out.println("Squats - 3x40");
                System.out.println("Assisted pistol squats - 3x15 each side");
                System.out.println("Pistol squats - 3x5 each side");
            break;

            case 5:
                System.out.println("Monday - Chest/Shoulders:");
                System.out.println("Push ups - 3x30-50");
                System.out.println("Pike push ups - 3x10-20");
                System.out.println("Dips - 3x20");
                System.out.println("\nTuesday - Core:");
                System.out.println("Hollow body hold - 3x40 seconds");
                System.out.println("Bicycle crunches - 3x50");
                System.out.println("Laying leg raises - 3x20");
                System.out.println("\nWednesday - Back:");
                System.out.println("Dead hang - 3x1 minute");
                System.out.println("Scapula pull ups - 3x20");
                System.out.println("Pull ups - 3x10-20");
                System.out.println("\nThursday - Legs:");
                System.out.println("Squats - 3x40");
                System.out.println("Assisted pistol squats - 3x15 each side");
                System.out.println("Pistol squats - 3x5 each side");
                System.out.println("\nFriday - Whole Body (2 Sets):");
                System.out.println("Push ups - 2x30-50");
                System.out.println("Pike push ups - 2x10-20");
                System.out.println("Dips - 2x20");
                System.out.println("Hollow body hold - 2x40 seconds");
                System.out.println("Bicycle crunches - 2x50");
                System.out.println("Laying leg raises - 2x20");
                System.out.println("Dead hang - 2x1 minute");
                System.out.println("Scapula pull ups - 2x20");
                System.out.println("Pull ups - 2x10-20");
                System.out.println("Squats - 2x40");
                System.out.println("Assisted pistol squats - 2x15 each side");
                System.out.println("Pistol squats - 2x5 each side");
            break;

            case 6:
                System.out.println("Monday - Chest/Shoulders and Core:");
                System.out.println("Push ups - 3x30-50");
                System.out.println("Pike push ups - 3x10-20");
                System.out.println("Dips - 3x20");
                System.out.println("Hollow body hold - 3x40 seconds");
                System.out.println("Bicycle crunches - 3x50");
                System.out.println("Laying leg raises - 3x20");
                System.out.println("\nTuesday - Back and Legs:");
                System.out.println("Dead hang - 3x1 minute");
                System.out.println("Scapula pull ups - 3x20");
                System.out.println("Pull ups - 3x10-20");
                System.out.println("Squats - 3x40");
                System.out.println("Assisted pistol squats - 3x15 each side");
                System.out.println("Pistol squats - 3x5 each side");
                System.out.println("\nWednesday - Core:");
                System.out.println("Hollow body hold - 3x40 seconds");
                System.out.println("Bicycle crunches - 3x50");
                System.out.println("Laying leg raises - 3x20");
                System.out.println("\nThursday - Legs:");
                System.out.println("Squats - 3x40");
                System.out.println("Assisted pistol squats - 3x15 each side");
                System.out.println("Pistol squats - 3x5 each side");
                System.out.println("\nFriday - Chest/Shoulders and Core:");
                System.out.println("Push ups - 3x30-50");
                System.out.println("Pike push ups - 3x10-20");
                System.out.println("Dips - 3x20");
                System.out.println("Hollow body hold - 3x40 seconds");
                System.out.println("Bicycle crunches - 3x50");
                System.out.println("Laying leg raises - 3x20");
                System.out.println("\nSaturday - Back and Legs:");
                System.out.println("Dead hang - 3x1 minute");
                System.out.println("Scapula pull ups - 3x20");
                System.out.println("Pull ups - 3x10-20");
                System.out.println("Squats - 3x40");
                System.out.println("Assisted pistol squats - 3x15 each side");
                System.out.println("Pistol squats - 3x5 each side");
            break;

            case 7:
                advancedCalisthenics(6);
                System.out.println("\nSunday - Whole Body (2 Sets):");
                System.out.println("Push ups - 2x30-50");
                System.out.println("Pike push ups - 2x10-20");
                System.out.println("Dips - 2x20");
                System.out.println("Hollow body hold - 2x40 seconds");
                System.out.println("Bicycle crunches - 2x50");
                System.out.println("Laying leg raises - 2x20");
                System.out.println("Dead hang - 2x1 minute");
                System.out.println("Scapula pull ups - 2x20");
                System.out.println("Pull ups - 2x10-20");
                System.out.println("Squats - 2x40");
                System.out.println("Assisted pistol squats - 2x15 each side");
                System.out.println("Pistol squats - 2x5 each side");
            break;
        }
    }
    
    public void doWorkout() {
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
        
        if (getDifficulty().equalsIgnoreCase("Beginner")) {
            beginnerCalisthenics(getDays());
        } else if (getDifficulty().equalsIgnoreCase("Intermediate")) {
            intermediateCalisthenics(getDays());
        } else if (getDifficulty().equalsIgnoreCase("Advanced")) {
            advancedCalisthenics(getDays());
        }
    }
    @Override
    public void TimeSetter() {
        
    }
}

class Gym extends Workout implements Time { // 06 midterms inheritance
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
            return;
            }
    }
    
    private void beginnerGym(int days) {
        System.out.println("Sets per exercise: 2 - 3\n Reps: 8 - 12\n Weight: 5lbs - 20lbs");
        
        switch(days) {
            case 1:
                System.out.println("Monday - Full Body Workout:");
                System.out.println("Chest: Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise");
                System.out.println("Tuesday to Sunday: Rest");
            break;
            
            case 2:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Wednesday to Sunday: Rest");
            break;
            
            case 3:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("Thursday to Sunday: Rest");
            break;
            
            case 4:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday: Rest");
                System.out.println("\nThursday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("\nFriday & Saturday - Leg & Core:");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nSunday: Rest");
            break;

            case 5:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Chest & Shoulder:");
                System.out.println("Chest: Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("Shoulder: Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday & Saturday - Shoulder, Leg & Core:");
                System.out.println("Shoulder: Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday: Rest");
            break;

            case 6:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday - Back, Leg & Core:");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSaturday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday: Rest");
            break;

            case 7:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday - Back, Leg & Core:");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSaturday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
            break;
        }
    }

    private void intermediateGym(int days) {
        System.out.println("Sets per exercise: 2 - 3\n Reps: 8 - 12\n Weight: 25lbs - 45lbs");
        
        switch(days) {
            case 1:
                System.out.println("Monday - Full Body Workout:");
                System.out.println("Chest: Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise");
                System.out.println("Tuesday to Sunday: Rest");
            break;
            
            case 2:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Wednesday to Sunday: Rest");
            break;
            
            case 3:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("Thursday to Sunday: Rest");
            break;
            
            case 4:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday: Rest");
                System.out.println("\nThursday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("\nFriday & Saturday - Leg & Core:");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nSunday: Rest");
            break;

            case 5:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Chest & Shoulder:");
                System.out.println("Chest: Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("Shoulder: Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday & Saturday - Shoulder, Leg & Core:");
                System.out.println("Shoulder: Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday: Rest");
            break;

            case 6:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday - Back, Leg & Core:");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSaturday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday: Rest");
            break;

            case 7:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday - Back, Leg & Core:");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSaturday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
            break;
        }
    }

    private void advancedGym(int days) {
        System.out.println("Sets per exercise: 2 - 3\n Reps: 8 - 12\n Weight: 50+");
        
        switch(days) {
            case 1:
                System.out.println("Monday - Full Body Workout:");
                System.out.println("Chest: Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise");
                System.out.println("Tuesday to Sunday: Rest");
            break;
            
            case 2:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Wednesday to Sunday: Rest");
            break;
            
            case 3:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("Thursday to Sunday: Rest");
            break;
            
            case 4:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday: Rest");
                System.out.println("\nThursday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("\nFriday & Saturday - Leg & Core:");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nSunday: Rest");
            break;

            case 5:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Chest & Shoulder:");
                System.out.println("Chest: Incline Press, High-to-Low Fly/Crossover, Flat Bench Press");
                System.out.println("Shoulder: Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday & Saturday - Shoulder, Leg & Core:");
                System.out.println("Shoulder: Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday: Rest");
            break;

            case 6:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday - Back, Leg & Core:");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSaturday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday: Rest");
            break;

            case 7:
                System.out.println("Monday - Chest:");
                System.out.println("Incline Press, High-to-Low Cable Fly, Flat Bench Press");
                System.out.println("\nTuesday - Back:");
                System.out.println("Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("\nWednesday - Tricep & Core:");
                System.out.println("Tricep: Cable Rope, V-Bar Pushdown");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("\nThursday - Shoulder:");
                System.out.println("Seated Dumbbell Overhead Press, Bent-Over Dumbbell Reverse Fly, Alternating Dumbbell Front Raise");
                System.out.println("\nFriday - Back, Leg & Core:");
                System.out.println("Back: Lat Pulldown, Seated Cable Row, Single-Arm Dumbbell Row, Seated Underhand Grip Row");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSaturday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
                System.out.println("\nSunday - Bicep, Leg & Core:");
                System.out.println("Bicep: Incline Dumbbell Curl, Preacher Curl (Machine, Cable, or Dumbbell)");
                System.out.println("Leg: Barbell Back Squat, Romanian Deadlift, Seated Leg Curl, Lying Leg Curl");
                System.out.println("Core: Cable Crunch, Hanging Leg Raise, Dumbbell Side Bend");
                System.out.println("Treadmill");
        
            break;
        }
    }
    
    public void doWorkout() {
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
        
        if (getDifficulty().equalsIgnoreCase("Beginner")) {
            beginnerGym(getDays());
        } else if (getDifficulty().equalsIgnoreCase("Intermediate")) {
            intermediateGym(getDays());
        } else if (getDifficulty().equalsIgnoreCase("Advanced")) {
            advancedGym(getDays());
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
