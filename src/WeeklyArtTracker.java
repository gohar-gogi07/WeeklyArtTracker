import java.util.ArrayList;


public class WeeklyArtTracker {
    


    private static double weekDrawingHrs = 0;
    private double dayDrawingHrs;
    private ArrayList<String> weeklyMaterials = new ArrayList<String>();
   


    public WeeklyArtTracker() {
        this.dayDrawingHrs = 0;
        // check that its not eod sunday?
        // if it is eod sunday, change week hours to 0
        // if not already 0
        // also change materials to a blank arraylist


        /*
            if () {
            this.weekDrawingHrs += dayDrawingHrs;
            }
        */


    }


    /**
    * Takes in the current day's hours spent drawing, and 
    * returns true if hours are valid and dayDrawingHrs and 
    * weekDrawingHrs are updated. Otherwise returns false and
    * no variables are changed.
    */
    public boolean updateDayHours(double hours) {

        if (hours >= 0 && hours <= 24) {
            dayDrawingHrs += hours;
            weekDrawingHrs += dayDrawingHrs;
            return true;
        }

        return false;
    }

    /**
     * Returns the current day's drawing hours.
     */
    public double getDayHours() {
        return dayDrawingHrs;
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
    public String getWeeklySummary() {

        String summary = "THIS WEEK'S STATISTICS:\n";
        summary += "Average daily hours: " + (dayDrawingHrs / 7) + "\n";
        summary += "Total week hours: " + weekDrawingHrs + "\n";
        summary += "Materials used:\n";

        for (String mat : weeklyMaterials) {
            summary += "> " + mat + "\n";
        }

        return summary;
    }



}