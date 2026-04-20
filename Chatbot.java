import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Simple Chatbot Application
 * © 2024 Mohamed Riyas. All rights reserved.
 */
public class Chatbot {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("       Welcome to MR Chatbot!           ");
        System.out.println("  © 2024 Mohamed Riyas. All rights reserved.");
        System.out.println("========================================");
        System.out.println("Type 'help' to see available commands.");
        System.out.println("Type 'exit' to quit.\n");

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.isEmpty()) continue;

            String response = getResponse(input);
            System.out.println("Bot: " + response + "\n");

            if (input.equals("exit") || input.equals("bye") || input.equals("quit")) break;
        }

        System.out.println("\n© 2025 Mohamed Riyas. All rights reserved.");
        scanner.close();
    }

    static String getResponse(String input) {
        switch (input) {
            case "hi":
            case "hello":
            case "hey":
                return "Hello! How can I help you today?";

            case "date":
            case "what is the date":
            case "today's date":
                return "Today's date is: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));

            case "time":
            case "what is the time":
            case "current time":
                return "Current time is: " + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss a"));

            case "day":
            case "what day is today":
                return "Today is: " + LocalDate.now().getDayOfWeek();

            case "year":
                return "Current year is: " + LocalDate.now().getYear();

            case "month":
                return "Current month is: " + LocalDate.now().getMonth();

            case "who are you":
            case "what are you":
                return "I am MR Chatbot, created by Mohamed Riyas. I can answer basic questions and tell you date & time info!";

            case "who made you":
            case "who created you":
                return "I was created by Mohamed Riyas.";

            case "what can you do":
            case "help":
                return "I can help you with:\n" +
                       "  - date       → Today's date\n" +
                       "  - time       → Current time\n" +
                       "  - day        → Day of the week\n" +
                       "  - month      → Current month\n" +
                       "  - year       → Current year\n" +
                       "  - who are you → About me\n" +
                       "  - joke       → Tell a joke\n" +
                       "  - bye/exit   → Quit";

            case "joke":
                return "Why do Java developers wear glasses? Because they don't C#! 😄";

            case "how are you":
                return "I'm just a bot, but I'm running perfectly! How about you?";

            case "bye":
            case "exit":
            case "quit":
                return "Goodbye! Have a great day! 👋";

            default:
                return "I'm not sure about that. Type 'help' to see what I can do.";
        }
    }
}
