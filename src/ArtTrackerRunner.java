
public class ArtTrackerRunner {

    private WeeklyArtTracker tracker = new WeeklyArtTracker();

    public static void main(String[] args) {

        IO.println("----- Welcome to Weekly Art Traker! -----");
        IO.println("What would you like to do?");

        String input = ("1)  Enter today's hours\n2)  Enter materials used\n3)  View today's hours\n 4)  View this week's hours");


        if (input.equals("1")) {
            boolean asking = true;
            do {
                try {
                    double todayHours = Double.parseDouble(IO.readln("How many hours have you spent drawing today?\n"));
                    tracker.updateDayHours(todayHours);
                    asking = false;

                } catch(Exception e) {
                    IO.println("Sorry, that is an invalid input.");
                }

            } while(asking);
        }


        if (input.equals("2")) {
            String userMats = IO.readln("Please enter materials used seperated by commas, and without spaces\n");
        }


        if (input.equals("3")) {
            IO.println("Today, you have spent " + tracker.getDayHours() + " hours darwing!");
        }


        if (input.equals("4")) {
            IO.println("This week, you have spent " + tracker.getWeekHours() + " hours drawing!");
        }

    }
}