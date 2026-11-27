import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;


public class Main {

    public static AtomicInteger threeLetters = new AtomicInteger(0);

    public static AtomicInteger fourLetters = new AtomicInteger(0);

    public static AtomicInteger fiveLetters = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        String[] texts = new String[100_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 3 + random.nextInt(3));
        }

        Thread threadPalindrome = new Thread(() -> {
            for (String str : texts) {
                palindrome(str);
            }
        });

        Thread threadIdenticalLetters = new Thread(() -> {
            for (String str : texts) {
                identicalLetters(str);
            }
        });

        Thread threadAscendingOrder = new Thread(() -> {
            for (String str : texts) {
                ascendingOrder(str);
            }
        });

        threadPalindrome.start();
        threadIdenticalLetters.start();
        threadAscendingOrder.start();

        threadPalindrome.join();
        threadIdenticalLetters.join();
        threadAscendingOrder.join();

        System.out.println("Красивых слов с длиной 3: " + threeLetters.get() + " шт.");
        System.out.println("Красивых слов с длиной 4: " + fourLetters.get() + " шт.");
        System.out.println("Красивых слов с длиной 5: " + fiveLetters.get() + " шт.");
    }

    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }

    static void palindrome(String str) {
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                return;
            }
        }
        incrementCounter(str);
    }

    static void identicalLetters(String str) {
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(0) != str.charAt(i)) {
                return;
            }
        }
        incrementCounter(str);
    }

    static void ascendingOrder(String str) {
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i - 1) > str.charAt(i)) {
                return;
            }
        }
        incrementCounter(str);
    }

    static void incrementCounter(String str) {
        switch (str.length()) {
            case 3 -> threeLetters.incrementAndGet();
            case 4 -> fourLetters.incrementAndGet();
            case 5 -> fiveLetters.incrementAndGet();
        }
    }
}