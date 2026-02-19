package com.cafe.cafeai.controller;

import com.cafe.cafeai.service.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:3000")
public class AIController {

    @Autowired
    private AIService aiService;

    @GetMapping("/recommend")
    public Map<String, Object> getRecommendation(
            @RequestParam String mood,
            @RequestParam String time) {
        return aiService.recommendDrink(mood, time);
    }

    @PostMapping("/custom-drink")
    public Map<String, Object> createCustomDrink(
            @RequestBody Map<String, Object> request) {
        @SuppressWarnings("unchecked")
        List<String> ingredients = (List<String>) request.get("ingredients");
        return aiService.generateCustomDrink(ingredients);
    }

    @GetMapping("/wait-time")
    public Map<String, Object> predictWaitTime(
            @RequestParam(defaultValue = "3") int queueLength) {
        return aiService.predictWaitTime(queueLength);
    }
}