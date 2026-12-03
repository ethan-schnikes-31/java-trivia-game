import java.util.ArrayList;

public class Quiz {

    private ArrayList<Question> questions;
    private String playerName;
    private int score;
    private int currentQuestion;

    public Quiz(String playerName) {
        this.playerName = playerName;
        this.score = 0;
        this.currentQuestion = 0;
        this.questions = new ArrayList<>();
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public void displayCurrentQuestion() {
        if(currentQuestion < questions.size()) {
            questions.get(currentQuestion).displayQuestion();
        }
        else{
            System.out.println("The quiz is finished!");
        }
    }

    public void submitAnswer(int answer) {
        if(currentQuestion < questions.size()) {
            if(questions.get(currentQuestion).isCorrect(answer)) {
                System.out.println("Correct!");
                score++;
            }
            else {
                System.out.println("Incorrect!");
            }
            
            currentQuestion++;
        }
    }

    public boolean hasMoreQuestions() {
        return currentQuestion < questions.size();
    }

    public void displayResults() {
        System.out.println();
        System.out.println("Quiz Complete!");
        System.out.println("Player: " + playerName);
        System.out.println("Final Score: " + score + "/" + questions.size());
    }
}