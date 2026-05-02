import java.util.*;

public class Chatbot {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println(" Chatbot: Hello! Type 'bye' to exit.\n");
        String[] greetingResponses = {
                "Hi there!", "Hello!", "Hey! How can I help you?"
        };

        String[] howAreYouResponses = {
                "I'm doing great!", "All good! How about you?"
        };

        String[] nameResponses = {
                "I am a rule-based chatbot.", "You can call me ChatBot!"
        };

        String[] helpResponses = {
                "I can respond to greetings, name questions, and basic help.",
                "Try asking things like 'hello', 'how are you', etc."
        };

        while (true) {
            System.out.print("You: ");
            String userInput = scanner.nextLine().toLowerCase();
            if (userInput.contains("hello") || userInput.contains("hi") || userInput.contains("hey")) {
                System.out.println("Bot: " + greetingResponses[random.nextInt(greetingResponses.length)]);
            }
            else if (userInput.contains("how are you")) {
                System.out.println("Bot: " + howAreYouResponses[random.nextInt(howAreYouResponses.length)]);
            }
            else if (userInput.contains("your name") || userInput.contains("who are you")) {
                System.out.println("Bot: " + nameResponses[random.nextInt(nameResponses.length)]);
            }
            else if (userInput.contains("help") || userInput.contains("what can you do")) {
                System.out.println("Bot: " + helpResponses[random.nextInt(helpResponses.length)]);
            }
            else if (userInput.contains("bye") || userInput.contains("exit") || userInput.contains("quit")) {
                System.out.println("Bot: Goodbye! Have a nice day 😊");
                break;
            }
            else {
                System.out.println("Bot: Sorry, I don't understand that.");
            }
        }

        scanner.close();
    }
}