import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static final AtomicInteger palindromeCount3 = new AtomicInteger(0);
    public static final AtomicInteger palindromeCount4 = new AtomicInteger(0);
    public static final AtomicInteger palindromeCount5 = new AtomicInteger(0);

    public static final AtomicInteger sameLetterCount3 = new AtomicInteger(0);
    public static final AtomicInteger sameLetterCount4 = new AtomicInteger(0);
    public static final AtomicInteger sameLetterCount5 = new AtomicInteger(0);

    public static final AtomicInteger sortedCount3 = new AtomicInteger(0);
    public static final AtomicInteger sortedCount4 = new AtomicInteger(0);
    public static final AtomicInteger sortedCount5 = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        // Генерация 100000 слов
        Random random = new Random();
        String[] texts = new String[100_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 3 + random.nextInt(3));
        }

        long startTs = System.currentTimeMillis();

        // Создаем и запускаем три потока для проверки критериев
        Thread palindromeThread = new Thread(() -> checkPalindromes(texts));
        Thread sameLetterThread = new Thread(() -> checkSameLetters(texts));
        Thread sortedThread = new Thread(() -> checkSortedLetters(texts));

        palindromeThread.start();
        sameLetterThread.start();
        sortedThread.start();

        // Ожидаем завершения всех потоков
        palindromeThread.join();
        sameLetterThread.join();
        sortedThread.join();

        long endTs = System.currentTimeMillis();

        // Выводим результаты
        printResults();
        System.out.println("Time: " + (endTs - startTs) + "ms");
    }

    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }

    public static boolean isPalindrome(String word) {
        int left = 0;
        int right = word.length() - 1;
        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static boolean isSameLetter(String word) {
        char first = word.charAt(0);
        for (int i = 1; i < word.length(); i++) {
            if (word.charAt(i) != first) {
                return false;
            }
        }
        return true;
    }

    public static boolean isSorted(String word) {
        for (int i = 1; i < word.length(); i++) {
            if (word.charAt(i) < word.charAt(i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static void checkPalindromes(String[] texts) {
        for (String text : texts) {
            if (isPalindrome(text)) {
                incrementCounter(palindromeCount3, palindromeCount4, palindromeCount5, text.length());
            }
        }
    }

    public static void checkSameLetters(String[] texts) {
        for (String text : texts) {
            if (isSameLetter(text)) {
                incrementCounter(sameLetterCount3, sameLetterCount4, sameLetterCount5, text.length());
            }
        }
    }

    public static void checkSortedLetters(String[] texts) {
        for (String text : texts) {
            if (isSorted(text)) {
                incrementCounter(sortedCount3, sortedCount4, sortedCount5, text.length());
            }
        }
    }

    public static void incrementCounter(AtomicInteger counter3, AtomicInteger counter4,
                                        AtomicInteger counter5, int length) {
        switch (length) {
            case 3:
                counter3.incrementAndGet();
                break;
            case 4:
                counter4.incrementAndGet();
                break;
            case 5:
                counter5.incrementAndGet();
                break;
        }
    }

    public static void printResults() {
        System.out.println("=== Палиндромы ===");
        System.out.println("Красивых слов с длиной 3: " + palindromeCount3.get() + " шт");
        System.out.println("Красивых слов с длиной 4: " + palindromeCount4.get() + " шт");
        System.out.println("Красивых слов с длиной 5: " + palindromeCount5.get() + " шт");

        System.out.println("\n=== Одна буква ===");
        System.out.println("Красивых слов с длиной 3: " + sameLetterCount3.get() + " шт");
        System.out.println("Красивых слов с длиной 4: " + sameLetterCount4.get() + " шт");
        System.out.println("Красивых слов с длиной 5: " + sameLetterCount5.get() + " шт");

        System.out.println("\n=== По возрастанию ===");
        System.out.println("Красивых слов с длиной 3: " + sortedCount3.get() + " шт");
        System.out.println("Красивых слов с длиной 4: " + sortedCount4.get() + " шт");
        System.out.println("Красивых слов с длиной 5: " + sortedCount5.get() + " шт");

        System.out.println("\n=== ИТОГО ===");
        int total3 = palindromeCount3.get() + sameLetterCount3.get() + sortedCount3.get();
        int total4 = palindromeCount4.get() + sameLetterCount4.get() + sortedCount4.get();
        int total5 = palindromeCount5.get() + sameLetterCount5.get() + sortedCount5.get();
        System.out.println("Всего красивых слов с длиной 3: " + total3 + " шт");
        System.out.println("Всего красивых слов с длиной 4: " + total4 + " шт");
        System.out.println("Всего красивых слов с длиной 5: " + total5 + " шт");
    }
}