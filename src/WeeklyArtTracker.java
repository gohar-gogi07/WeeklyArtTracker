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

        System.out.println();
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

    /**
     * Calculates daliy average of this week and returns overall score out of 5
     */
    public String weeklyScore() {

         //5/5 => a daily avg of at least 3.5 hours AND at least 3 different materials/mediums used (socre of 4 otherwise)
        //4/5 => a saily average of at least 2.5 hrs AND at least 2 different materials/mediums used
        //3/5 => a daily average of at least 2 hours with less than 2 different materials/mediums used
        //2/5 => a daily average less than 2 hours
        //1/5 => a daily average of .5 hours or less
        
        double avg = weekDrawingHrs / 7;


        if (avg >= 3.5) {
            if (weeklyMaterials.size() >= 3) {
                return "This week's score is a 5/5! Well done drawing and experimenting with different mediums!";
            } else {
                return "This week's score is a 4/5! Well done drawing! Try experimenting with more mediums next week.";
            }
        }

        if (avg >= 2.5) {
            if (weeklyMaterials.size() >= 2) {
                return "This week's score is a 4/5! Try experimenting with new techniques and mediums next week.";
            } else {
                return "This week's score is a 3/5! Try experimenting with more mediums next week.";
            }
        } 

        if (avg >= 2) {
            if (weeklyMaterials.size() < 2) {
                return "This week's score is a 3/5! Nice job drawing! Try to find more time and mediums to draw with next week.";
            } else {
                return "This week's score is a 2/5! Nice job drawing! Try incorporating more different mediums next week.";
            }
        }

        if (avg < 2 && avg > 0.5) {
            return "This week's score is a 2/5! Try to find more time and mediums to draw with next week. Keep up the effort!";
        }


        return "This week's score is a 1/5! Good effort this week. Try to find more time and mediums to draw with next week.";
    }



}