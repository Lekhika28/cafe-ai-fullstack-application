package com.cafe.cafeai.service;

import com.cafe.cafeai.entity.MenuItem;
import com.cafe.cafeai.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Override
    public void run(String... args) throws Exception {

        if (menuItemRepository.count() > 0) {
            System.out.println("📊 Menu items already exist. Skipping initialization.");
            return;
        }

        // Create menu items with Indian Rupee prices
        MenuItem item1 = MenuItem.builder()
                .name("Quantum Coffee")
                .category("Coffee")
                .description("AI-optimized temperature and brewing time")
                .price(299.00)
                .currency("₹")  // 👈 ADD THIS
                .calories(120)
                .isAvailable(true)
                .isAiGenerated(true)
                .popularity(85)
                .build();

        MenuItem item2 = MenuItem.builder()
                .name("Neural Latte")
                .category("Coffee")
                .description("Smart foam art with personalized design")
                .price(399.00)
                .currency("₹")  // 👈 ADD THIS
                .calories(180)
                .isAvailable(true)
                .isAiGenerated(true)
                .popularity(92)
                .build();

        MenuItem item3 = MenuItem.builder()
                .name("Hologram Tea")
                .category("Tea")
                .description("Interactive tea with projected visuals")
                .price(449.00)
                .currency("₹")  // 👈 ADD THIS
                .calories(90)
                .isAvailable(true)
                .isAiGenerated(true)
                .popularity(78)
                .build();

        MenuItem item4 = MenuItem.builder()
                .name("Cyber Smoothie")
                .category("Smoothie")
                .description("Nutrient-optimized blend using AI analysis")
                .price(529.00)
                .currency("₹")  // 👈 ADD THIS
                .calories(210)
                .isAvailable(true)
                .isAiGenerated(false)
                .popularity(65)
                .build();

        MenuItem item5 = MenuItem.builder()
                .name("Data Donut")
                .category("Dessert")
                .description("3D-printed donut with data pattern glaze")
                .price(249.00)
                .currency("₹")  // 👈 ADD THIS
                .calories(320)
                .isAvailable(true)
                .isAiGenerated(false)
                .popularity(88)
                .build();

        // Save all items
        menuItemRepository.save(item1);
        menuItemRepository.save(item2);
        menuItemRepository.save(item3);
        menuItemRepository.save(item4);
        menuItemRepository.save(item5);

        System.out.println("✅ Sample menu items created with Indian Rupee prices!");
    }
}