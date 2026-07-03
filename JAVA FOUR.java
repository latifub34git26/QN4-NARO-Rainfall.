import java.util.Random;

public class Narorainfall {
    public static void main(String[] args) {
        // (i) Setup data storage and random number generator
        double[] dailyRainfall = new double[30];
        Random rand = new Random();
        
        System.out.println("=== NARO IoT Sensor Live Feed (Namulonge Farm) ===");
        System.out.printf("%-10s %-20s%n", "Day", "Rainfall Reading (mm)");
        System.out.println("----------------------------------------------");

        int wetDaysCount = 0;
        double totalRainfall = 0;

        // Populate array with random data and process indices concurrently
        for (int i = 0; i < dailyRainfall.length; i++) {
            // Generates a random float value between 0.0 and 60.0 mm
            dailyRainfall[i] = rand.nextDouble() * 60.0;
            int dayNumber = i + 1;
            
            System.out.printf("Day %-7d %-20.2f%n", dayNumber, dailyRainfall[i]);

            // Accumulate metrics
            totalRainfall += dailyRainfall[i];

            // (iii) Evaluate wet days constraint (strictly greater than 30 mm)
            if (dailyRainfall[i] > 30.0) {
                wetDaysCount++;
            }
        }

        // (ii) Calculate mathematical aggregates
        double averageRainfall = totalRainfall / dailyRainfall.length;

        System.out.println("----------------------------------------------");
        System.out.printf("Total Monthly Rainfall:   %.2f mm%n", totalRainfall);
        System.out.printf("Average Daily Rainfall: %.2f mm%n", averageRainfall);
        System.out.println("Number of 'Wet Days':     " + wetDaysCount + " day(s)");

        // (iv) Categorize seasonal threat profile via if-else-if architecture
        System.out.print("Seasonal Classification:  ");
        if (totalRainfall <= 300.0) {
            System.out.println("DRY SELECTION WARNING (Drought Mitigation Suggested)");
        } else if (totalRainfall < 600.0) {
            System.out.println("NORMAL (Optimal Growth Parameters)");
        } else { // totalRainfall >= 600.0 mm
            System.out.println("FLOOD-RISK DANGER ALERT (Enact Drainage Control)");
        }
        System.out.println("==============================================");
    }
}