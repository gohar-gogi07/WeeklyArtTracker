# WeeklyArtTracker

# A command-line Java app that logs how many hours you draw each day and which materials you use, then gives you a weekly summary.

# PROBELM: 
# I like to draw and want to get myself to draw more. This app makes me log my drawing time every day so I can see my weekly totals and stay motivated.

# HOW IT WORKS
# 'ArtTrackerRunner' shows a text menu and reads user inputs, while `WeeklyArtTracker` stores the data: draiwng hours for each day (using `LocalDate` and `DayOfWeek` to pick the right slot in an array), this week's total hours, and a list of used materials/medium. Daily hours are validated (0 to 24 per entry, 24 max per day), and the weekly summary shows each day, the average, the total, materials used, and overall score.

# DIAGRAM
![System diagram](\docs\WeeklyArtTrackerFlowchart_Gohar.drawio.svg)

# SAMPLE RUN OF PROGRAM:
```
- - - - - - - < WELCOME TO WEEKLY ART TRACKER! > - - - - - - -
Today: 2026-11-29

What would you like to do?
..............................
1)  Enter today's hours
2)  Enter materials used
3)  View today's hours
4)  View this week's hours
5)  View overall week summary
6)  Exit
..............................
1
How many hours have you spent drawing today?
2.5
------------------------------
Hours stored!
------------------------------

What would you like to do?
..............................
1)  Enter today's hours
2)  Enter materials used
3)  View today's hours
4)  View this week's hours
5)  View overall week summary
6)  Exit
..............................
2
Please enter materials used seperated by commas, and without spaces
markers,pencil,crayons,pencil

Current Materials: 
markers pencil crayons 
What would you like to do?
..............................
1)  Enter today's hours
2)  Enter materials used
3)  View today's hours
4)  View this week's hours
5)  View overall week summary
6)  Exit
..............................
3
------------------------------
Today, you have spent 2.5 hours darwing!
------------------------------

What would you like to do?
..............................
1)  Enter today's hours
2)  Enter materials used
3)  View today's hours
4)  View this week's hours
5)  View overall week summary
6)  Exit
..............................
4
------------------------------
This week, you have spent 2.5 hours drawing!
------------------------------

What would you like to do?
..............................
1)  Enter today's hours
2)  Enter materials used
3)  View today's hours
4)  View this week's hours
5)  View overall week summary
6)  Exit
..............................
5
----------------------------------------
THIS WEEK'S STATISTICS:
MONDAY: 0.0
TUESDAY: 0.0
WEDNESDAY: 0.0
THURSDAY: 0.0
FRIDAY: 0.0
SATURDAY: 0.0
SUNDAY: 2.5

Average daily hours: 0.36
Total week hours: 2.5
Materials used:
> markers
> pencil
> crayons

SCORE: This week's score is a 1/5! Good effort this week. Try to find more time and mediums to draw with next week.
----------------------------------------
What would you like to do?
..............................
1)  Enter today's hours
2)  Enter materials used
3)  View today's hours
4)  View this week's hours
5)  View overall week summary
6)  Exit
..............................
6
------------------------------
```

# Future Plans/Schedule:

# > Add score breakdown feature (how is the score decided and what it means)
# > Add random prompt generator (Sample output: Sketch the first thing that comes to mind when you see the word: ____ ) 
# > Option to change the theme of the prompt? (like animals, nature, fantasy, etc.)


# TECH STACK
# > Language: Java (JDK 21)
# > Libraries: java.time (LocalDate, DayOfWeek)

# SETUP
# > Install JDK version 21 or later; double check with 
'java version'
# > Clone git repository and cd into project file using:
```
git clone https://github.com/gohar-gogi07/WeeklyArtTracker.git
cd WeeklyArtTracker/src 
```
# > To run the project, use:
```
javac *.java
java ArTrackerRunner.java
```

# ROADMAP
```
- [x] Create basic `WeeklyArtTracker` class in `src` with variables that store the local date, the user's logged hours, and materials used
- [x] Daily hours tracking/logging feature (prompt the user for the day's hours and store them)
- [x] Materials tracking feature (prompt the user for materials used and store them)
- [x] Weekly summary of daily hours, average daily drawing hours, materials, and a score out of 5
- [ ] Score breakdown for weekly score
- [ ] Access a random word generator API
- [ ] Let the user choose whether to use the prompt generator
- [ ] Return the random word as: "Sketch the first thing that comes to mind when you read the word:___"
```
# DEMO
```
https://youtu.be/Ue5rzoMmSpk
```