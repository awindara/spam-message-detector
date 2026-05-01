
package spamdetector.java;

import java.util.*;

public class SpamDetectorJava {

    // Training data (message -> label)
    static String[][] trainData = {
    {"buy cheap medicine now", "spam"},
    {"limited offer click here", "spam"},
    {"win money now", "spam"},
    {"you have won a free iphone", "spam"},
    {"claim your prize immediately", "spam"},
    {"urgent action required click link", "spam"},
    {"congratulations you won lottery", "spam"},
    {"free entry win cash now", "spam"},
    {"get rich quick opportunity", "spam"},
    {"earn money fast from home", "spam"},
    {"act now limited time offer", "spam"},
    {"you are selected for reward", "spam"},
    {"click here to get free gift", "spam"},
    {"make money without effort", "spam"},

    // 🟩 HAM examples
    {"hello how are you", "ham"},
    {"let's meet tomorrow", "ham"},
    {"are you coming to class", "ham"},
    {"i will call you later", "ham"},
    {"see you at the meeting", "ham"},
    {"can you send me the notes", "ham"},
    {"we have exam next week", "ham"},
    {"did you finish the assignment", "ham"},
    {"i am going to university", "ham"},
    {"let's study together tonight", "ham"},
    {"what time is the lecture", "ham"},
    {"please reply to my message", "ham"},
    {"i will be late today", "ham"},
    {"good morning how are you doing", "ham"}
    };

    static Map<String, Integer> spamWords = new HashMap<>();
    static Map<String, Integer> hamWords = new HashMap<>();

    static int spamCount = 0;
    static int hamCount = 0;

    static int totalSpamWords = 0;
    static int totalHamWords = 0;

    static Set<String> vocabulary = new HashSet<>();

    public static void main(String[] args) {

        train();

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Spam Message Detector ===");

        while (true) {
            System.out.print("\nEnter message (or type exit): ");
            String message = scanner.nextLine();

            if (message.equalsIgnoreCase("exit")) {
                break;
            }

            String result = predict(message);
            System.out.println("Result: " + result);
        }

        scanner.close();
    }

    // ---------------- TRAINING ----------------
    public static void train() {

        for (String[] data : trainData) {
            String message = data[0];
            String label = data[1];

            String[] words = message.toLowerCase().split(" ");

            if (label.equals("spam")) {
                spamCount++;

                for (String w : words) {
                    spamWords.put(w, spamWords.getOrDefault(w, 0) + 1);
                    totalSpamWords++;
                    vocabulary.add(w);
                }

            } else {
                hamCount++;

                for (String w : words) {
                    hamWords.put(w, hamWords.getOrDefault(w, 0) + 1);
                    totalHamWords++;
                    vocabulary.add(w);
                }
            }
        }
    }

    // ---------------- PREDICTION ----------------
    public static String predict(String message) {

        String[] words = message.toLowerCase().split(" ");

        double spamProb = Math.log((double) spamCount / (spamCount + hamCount));
        double hamProb = Math.log((double) hamCount / (spamCount + hamCount));

        int vocabSize = vocabulary.size();

        for (String w : words) {

            // Spam probability
            int spamFreq = spamWords.getOrDefault(w, 0);
            double wordSpamProb = (spamFreq + 1.0) / (totalSpamWords + vocabSize);
            spamProb += Math.log(wordSpamProb);

            // Ham probability
            int hamFreq = hamWords.getOrDefault(w, 0);
            double wordHamProb = (hamFreq + 1.0) / (totalHamWords + vocabSize);
            hamProb += Math.log(wordHamProb);
        }

        if (spamProb > hamProb) {
            return "SPAM";
        } else {
            return "NOT SPAM";
        }
    }
}
