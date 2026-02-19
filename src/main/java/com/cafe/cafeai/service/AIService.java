package com.cafe.cafeai.service;

import com.cafe.cafeai.entity.MenuItem;
import com.cafe.cafeai.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AIService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    private final Random random = new Random();

    // ========== AI DRINK RECOMMENDATION ==========
    public Map<String, Object> recommendDrink(String mood, String timeOfDay) {
        Map<String, Object> recommendation = new HashMap<>();
        String drink;
        String reason;

        // Fix: Correct the if-else syntax
        if (mood.equalsIgnoreCase("ENERGETIC") || mood.equalsIgnoreCase("TIRED")) {
            if (timeOfDay.equalsIgnoreCase("MORNING")) {
                drink = "☕ Quantum Espresso | Triple-shot | ₹349";
                reason = "Perfect start to your morning!";
            } else {
                drink = "⚡ Neural Latte | Extra shot | ₹399";
                reason = "Quick energy boost!";
            }
        } else if (mood.equalsIgnoreCase("RELAXED") || mood.equalsIgnoreCase("CALM")) {
            drink = "🍵 Zen Tea | Chamomile blend | ₹249";
            reason = "Stay relaxed and focused";
        } else if (mood.equalsIgnoreCase("SOCIAL") || mood.equalsIgnoreCase("HAPPY")) {
            drink = "✨ Hologram Matcha | Interactive foam art | ₹499";
            reason = "Perfect for sharing!";
        } else {
            drink = "🤖 AI Special | Chef's recommendation | ₹349";
            reason = "Our AI thinks you'll love this!";
        }

        recommendation.put("drink", drink);
        recommendation.put("reason", reason);
        recommendation.put("mood", mood);
        recommendation.put("time", timeOfDay);
        recommendation.put("confidence", 85 + random.nextInt(15));

        return recommendation;
    }

    // ========== CUSTOM DRINK GENERATOR ==========
    public Map<String, Object> generateCustomDrink(List<String> ingredients) {
        Map<String, Object> customDrink = new HashMap<>();

        String[] prefixes = {"Cyber", "Neural", "Quantum", "Digital", "AI"};
        String[] suffixes = {"Fusion", "Blend", "Elixir", "Wave", "Brew"};

        String name = prefixes[random.nextInt(prefixes.length)] + " " +
                suffixes[random.nextInt(suffixes.length)];

        double price = 349 + (ingredients.size() * 50);  // Base price ₹349 + ₹50 per ingredient

        customDrink.put("name", name);
        customDrink.put("ingredients", ingredients);
        customDrink.put("price", String.format("%.2f", price));
        customDrink.put("currency", "₹");
        customDrink.put("prepTime", 3 + ingredients.size());
        customDrink.put("calories", 120 + (ingredients.size() * 30));

        return customDrink;
    }

    // ========== WAIT TIME PREDICTION ==========
    public Map<String, Object> predictWaitTime(int queueLength) {
        Map<String, Object> prediction = new HashMap<>();

        int baseTime = 3; // minutes per order
        int estimatedTime = baseTime + (queueLength * 2);
        int optimizedTime = (int)(estimatedTime * 0.8); // AI optimization reduces time by 20%

        prediction.put("queueLength", queueLength);
        prediction.put("estimatedMinutes", estimatedTime);
        prediction.put("optimizedMinutes", optimizedTime);
        prediction.put("message", optimizedTime <= 5 ?
                "Quick wait! Order now!" :
                "Moderate wait. We'll notify you!");

        return prediction;
    }

    // ========== GET POPULAR ITEMS ==========
    public List<MenuItem> getPopularItems() {
        return menuItemRepository.findByPopularityGreaterThanEqual(50);
    }
}