public class QuestionService {

    Question[] questions = new Question[5];

    public QuestionService(){
       questions[0] = new Question(1,"When was Java born", "2024", "1799", "1111", "2004", "1995");

        questions[1] = new Question(2,"Which company originally created Java?", "Microsoft", "Oracle", "IBM", "Google", "Sun Microsystems");

        questions[2] = new Question(3, "What is the default value of an int in Java?",  "1", "-1", "null", "10", "0");

        questions[3] = new Question(4,"Which keyword is used to inherit a class in Java?", "implements", "inherits", "super", "import", "extends");

        questions[4] = new Question(5, "Which of these is NOT a Java primitive type?", "int", "boolean", "double", "char", "String");

    }
    
    public void displayQuestions(){
        for (Question q: questions){
        System.out.println(q);
        }
    }
}
