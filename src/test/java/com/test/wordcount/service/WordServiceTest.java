package com.test.wordcount.service;

import com.test.wordcount.model.WordCounter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class WordServiceTest {

    private WordService service;

    @BeforeEach
    void setUp() {
        service = new WordService();
    }

    @Test
    @DisplayName("Caso del Examen: Contar palabras correctamente")
    void testOfficialExample() {
        // Entrada: Modulo uno y modulo dos
        WordCounter counter = new WordCounter("Modulo uno y modulo dos");
        service.processParagraph(counter);

        Map<String, Integer> result = counter.getWordCounts();

        // Verificamos frecuencias según el ejemplo
        assertEquals(2, result.get("modulo"), "La palabra 'modulo' debe repetirse 2 veces");
        assertEquals(1, result.get("uno"));
        assertEquals(1, result.get("y"));
        assertEquals(1, result.get("dos"));
    }

    @Test
    @DisplayName("Flujo Alterno: Ignorar signos de puntuación")
    void testPunctuationAndCase() {
        // Caso con comas, puntos y mayúsculas mezcladas
        WordCounter counter = new WordCounter("Java, java y JAVA.");
        service.processParagraph(counter);

        Map<String, Integer> result = counter.getWordCounts();

        assertTrue(result.containsKey("java"));
        assertEquals(3, result.get("java"));
        assertEquals(1, result.get("y"));
    }

    @Test
    @DisplayName("Caso Límite: Párrafo vacío")
    void testEmptyInput() {
        WordCounter counter = new WordCounter("");
        service.processParagraph(counter);

        assertTrue(counter.getWordCounts().isEmpty());
    }
}