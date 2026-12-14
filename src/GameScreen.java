import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameScreen extends Application {
    
    private Stage stage;
    private Quiz quiz;
    private String playerName;

    @Override
    public void start(Stage stage){
        
        this.stage = stage;

        stage.setTitle("TriviaGame");
        stage.setWidth(600);
        stage.setHeight(450);

        showWelcomeScreen();

        stage.show();
    }

    private void showWelcomeScreen(){

        Label title = new Label("TRIVIA GAME");
        title.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;");
        Label instruction = new Label("Enter your name to begin!");

        TextField nameInput = new TextField();
        nameInput.setMaxWidth(200);
        nameInput.setPromptText("Your name");

        Button startButton = new Button("Start Game");
        startButton.setOnAction(e -> {

            playerName = nameInput.getText().trim();

            if (!playerName.isEmpty()){
                showCategoryScreen();
            }
        });

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(title,instruction,nameInput,startButton);

        showScreen(layout);
    }

    private void showCategoryScreen(){

        Label welcome = new Label("Welcome," + playerName + "!");
        Label instruction = new Label("Choose a category");

        Button science = new Button("Science");
        Button history = new Button("History");
        Button sports = new Button("Sports");
        Button movies = new Button("Movies");

        science.setOnAction(e -> startQuiz(1));
        history.setOnAction(e -> startQuiz(2));
        sports.setOnAction(e -> startQuiz(3));
        movies.setOnAction(e -> startQuiz(4));

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(welcome,instruction,science,history,sports,movies);

        showScreen(layout);
    }

    private void startQuiz(int category){

        quiz = new Quiz(playerName);

        if(category == 1){
            Main.addScienceQuestions(quiz); 
        }
        else if(category == 2){
            Main.addHistoryQuestions(quiz); 
        }
        else if(category == 3){
            Main.addSportsQuestions(quiz); 
        }
        else if(category == 4){
            Main.addMovieQuestions(quiz); 
        }

        showQuestionScreen();
    }

    private void showQuestionScreen(){

        if(!quiz.hasMoreQuestions()) {
            showResultsScreen();
            return;
        }

        Question question = quiz.getCurrentQuestion();

        Label title = new Label("TRIVIA GAME");
        Label progress = new Label("Question " + (quiz.getCurrentQuestionNumber() + 1) + " of " + quiz.getQuestionCount());
        Label score = new Label("Score: " + quiz.getScore());
        Label questionText = new Label(question.questionText());

        questionText.setWrapText(true);
        questionText.setStyle("-fx-font-size: 18px;");

        Label feedback = new Label("");

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(title,progress,score,questionText);

        String[] choices = question.answerChoices();

        for(int i = 0; i < choices.length; i++){
            final int answer = i;
            Button answerButton = new Button(choices[i]);
            answerButton.setPrefWidth(250);
            answerButton.setOnAction(e -> {

                boolean correct = quiz.submitAnswer(answer);

                if(correct){
                    feedback.setText("Correct!");
                }
                else {
                    feedback.setText("Incorrect!");
                }

                score.setText("Score: " + quiz.getScore());

                for (javafx.scene.Node node: layout.getChildren()) {

                    if (node instanceof Button) {
                        node.setDisable(true);
                    }
                }

                Button nextButton = new Button("Next Question");

                nextButton.setOnAction(event -> showQuestionScreen());

                layout.getChildren().add(nextButton);
            });

            layout.getChildren().add(answerButton);
        }

        layout.getChildren().add(feedback);

        showScreen(layout);
    }

    private void showResultsScreen() {

        Label title = new Label("QUIZ COMPLETE!");

        title.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;");

        Label player = new Label("Player: " + playerName);
        Label score = new Label("Final Score: " + quiz.getScore() + "/" + quiz.getQuestionCount());

        Button playAgain = new Button("Play Again");
        Button exit = new Button("Exit");
        
        playAgain.setOnAction(e -> showWelcomeScreen());
        exit.setOnAction(e -> stage.close());

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(title,player,score,playAgain,exit);

        showScreen(layout);
    }

    private void showScreen(VBox layout) {

        layout.setStyle("-fx-background-color: #F0F4F8;");
        Scene scene = new Scene(layout, 600, 450);
        stage.setScene(scene);
    }
}

