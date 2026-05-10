
import java.util.Scanner;

public class QuestionService {

    Question q[] = new Question[10];
    String selections[] = new String[q.length];

    public QuestionService() {
        this.q[0] = new Question(1, "What is the capital of India?",
                "Delhi", "Mumbai", "Chennai", "Kolkata", "Delhi");

        this.q[1] = new Question(2, "Which language is used for Android development?",
                "Python", "Java", "C++", "Swift", "Java");

        this.q[2] = new Question(3, "What is 10 + 20?",
                "10", "20", "30", "40", "30");

        this.q[3] = new Question(4, "Which planet is known as the Red Planet?",
                "Earth", "Mars", "Jupiter", "Venus", "Mars");

        this.q[4] = new Question(5, "Who invented Java?",
                "James Gosling", "Dennis Ritchie", "Elon Musk", "Mark Zuckerberg", "James Gosling");

        this.q[5] = new Question(6, "Which company developed Java?",
                "Google", "Sun Microsystems", "Microsoft", "Apple", "Sun Microsystems");

        this.q[6] = new Question(7, "What is the result of 5 * 6?",
                "25", "30", "35", "40", "30");

        this.q[7] = new Question(8, "Which keyword is used for inheritance in Java?",
                "implements", "extends", "inherits", "super", "extends");

        this.q[8] = new Question(9, "Which data type is used for decimal values in Java?",
                "int", "char", "double", "boolean", "double");

        this.q[9] = new Question(10, "What does JVM stand for?",
                "Java Virtual Machine", "Java Variable Method", "Joint Virtual Machine", "Java Verified Machine",
                "Java Virtual Machine");
    }

    public void playQuiz() {
        int i = 0;
        for (Question q : this.q) {
            System.out.println("---------------------------------------------------------------------------------");
            System.out.println("Question :" + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            System.out.println("---------------------------------------------------------------------------------");
            System.err.println("Please Enter option from 1 to 4 : ");

            Scanner sc = new Scanner(System.in);
            switch (sc.nextInt()) {
                case 1:
                    selections[i++] = q.getOpt1();
                    break;
                case 2:
                    selections[i++] = q.getOpt2();
                    break;
                case 3:
                    selections[i++] = q.getOpt3();
                    break;
                case 4:
                    selections[i++] = q.getOpt4();
                    break;
                default:
                    System.out.println("Invalid option");
                    selections[i++] = "";
            }
        }
    }

    public int printScore() {

        int score = 0;

        for (int i = 0; i < q.length; i++) {

            if (q[i].getAns().equalsIgnoreCase(selections[i])) {
                score++;
            }
        }

        return score;
    }

}
