
package JavaAssignment;
import java.util.Scanner;

class Question {
    int qno, marks;
    String qText, opt1, opt2, opt3, opt4, ans;

    public Question(int qno, String qText, String o1, String o2, String o3, String o4, String ans, int marks) {
        this.qno = qno;
        this.qText = qText;
        this.opt1 = o1;
        this.opt2 = o2;
        this.opt3 = o3;
        this.opt4 = o4;
        this.ans = ans;
        this.marks = marks;
    }
}

class Exam {
    int examid;
    String name, topic, date;
    Question[] questions;

    public Exam(int id, String name, String topic, String date, Question[] qs) {
        this.examid = id;
        this.name = name;
        this.topic = topic;
        this.date = date;
        this.questions = qs;
    }

    public int conductTest() {
        Scanner sc = new Scanner(System.in);
        int totalScore = 0;
        System.out.println("\n--- Starting " + name + " (" + topic + ") ---");
        
        for (Question q : questions) {
            System.out.println("\nQ" + q.qno + ": " + q.qText);
            System.out.println("A) " + q.opt1 + "  B) " + q.opt2);
            System.out.println("C) " + q.opt3 + "  D) " + q.opt4);
            System.out.print("Your Answer (A/B/C/D): ");
            String userAns = sc.next().toUpperCase();

            if (userAns.equals(q.ans.toUpperCase())) {
                totalScore += q.marks;
            }
        }
        return totalScore;
    }
}

public class ExamSystem {
    public static void main(String[] args) {
        Scanner mainSc = new Scanner(System.in);
        
        // Java Test Questions
        Question[] javaQs = {
            new Question(1, "Java is a ___ language?", "Procedural", "Object-Oriented", "Low-level", "None", "B", 1),
            new Question(2, "Which keyword is used for classes?", "class", "Class", "public", "void", "A", 1),
            new Question(3, "Size of int in Java?", "16 bit", "32 bit", "64 bit", "8 bit", "B", 1),
            new Question(4, "JVM stands for?", "Java Virtual Machine", "Java Very Main", "Just Virtual Machine", "None", "A", 1),
            new Question(5, "Which is used to compile Java?", "java", "javac", "javap", "javadoc", "B", 1)
        };
        Exam javaExam = new Exam(101, "Java Test", "Java Basics", "10-04-2024", javaQs);

        // HTML Test Questions
        Question[] htmlQs = {
            new Question(1, "HTML stands for?", "HyperText Markup Language", "Hyper Tool", "High Text", "None", "A", 1),
            new Question(2, "Largest heading tag?", "h6", "head", "h1", "h4", "C", 1),
            new Question(3, "Which tag is used for link?", "link", "a", "href", "url", "B", 1),
            new Question(4, "Tag for line break?", "br", "lb", "break", "hr", "A", 1),
            new Question(5, "Tag for bold text?", "bold", "b", "strong", "Both B & C", "D", 1)
        };
        Exam htmlExam = new Exam(102, "HTML Test", "Web Basics", "11-04-2024", htmlQs);

        // FIX: वेरिएबल को यहाँ इनिशियलाइज (initialize) कर दिया गया है
        char continueChoice = 'n'; 

        do {
            System.out.println("\nSelect Exam:\n1. Java\n2. HTML");
            System.out.print("Choice: ");
            int choice = mainSc.nextInt();

            int finalMarks = 0;
            if (choice == 1) finalMarks = javaExam.conductTest();
            else if (choice == 2) finalMarks = htmlExam.conductTest();
            else {
                System.out.println("Invalid Choice!");
                continue;
            }

            System.out.println("\nYour Total Marks: " + finalMarks + "/5");
            if (finalMarks >= 3) {
                System.out.println("Congratulations! You completed the test.");
            } else {
                System.out.println("Better luck next time.");
            }

            System.out.print("\nDo you want to continue? (Y/N): ");
            continueChoice = mainSc.next().charAt(0);

        } while (continueChoice == 'Y' || continueChoice == 'y');

        System.out.println("Exiting System. Thank you!");
        mainSc.close();
    }
}
