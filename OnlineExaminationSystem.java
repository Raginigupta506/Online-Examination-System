import java.util.Scanner;

// User class
class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    boolean login(String user, String pass) {
        return username.equals(user) && password.equals(pass);
    }
}

// Question class
class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    boolean askQuestion(Scanner sc) {
        System.out.println("\n" + question);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        System.out.print("Enter your answer (1-" + options.length + "): ");
        int answer = sc.nextInt();
        return answer == correctAnswer;
    }
}

// Main class
public class OnlineExaminationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Simple login (predefined user)
        User user = new User("student1", "pass123");

        System.out.println("===== Welcome to Online Examination System =====");
        System.out.print("Enter Username: ");
        String uname = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (!user.login(uname, pass)) {
            System.out.println("❌ Invalid username or password. Exiting...");
            sc.close();
            return;
        }

        System.out.println("✅ Login successful! Starting the exam...\n");

        // Define exam questions
        Question[] exam = {
            new Question("Which language is used for Android development?",
                new String[]{"Python", "Kotlin", "Swift", "Ruby"}, 2),

            new Question("Which company developed Java?",
                new String[]{"Microsoft", "Sun Microsystems", "Google", "IBM"}, 2),

            new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"implement", "extends", "inherits", "super"}, 2),

            new Question("Which of the following is not an OOP concept?",
                new String[]{"Encapsulation", "Abstraction", "Polymorphism", "Compilation"}, 4)
        };

        int score = 0;

        // Loop through questions
        for (Question q : exam) {
            boolean correct = q.askQuestion(sc);
            if (correct) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong Answer!");
            }
        }

        // Display result
        System.out.println("\n===== Exam Finished =====");
        System.out.println("Your Score: " + score + " out of " + exam.length);
        if (score == exam.length) {
            System.out.println("🏆 Excellent! Perfect Score!");
        } else if (score >= exam.length * 0.6) {
            System.out.println("👍 Good job!");
        } else {
            System.out.println("📘 Keep practicing!");
        }

        sc.close();
    }
}