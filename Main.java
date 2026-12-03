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

        Question question1 = new Question("What planet is known as the red planet?",
            new String[]{"Venus", "Mars", "Jupiter", "Mercury"},2,"Science");
        
        Question question2 = new Question("Who was the first president of the United States?",
            new String[]{"Abraham Lincoln", "John Adams", "George Washington", "Thomas Jefferson"},3,"History");
        
        Question question3 = new Question("How many players are on the court for one basketball team?",
            new String[]{"4", "5", "6", "7"},2,"Sports");
        
        Question question4 = new Question("Which movie features the character Simba?",
            new String[]{"Finding Nemo", "Toy Story", "Shrek", "The Lion King"},4,"Movies");
        
        quiz.addQuestion(question1);
        quiz.addQuestion(question2);
        quiz.addQuestion(question3);
        quiz.addQuestion(question4);

        System.out.println();
        System.out.println("Welcome, " + playerName + "!");
        System.out.println("Let's begin the trivia game!");

        while(quiz.hasMoreQuestions()) {

            quiz.displayCurrentQuestion();

            System.out.print("Enter your answer (1-4): ");
            int answer = input.nextInt();
            quiz.submitAnswer(answer);
        }
        quiz.displayResults();
        input.close();
    }
}
