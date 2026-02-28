package com.test.wordcount.model;

import java.util.Map;
import java.util.LinkedHashMap;

public class WordCounter {
    private String paragraph;
    // Usamos LinkedHashMap para mantener el orden de aparición de las palabras
    private Map<String, Integer> wordCounts;

    public WordCounter(String paragraph) {
        this.paragraph = paragraph;
        this.wordCounts = new LinkedHashMap<>();
    }

    // Getters y Setters
    public String getParagraph() { return paragraph; }
    public Map<String, Integer> getWordCounts() { return wordCounts; }
    public void setWordCounts(Map<String, Integer> wordCounts) { this.wordCounts = wordCounts; }
}