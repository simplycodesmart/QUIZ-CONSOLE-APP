class Main {
    public static void main(String[] args) {
        QuestionService qs = new QuestionService();
        qs.playQuiz();
        System.out.println("Your Score : " + qs.printScore());
    }
}