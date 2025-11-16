package com.example.analizator;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SentimentController {

    @GetMapping("/sentiment")
    public Map<String, String> analyze(@RequestParam String text) {
        // Простейший mock-анализ тональности
        String sentiment = text.toLowerCase().contains("good") ? "positive" : "neutral";
        return Collections.singletonMap("sentiment", sentiment);
    }
}