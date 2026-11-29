import java.util.ArrayList;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;



public class WeeklyArtTracker {
    


    private static double weekDrawingHrs = 0;
    //private double dayDrawingHrs;
    private ArrayList<String> weeklyMaterials = new ArrayList<String>();
    private double[] dayDrawingHrs;
    private LocalDate date = LocalDate.now();
    private DayOfWeek dow = date.getDayOfWeek();
   


    public WeeklyArtTracker() {
        this.dayDrawingHrs = new double[7];

        if (dow.equals(DayOfWeek.SUNDAY)) {
            weekDrawingHrs = 0;
            weeklyMaterials.clear();

        }


    }


    /**
    * Takes in the current day's hours spent drawing, and 
    * returns true if hours are valid and dayDrawingHrs and 
    * weekDrawingHrs are updated. Otherwise returns false and
    * no variables are changed.
    */
    public boolean updateDayHours(double hours) {

        int index = (dow.getValue() - 1);
        if (hours >= 0 && hours <= 24) {
            if ((dayDrawingHrs[index] + hours) <= 24) {
                dayDrawingHrs[index] += hours;
                weekDrawingHrs += hours;
                return true;
            }
        }

        return false;
    }

    /**
     * @return today's date
     */
    public LocalDate today() {
        return date;
    }

    /**
     * Returns the current day's drawing hours.
     */
    public double getDayHours() {
        int index = dow.getValue() - 1;
        return dayDrawingHrs[index];
    }

    /**
     * Returns the current week's drawing hours
     */
    public double getWeekHours() {
        return weekDrawingHrs;
    }

    /** 
     * Return the current materials used
     */
    public ArrayList<String> getMaterials() {
        return weeklyMaterials;
    }

    /**
     * Adds the new used material to this week's metrials' list, if
     * the material wasn't already used, and return true. Returns false 
     * otherwise.
     */
    public boolean updateMaterials(String material) {
        
        if (!(weeklyMaterials.contains(material))) {
            weeklyMaterials.add(material);
            return true;
        }

        return false;
    }

    /**
     * Returns weekly summary statistics.
     */
    public void getWeeklySummary() {

        System.out.println("THIS WEEK'S STATISTICS:");
        
        for(int i = 0; i < dayDrawingHrs.length; i++) {
            DayOfWeek day = DayOfWeek.of(i + 1);
        
            System.out.println(day + ": " + dayDrawingHrs[i]);

        }

        System.out.println("Average daily hours: " + String.format("%.2f", (weekDrawingHrs / 7)));
        System.out.println("Total week hours: " + weekDrawingHrs);
        System.out.println("Materials used:");
    
        if (weeklyMaterials.isEmpty()) {
            System.out.println("None recorded.");
        } else {
            for (String mat : weeklyMaterials) {
                System.out.println("> " + mat );
            }
        }
        


    }



}