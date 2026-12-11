import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=============================");
        System.out.println("        TRIVIA GAME");
        System.out.println("=============================");
    
        System.out.print("Enter your name: ");
        String playerName = input.nextLine();

        Quiz quiz = new Quiz(playerName);

        System.out.println();
        System.out.println("Welcome, " + playerName + "!");
        System.out.println("Choose a Trivia Category:");
        System.out.println("1. Science");
        System.out.println("2. History");
        System.out.println("3. Sports");
        System.out.println("4. Movies");

        int categoryChoice;

        while(true) {
            System.out.print("Enter your choice (1-4): ");
            
            if (input.hasNextInt()) {
                categoryChoice = input.nextInt();

                if (categoryChoice >= 1 && categoryChoice <= 4) {
                    break;
                }
            }   else {
                input.next();
            }

            System.out.println("Invalid choice! Please select 1-4.");
        }
        
        switch (categoryChoice) {

            case 1:
                addScienceQuestions(quiz);
                break;
            case 2:
                addHistoryQuestions(quiz);
                break;
            case 3:
                addSportsQuestions(quiz);
                break;
            case 4:
                addMovieQuestions(quiz);
                break;
        }

        System.out.println();
        System.out.println("Let's begin!");

        while(quiz.hasMoreQuestions()) {

            quiz.displayCurrentQuestion();

            int answer;

            while(true) {
                System.out.print("Enter your answer (1-4): ");

                if (input.hasNextInt()) {
                    answer = input.nextInt();

                    if (answer >= 1 && answer <= 4) {
                        break;
                    }
                }   else {
                    input.next();
                }

                System.out.println("Invalid answer! Please enter 1-4.");
            
            }

            quiz.submitAnswer(answer - 1);
        }

        quiz.displayResults();
        input.close();
    }

    //Science Questions
    public static void addScienceQuestions(Quiz quiz) {

        quiz.addQuestion(new Question(
            "What planet is known as the Red Planet?", 
            new String[]{"Venus", "Mars", "Jupiter", "Mercury"},
            1, "Science"));

        quiz.addQuestion(new Question(
            "What is the largest planet in our solar system?", 
            new String[]{"Earth", "Saturn", "Jupiter", "Neptune"},
            2, "Science"));

        quiz.addQuestion(new Question(
            "What is the chemical formula for water?", 
            new String[]{"H2O", "CO2", "O2", "NaCl"},
            0, "Science"));
        
        quiz.addQuestion(new Question(
            "What is at the center of our solar system?", 
            new String[]{"Earth", "The Moon", "The Sun", "Mars"},
            2, "Science"));

        quiz.addQuestion(new Question(
            "Which gas do humans need to breathe to survive?", 
            new String[]{"Nitrogen", "Oxygen", "Carbon Dioxide", "Helium"},
            1, "Science"));

        quiz.addQuestion(new Question(
            "How many chambers does the human heart have?", 
            new String[]{"Two", "Three", "Five", "Four"},
            3, "Science"));

        quiz.addQuestion(new Question(
            "What is the unit used to measure force?", 
            new String[]{"Newton", "Watt", "Volt", "Joule"},
            0, "Science"));

        quiz.addQuestion(new Question(
            "At what temperature does water boil at sea level in Celsius?", 
            new String[]{"50", "75", "100", "125"},
            2, "Science"));

        quiz.addQuestion(new Question(
            "What molecule carries genetic information?", 
            new String[]{"RNA", "DNA", "ATP", "Glucose"},
            1, "Science"));

        quiz.addQuestion(new Question(
            "What is the closest star to Earth?", 
            new String[]{"The Sun", "Sirius", "Polaris", "Vega"},
            0, "Science"));
    }

    //History Questions
    public static void addHistoryQuestions(Quiz quiz) {

        quiz.addQuestion(new Question(
            "Who was the first president of the United States?", 
            new String[]{"Abraham Lincoln", "John Adams", "George Washington", "Thomas Jefferson"},
            2, "History"));

        quiz.addQuestion(new Question(
            "In what year was the Declaration of Independence signed?", 
            new String[]{"1492", "1776", "1812", "1865"},
            1, "History"));

        quiz.addQuestion(new Question(
            "Which ancient civilization built the pyramids at Giza?", 
            new String[]{"Egyptians", "Romans", "Greeks", "Vikings"},
            0, "History"));

        quiz.addQuestion(new Question(
            "In what year did World War II end?", 
            new String[]{"1918", "1939", "1941", "1945"},
            3, "History"));

        quiz.addQuestion(new Question(
            "Who was the first Roman emperor?", 
            new String[]{"Julius Caesar", "Nero", "Augustus", "Constantine"},
            2, "History"));

        quiz.addQuestion(new Question(
            "Which document was signed in England in 1215?", 
            new String[]{"Magna Carta", "Declaration of Independence", "Bill of Rights", "Constitution"},
            0, "History"));

        quiz.addQuestion(new Question(
            "In what year did the Titanic sink?", 
            new String[]{"1905", "1912", "1920", "1930"},
            1, "History"));

        quiz.addQuestion(new Question(
            "In what year did the American Civil War begin?", 
            new String[]{"1776", "1848", "1861", "1890"},
            2, "History"));

        quiz.addQuestion(new Question(
            "In what year did the Berlin Wall fall?", 
            new String[]{"1975", "1985", "1991", "1989"},
            3, "History"));

        quiz.addQuestion(new Question(
            "Who is credited with inventing the printing press in Europe?", 
            new String[]{"Leonardo da Vinci", "Johannes Gutenberg", "Isaac Newton", "Galileo Galilei"},
            1, "History"));
    }

    //Sports Questions
    public static void addSportsQuestions(Quiz quiz) {

        quiz.addQuestion(new Question(
            "How many players are on the court for one basketball team?", 
            new String[]{"4", "5", "6", "7"},
            1, "Sports"));

        quiz.addQuestion(new Question(
            "How often is the FIFA World Cup usually held?", 
            new String[]{"Every 2 years", "Every 3 years", "Every 4 years", "Every 5 years"},
            2, "Sports"));

        quiz.addQuestion(new Question(
            "Which Grand Slam tennis tournament is played on grass?", 
            new String[]{"Wimbledon", "French Open", "US Open", "Australian Open"},
            0, "Sports"));

        quiz.addQuestion(new Question(
            "How long is a standard marathon?", 
            new String[]{"13.1 miles", "20 miles", "30 miles", "26.2 miles"},
            3, "Sports"));

        quiz.addQuestion(new Question(
            "How many rings are on the Olympic symbol?", 
            new String[]{"4", "5", "6", "7"},
            1, "Sports"));

        quiz.addQuestion(new Question(
            "How many strikes make an out in baseball?", 
            new String[]{"2", "3", "4", "5"},
            1, "Sports"));

        quiz.addQuestion(new Question(
            "What object is used in ice hockey?", 
            new String[]{"Puck", "Ball", "Disc", "Ring"},
            0, "Sports"));

        quiz.addQuestion(new Question(
            "What does the term 'par' mean in golf?", 
            new String[]{"A penalty", "The expected number of strokes", "A hole in one", "A type of club"},
            1, "Sports"));

        quiz.addQuestion(new Question(
            "Which swimming stroke is generally the fastest?", 
            new String[]{"Backstroke", "Breaststroke", "Butterfly", "Freestyle"},
            3, "Sports"));

        quiz.addQuestion(new Question(
            "How many points is a touchdown worth in American football?", 
            new String[]{"3", "4", "6", "7"},
            2, "Sports"));
    }

    //Movie Questions
    public static void addMovieQuestions(Quiz quiz) {

        quiz.addQuestion(new Question(
            "Which movie features the character Simba?", 
            new String[]{"Finding Nemo", "Toy Story", "Shrek", "The Lion King"},
            3, "Movies"));

        quiz.addQuestion(new Question(
            "What is the name of the main wizard character in Harry Potter?", 
            new String[]{"Harry Potter", "Ron Weasley", "Draco Malfoy", "Neville Longbottom"},
            0, "Movies"));

        quiz.addQuestion(new Question(
            "What is the name of the cowboy in Toy Story?", 
            new String[]{"Buzz Lightyear", "Woody", "Andy", "Rex"},
            1, "Movies"));

        quiz.addQuestion(new Question(
            "Which character has ice powers in Frozen?", 
            new String[]{"Anna", "Olaf", "Elsa", "Kristoff"},
            2, "Movies"));

        quiz.addQuestion(new Question(
            "Who is the main character in the original Star Wars trilogy?", 
            new String[]{"Luke Skywalker", "Han Solo", "Darth Vader", "Obi-Wan Kenobi"},
            0, "Movies"));

        quiz.addQuestion(new Question(
            "Which movie features dinosaurs in a theme park?", 
            new String[]{"King Kong", "Jurassic Park", "Jaws", "Avatar"},
            1, "Movies"));

        quiz.addQuestion(new Question(
            "What type of fish is Nemo in Finding Nemo?", 
            new String[]{"Goldfish", "Shark", "Clownfish", "Swordfish"},
            2, "Movies"));

        quiz.addQuestion(new Question(
            "Who directed the movie Titanic (1997)?", 
            new String[]{"Steven Spielberg", "Christopher Nolan", "George Lucas", "James Cameron"},
            3, "Movies"));

        quiz.addQuestion(new Question(
            "What is the name of the fictional African nation in Black Panther?", 
            new String[]{"Zamunda", "Wakanda", "Genovia", "Narnia"},
            1, "Movies"));

        quiz.addQuestion(new Question(
            "Who is Shrek's loyal companion?", 
            new String[]{"Puss in Boots", "Pinocchio", "Donkey", "Gingy"},
            2, "Movies"));
    }
}
