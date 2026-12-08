// Lesson 5 — Predict the Output (from the 2024 course's Chatbot)
// Have four answers ready: Asha, 15, pasta, Pune. Type the next one each time the
// program stops and waits. BEFORE running it, write down every line it prints.
// The line to look at: the `nextLine()` straight after `nextInt()`.

import java.util.Scanner;

public class PredictChatbot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("What is your name? ");
        String name = input.nextLine();
        System.out.println("Nice to meet you, " + name);

        System.out.print("How old are you? ");
        int age = input.nextInt();
        System.out.println("You are " + age + " years old");

        System.out.print("What is your favourite food? ");
        String food = input.nextLine();
        System.out.println("Your favourite food is " + food);

        System.out.print("Where is your hometown? ");
        String hometown = input.nextLine();
        System.out.println("Your hometown is " + hometown);

        input.close();
    }
}
