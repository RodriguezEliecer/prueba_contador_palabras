package com.test.wordcount.app;

import com.test.wordcount.model.WordCounter;
import com.test.wordcount.service.WordService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WordService service = new WordService();

        System.out.println("Inserte un párrafo:");
        String input = scanner.nextLine();

        WordCounter counter = new WordCounter(input);
        service.processParagraph(counter);

        System.out.println("Salida:");
        counter.getWordCounts().forEach((word, count) -> {
            System.out.println("   " + word + ": " + count);
        });

        scanner.close();
    }
}