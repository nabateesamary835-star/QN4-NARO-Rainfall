// Author: Immy
import java.util.Random;

public class RainfallAnalyzer {

    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("  Immy — NARO Rainfall Analysis");
        System.out.println("==============================================================\n");

        // (a) For loop vs While loop demonstration
        System.out.println(">>> Part (a): For Loop vs While Loop ---\n");

        // For loop — record daily rainfall for 30 days
        System.out.println(">>> Using a FOR loop to generate 30-day readings:");
        int[] rainfallFor = new int[30];
        Random rand = new Random();
        for (int day = 0; day < 30; day++) {
            rainfallFor[day] = rand.nextInt(61); // 0 to 60 mm
        }
        System.out.println("   Generated " + rainfallFor.length + " readings with for loop.\n");

        // While loop — same task
        System.out.println(">>> Using a WHILE loop to generate 30-day readings:");
        int[] rainfallWhile = new int[30];
        int day = 0;
        while (day < 30) {
            rainfallWhile[day] = rand.nextInt(61);
            day++;
        }
        System.out.println("   Generated " + rainfallWhile.length + " readings with while loop.\n");

        // Key difference
        System.out.println(">>> Key Difference:");
        System.out.println("   FOR loop: Best when the number of iterations is known (fixed count).");
        System.out.println("   WHILE loop: Best when the termination condition depends on a runtime value.\n");

        // (b) Arrays discussion
        System.out.println(">>> Part (b): Single-Dimensional vs Multi-Dimensional Arrays ---\n");
        System.out.println(">>> Single-dimensional array: int[] dailyRainfall = new int[30];");
        System.out.println("   Stores 30 daily readings for one sensor in one month.\n");
        System.out.println(">>> Multi-dimensional array: int[][] monthlyRainfall = new int[12][30];");
        System.out.println("   Rows = months (0-11), Columns = days (0-29).");
        System.out.println("   Useful when tracking rainfall across multiple months or multiple sensors.\n");

        // (c) Analyze the given code
        System.out.println(">>> Part (c): Analyze the Given Code ---\n");
        System.out.println(">>> Code:");
        System.out.println("   int[] r = {12, 5, 20, 8, 15};");
        System.out.println("   int t = 0;");
        System.out.println("   for (int i = 0; i < r.length; i++) {");
        System.out.println("       if (r[i] > 10) t += r[i];");
        System.out.println("   }");
        System.out.println("   System.out.println(t);\n");

        // Actually run it
        int[] r = {12, 5, 20, 8, 15};
        int t = 0;
        for (int i = 0; i < r.length; i++) {
            if (r[i] > 10) t += r[i];
        }
        System.out.println(">>> Step-by-step trace:");
        System.out.println("   r[0]=12 > 10 => t = 0 + 12 = 12");
        System.out.println("   r[1]=5  <= 10 => skip");
        System.out.println("   r[2]=20 > 10 => t = 12 + 20 = 32");
        System.out.println("   r[3]=8  <= 10 => skip");
        System.out.println("   r[4]=15 > 10 => t = 32 + 15 = 47\n");
        System.out.println(">>> Output: " + t + "\n");

        // (d) Full rainfall analysis program
        System.out.println(">>> Part (d): 30-Day Rainfall Analysis ---\n");

        // (i) Generate 30 random readings between 0 and 60 mm
        int[] days = new int[30];
        for (int i = 0; i < 30; i++) {
            days[i] = rand.nextInt(61); // 0 to 60 mm
        }

        // Display daily readings
        System.out.println(">>> Daily Rainfall Readings (mm):");
        for (int i = 0; i < 30; i++) {
            System.out.printf("   Day %2d: %3d mm%n", (i + 1), days[i]);
        }
        System.out.println();

        // (ii) Compute total and average
        int total = 0;
        for (int measurement : days) {
            total += measurement;
        }
        double average = total / 30.0;

        System.out.println(">>> Total Monthly Rainfall : " + total + " mm");
        System.out.printf(">>> Average Daily Rainfall : %.2f mm%n%n", average);

        // (iii) Count wet days (rainfall > 30 mm)
        int wetDays = 0;
        for (int measurement : days) {
            if (measurement > 30) {
                wetDays++;
            }
        }
        System.out.println(">>> Wet Days (> 30 mm)    : " + wetDays + " days\n");

        // (iv) Classify the month
        String classification;
        if (total <= 300) {
            classification = "DRY";
        } else if (total <= 600) {
            classification = "NORMAL";
        } else {
            classification = "FLOOD-RISK";
        }

        System.out.println(">>> Month Classification  : " + classification);
        System.out.println("   (Dry: total <= 300 | Normal: 300-600 | Flood-risk: >= 600)");
        System.out.println("\n==============================================================");
        System.out.println("  End of NARO Rainfall Analysis");
        System.out.println("==============================================================");
    }
}
