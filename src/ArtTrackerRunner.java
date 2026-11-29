import java.util.ArrayList;
import java.util.Scanner;

public class ArtTrackerRunner {

    private static WeeklyArtTracker tracker = new WeeklyArtTracker();
    private static String input = "";
    private static boolean running = true;


    public static void mainMenu() {
        System.out.println("What would you like to do?");
        System.out.println("..............................");

        Scanner userInput = new Scanner(System.in);
        String output = """
                        1)  Enter today's hours
                        2)  Enter materials used
                        3)  View today's hours
                        4)  View this week's hours
                        5)  View overall week summary
                        6)  Exit""";

        System.out.println(output);
        System.out.println("..............................");
        input = userInput.nextLine();
    }
    public static void main(String[] args) {

        System.out.println();
         System.out.println("- - - - - - - < WELCOME TO WEEKLY ART TRACKER! > - - - - - - -");
         System.out.print("Today: ");
         System.out.println(tracker.today());
         System.out.println();
        mainMenu();

        do {

            if (input.equals("1")) {
                boolean asking = true;
                do {
                    try {

                        Scanner sc = new Scanner(System.in);
                        System.out.println("How many hours have you spent drawing today?");
                        String hoursStr = sc.nextLine();

                        double todayHours = Double.parseDouble(hoursStr);
                        
                        if (todayHours >= 0 && todayHours <= 24) {

                            if (tracker.updateDayHours(todayHours)) {
                                asking = false;
                                System.out.println("------------------------------");
                                System.out.println("Hours stored!");
                                System.out.println("------------------------------");
                                System.out.println();
                                mainMenu();
                            } else {
                                System.out.println("Sorry, daily hours cannot exceed 24");
                                mainMenu();
                            }   
                
                        } else {
                            System.out.println("Sorry, invalid hours input.");
                        }
                    
                    

                    } catch(Exception e) {
                        System.out.println("Sorry, that is an invalid input.");
                        e.printStackTrace();
                    }

                } while(asking);
            }


            if (input.equals("2")) {

                Scanner sc = new Scanner(System.in);

                System.out.println("Please enter materials used seperated by commas, and without spaces");
                String userMats = sc.nextLine();

                String[] materials = userMats.split(",");
                for (String m : materials) {
                    tracker.updateMaterials(m);
                }

                System.out.println();
                System.out.println("Current Materials: ");
                ArrayList<String> mats = tracker.getMaterials();
                for (String mat : mats) {
                    System.out.print(mat + " ");
                }

                System.out.println();
                mainMenu();
            }


            if (input.equals("3")) {
                System.out.println("------------------------------");
                System.out.println("Today, you have spent " + tracker.getDayHours() + " hours darwing!");
                System.out.println("------------------------------");
                System.out.println();
                mainMenu();
            }


            if (input.equals("4")) {
                System.out.println("------------------------------");
                System.out.println("This week, you have spent " + tracker.getWeekHours() + " hours drawing!");
                System.out.println("------------------------------");
                System.out.println();
                mainMenu();
            }

            if (input.equals("5")) {

                System.out.println("----------------------------------------");
                tracker.getWeeklySummary();
                System.out.println();
                System.out.println("SCORE: " + tracker.weeklyScore());
                System.out.println("----------------------------------------");
                mainMenu();

            }

            if (input.equals("6")) {
                System.out.println("------------------------------");
                System.out.println("Thank you for logging in your statistics today. Goodbye!");
                running = false;
            }

        } while (running);

        

    }
}