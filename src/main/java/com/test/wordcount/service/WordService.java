package com.test.wordcount.service;

import com.test.wordcount.model.WordCounter;
import java.util.Map;

public class WordService {

    public void processParagraph(WordCounter counter) {
        if (counter.getParagraph() == null || counter.getParagraph().isEmpty()) return;

        // 1. Limpieza: Minúsculas y quitar signos de puntuación
        String cleanText = counter.getParagraph().toLowerCase()
                .replaceAll("[^a-záéíóúñ0-9 ]", "");

        // 2. Separar por espacios
        String[] words = cleanText.split("\\s+");

        Map<String, Integer> counts = counter.getWordCounts();

        // 3. Conteo de frecuencias
        for (String word : words) {
            if (!word.isEmpty()) {
                counts.put(word, counts.getOrDefault(word, 0) + 1);
            }
        }
    }
}