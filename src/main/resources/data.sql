-- ==============================================================================
-- MFEO Cafe & Restaurant - Reference MySQL 8 Database Seed & Schema Script
-- Note: Startup seeding is also performed idempotently by MenuDataInitializer.
-- ==============================================================================

CREATE DATABASE IF NOT EXISTS mfeo_cafe_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE mfeo_cafe_db;

INSERT IGNORE INTO categories (name, slug, description, display_order, created_at, updated_at) VALUES
('SALAD', 'salad', 'Fresh pure-vegetarian salads & accompaniments', 1, NOW(), NOW()),
('PAPAD', 'papad', 'Crispy roasted, fried & peri-peri papads', 2, NOW(), NOW()),
('RAITA', 'raita', 'Chilled yogurt raitas, lassi & masala chhaach', 3, NOW(), NOW()),
('RICE', 'rice', 'Aromatic basmati rice, khichdi, pulav & veg biryani', 4, NOW(), NOW()),
('BREAD & PARATHA', 'bread-paratha', 'Freshly griddled rotis & stuffed Indian parathas', 5, NOW(), NOW()),
('MAIN COURSE', 'main-course', 'Homestyle & rich Indian pure vegetarian curries', 6, NOW(), NOW()),
('DAL', 'dal', 'Tempered yellow lentils & comforting Indian dals', 7, NOW(), NOW()),
('COMBO & THALI', 'combo-thali', 'Value Indian meal combos & wholesome pure veg thalis', 8, NOW(), NOW()),
('BREAKFAST', 'breakfast', 'Fresh morning tea, coffee, toast & healthy breakfast', 9, NOW(), NOW()),
('MAGGI', 'maggi', 'Hot & spicy cafe-style Maggi bowls', 10, NOW(), NOW()),
('JUICE & SHAKE', 'juice-shake', 'Refreshing coolers, cold coffee & thick milkshakes', 11, NOW(), NOW()),
('BURGER', 'burger', 'Crispy 100% vegetarian aloo & paneer burgers', 12, NOW(), NOW()),
('SNACKS', 'snacks', 'Crispy baked samosas, nachos, fries & chaat', 13, NOW(), NOW()),
('PIZZA', 'pizza', 'Freshly baked pure-veg cheesy pizzas', 14, NOW(), NOW()),
('SANDWICH', 'sandwich', 'Toasted & grilled pure-vegetarian cafe sandwiches', 15, NOW(), NOW());
