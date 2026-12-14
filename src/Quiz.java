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

    public boolean submitAnswer(int answer) {
        if(currentQuestion < questions.size()) {
            
            boolean correct = questions.get(currentQuestion).isCorrect(answer);
            
            if(correct) {
                score++;
            }
        
            currentQuestion++;

            return correct;
        }
        return false;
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

    public Question getCurrentQuestion() {
        if(currentQuestion < questions.size()) {
            return questions.get(currentQuestion);
        }
        return null;
    }

    public int getScore() {
        return score;
    }
    
    public int getQuestionCount() {
        return questions.size();
    }

    public int getCurrentQuestionNumber() {
        return currentQuestion; }

        
}