package com.collegeconnect.config;

import com.collegeconnect.model.*;
import com.collegeconnect.repository.StoreItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
@RequiredArgsConstructor
public class StoreDataInitializer implements CommandLineRunner {

    private final StoreItemRepository itemRepository;

    @Override
    public void run(String... args) {
        if (itemRepository.count() > 0) {
            return; // Already initialized
        }

        // Physical Items
        createItem("College Hoodie", "Premium quality college branded hoodie",
                ItemCategory.PHYSICAL, 500, 20, false);
        createItem("Coding Pen Pack", "5 premium coding pens with grip",
                ItemCategory.PHYSICAL, 50, 100, false);
        createItem("Tech Mug", "Heat-sensitive coding-themed mug",
                ItemCategory.PHYSICAL, 150, 30, false);
        createItem("Laptop Sticker Pack", "10 awesome tech stickers",
                ItemCategory.PHYSICAL, 25, 200, false);

        // Privileges
        createItem("Tech Seminar Pass", "VIP access to exclusive tech talks",
                ItemCategory.PRIVILEGE, 200, 50, true);
        createItem("Class Leader Badge", "Be class leader for 1 month",
                ItemCategory.PRIVILEGE, 1000, 1, true);
        createItem("Mentor Session", "1-on-1 with senior developer",
                ItemCategory.PRIVILEGE, 300, 10, true);
        createItem("Project Showcase Spot", "Present your project at event",
                ItemCategory.PRIVILEGE, 500, 5, true);
        createItem("Early Registration", "Register first for next semester",
                ItemCategory.PRIVILEGE, 800, 3, true);

        // Power-Ups
        createItem("Double XP Booster", "2x coins for next 3 contests",
                ItemCategory.POWER_UP, 300, 99, false);
        createItem("Hint Master", "Get 3 hints for any coding problem",
                ItemCategory.POWER_UP, 150, 99, false);
        createItem("Time Freeze", "Extra 30 mins on next contest",
                ItemCategory.POWER_UP, 250, 99, false);
        createItem("Lucky Charm", "+10% chance of bonus coins",
                ItemCategory.POWER_UP, 100, 99, false);
        createItem("Triple Threat", "3x coins for 1 contest",
                ItemCategory.POWER_UP, 600, 50, false);

        // Digital Items
        createItem("Certificate of Excellence", "Digital achievement certificate",
                ItemCategory.DIGITAL, 100, 999, false);
        createItem("Premium Profile Badge", "Gold badge on your profile",
                ItemCategory.DIGITAL, 200, 999, false);
        createItem("Custom Profile Theme", "Unique profile appearance",
                ItemCategory.DIGITAL, 150, 999, false);

        System.out.println("✅ Store items initialized");
    }

    private void createItem(String name, String desc, ItemCategory category,
                            int price, int stock, boolean requiresApproval) {
        StoreItem item = StoreItem.builder()
                .name(name)
                .description(desc)
                .category(category)
                .price(price)
                .stock(stock)
                .isActive(true)
                .requiresApproval(requiresApproval)
                .build();
        itemRepository.save(item);
    }
}
