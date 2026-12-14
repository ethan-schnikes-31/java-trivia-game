public record Question(String questionText, String[] answerChoices, int correctAnswer, String category) {

    public boolean isCorrect(int selectedAnswer) {
        return selectedAnswer == correctAnswer;
    }

    public void displayQuestion() {
        System.out.println();
        System.out.println(questionText);

    for(int i = 0; i < answerChoices.length; i++) {
        System.out.println((i+1) + ". " + answerChoices[i]);
    }
}
}
