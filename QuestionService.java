import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String[] selection = new String[5];

    public QuestionService(){
       questions[0] = new Question(1,"When was Java born", "2024", "1995", "1111", "2004", "1995");

        questions[1] = new Question(2,"Which company originally created Java?", "Microsoft", "Oracle", "Sun Microsystems", "Google", "Sun Microsystems");

        questions[2] = new Question(3, "What is the default value of an int in Java?",  "1", "-1", "null", "0", "0");

        questions[3] = new Question(4,"Which keyword is used to inherit a class in Java?", "implements", "inherits", "extends", "import", "extends");

        questions[4] = new Question(5, "Which of these is NOT a Java primitive type?", "String", "boolean", "double", "char", "String");

    }
    
    int i = 0;
    public void playQuiz(){
        for (Question q: questions){
            System.out.println("Question No: " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;
        }

        System.out.println("\n###############################################\n$$$$$$$$$$$$$$$$$$$FINISHED!$$$$$$$$$$$$$$$$$$$\nhere are you answers");

        int count = 1;
        for (String s: selection){
            System.out.println("No."+count +": "+ s);
            count++;
        }
    }

    public void calculateScore(){
        int score = 0;
        for (int x=0; x<questions.length; x++){
            Question q = questions[x];
            if (q.getAnswer().equals(selection[x])){
                score++;
            }
        }
        System.out.println("Total is: " + questions.length);
        System.out.println("your score is: "+score);
        
        if (score > (questions.length / 2)){
            System.out.println("Your Passed !!!!");
        }
        else{
            System.out.println("Better luck next time");
        }
    }
}
