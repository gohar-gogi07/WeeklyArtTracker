import java.util.ArrayList;
import java.util.Scanner;

public class ArtTrackerRunner {

    private static WeeklyArtTracker tracker = new WeeklyArtTracker();
    private static String input = "";


    public static void mainMenu() {
        System.out.println("What would you like to do?");

        Scanner userInput = new Scanner(System.in);
        System.out.println("1)  Enter today's hours\n2)  Enter materials used\n3)  View today's hours\n4)  View this week's hours\n5)  Exit");
        input = userInput.nextLine();
    }
    public static void main(String[] args) {
         System.out.println("-------< Welcome to Weekly Art Traker! >-------");
        mainMenu();


        if (input.equals("1")) {
            boolean asking = true;
            do {
                try {

                    Scanner sc = new Scanner(System.in);
                    System.out.println("How many hours have you spent drawing today?");
                    String hoursStr = sc.nextLine();

                    double todayHours = Double.parseDouble(hoursStr);
                    
                    if (todayHours >= 0 && todayHours <= 24) {
                        tracker.updateDayHours(todayHours);
                        asking = false;
                        System.out.print("Hours stored!\n");
                        System.out.println();
                        mainMenu();
                    } else {
                        System.out.println("Sorry invalid hours");
                    }
                    
                    

                } catch(Exception e) {
                    System.out.println("Sorry, that is an invalid input.");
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
            System.out.println("Today, you have spent " + tracker.getDayHours() + " hours darwing!");
            System.out.println();
            mainMenu();
        }


        if (input.equals("4")) {
            System.out.println("This week, you have spent " + tracker.getWeekHours() + " hours drawing!");
            System.out.println();
            mainMenu();
        }

        if (input.equals("5")) {
            System.out.println("Thank you, bye!");
        }

    }
}