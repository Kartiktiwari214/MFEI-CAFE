package com.mfeo.cafe.config;

import com.mfeo.cafe.entity.Category;
import com.mfeo.cafe.entity.Food;
import com.mfeo.cafe.repository.CategoryRepository;
import com.mfeo.cafe.repository.FoodRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
public class MenuDataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(MenuDataInitializer.class);
    private static final String VEG_FALLBACK = "/images/food/veg-fallback.svg";

    private final CategoryRepository categoryRepository;
    private final FoodRepository foodRepository;

    public MenuDataInitializer(CategoryRepository categoryRepository, FoodRepository foodRepository) {
        this.categoryRepository = categoryRepository;
        this.foodRepository = foodRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        seedCategory("SALAD", "salad", "Fresh pure-vegetarian salads & accompaniments", 1, List.of(
                item("Green Salad", "Fresh cucumber, tomato & crisp garden greens", "39.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/70/Indian_Vegetable_Salad.jpg/960px-Indian_Vegetable_Salad.jpg", false),
                item("Chilli Fry", "Spicy fried green chillies seasoned with salt & spices", "39.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/04/North_Indian_chole_bhature_with_pickled_chili%2C_onion_salad%2C_and_sweet_lassi_at_Manohar_Dairy_and_Restaurant_in_Bhopal%2C_India_01.jpg/960px-North_Indian_chole_bhature_with_pickled_chili%2C_onion_salad%2C_and_sweet_lassi_at_Manohar_Dairy_and_Restaurant_in_Bhopal%2C_India_01.jpg", false),
                item("Onion Salad", "Crisp onion rings tossed with lemon & chaat masala", "39.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4a/Kachumber.jpg/960px-Kachumber.jpg", false),
                item("Punjabi Salad", "Hearty chopped Punjabi vegetable salad", "59.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/12/Kachumber_Salad.JPG/960px-Kachumber_Salad.JPG", false)
        ));

        seedCategory("PAPAD", "papad", "Crispy roasted, fried & peri-peri papads", 2, List.of(
                item("Roasted Papad", "Light dry-roasted crispy lentil papad", "15.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4b/Roasted_Papad.JPG/960px-Roasted_Papad.JPG", false),
                item("Roasted Masala Papad", "Roasted papad topped with onion, tomato & masala", "25.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/97/Masala_Papad_2.jpg/960px-Masala_Papad_2.jpg", false),
                item("Fry Papad", "Golden crisp deep-fried papad", "19.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/94/Papad%2C_deep_fried.jpg/960px-Papad%2C_deep_fried.jpg", false),
                item("Fry Masala Papad", "Fried papad loaded with tangy onion-tomato topping", "25.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/29/Fried_Masala_Papad.jpg/960px-Fried_Masala_Papad.jpg", false),
                item("Peri Peri Papad", "Crispy papad dusted with zesty peri-peri spice", "25.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a5/Indian_Papadum.jpg/960px-Indian_Papadum.jpg", false),
                item("Peri Peri Masala Papad", "Peri-peri spiced papad with fresh masala veggies", "30.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4c/Masala_Papad_3.jpg/960px-Masala_Papad_3.jpg", false)
        ));

        seedCategory("RAITA", "raita", "Chilled yogurt raitas, lassi & masala chhaach", 3, List.of(
                item("Masala Chhaach", "Spiced cooling buttermilk with roasted cumin", "29.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8f/Masala_Buttermilk.JPG/960px-Masala_Buttermilk.JPG", false),
                item("Lassi", "Creamy chilled sweet Punjabi yogurt lassi", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9f/Lassi-MB53.jpg/960px-Lassi-MB53.jpg", false),
                item("Rajwadi Lassi", "Rich royal lassi topped with malai & dry fruits", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/af/Lassi_with_malai_and_barfi.jpg/960px-Lassi_with_malai_and_barfi.jpg", false),
                item("Raita", "Cool whisked curd seasoned with spices", "29.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/78/Cucumber-raita.jpg/960px-Cucumber-raita.jpg", false),
                item("Boondi Raita", "Spiced yogurt filled with crispy golden boondi", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/fb/Boondi_Raita.JPG/960px-Boondi_Raita.JPG", false)
        ));

        seedCategory("RICE", "rice", "Aromatic basmati rice, khichdi, pulav & veg biryani", 4, List.of(
                item("Steam Rice", "Fluffy steamed plain basmati rice", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/46/Steamed_White_Rice.jpg/960px-Steamed_White_Rice.jpg", false),
                item("Jeera Rice", "Fragrant basmati rice tempered with roasted cumin", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/5/5e/Jeera-rice.JPG/960px-Jeera-rice.JPG", false),
                item("Khichdi", "Comforting homestyle lentil and rice khichdi", "129.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9c/MoongDal_Khichdi.jpg/960px-MoongDal_Khichdi.jpg", false),
                item("Butter Khichdi", "Rich comforting khichdi finished with golden butter", "149.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9c/MoongDal_Khichdi.jpg/960px-MoongDal_Khichdi.jpg", false),
                item("Pulav", "Spiced vegetable pulav cooked with whole aromas", "129.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/75/Vegetable_Pulao.jpg/960px-Vegetable_Pulao.jpg", false),
                item("Fried Rice", "Wok-tossed pure veg fried rice with crisp veggies", "129.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/79/Vegetable_Fried_Rice.jpg/960px-Vegetable_Fried_Rice.jpg", false),
                item("Veg Biryani", "Fragrant layered pure veg biryani with spices", "129.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/ca/Vegetable_Biryani_001.JPG/960px-Vegetable_Biryani_001.JPG", true)
        ));

        seedCategory("BREAD & PARATHA", "bread-paratha", "Freshly griddled rotis & stuffed Indian parathas", 5, List.of(
                item("Roti", "Soft whole wheat tawa roti", "8.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/91/Chapati-1.jpg/960px-Chapati-1.jpg", false),
                item("Butter Roti", "Whole wheat tawa roti brushed with butter", "10.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/29/Butter_Naan_2.jpg/960px-Butter_Naan_2.jpg", false),
                item("Plain Paratha", "Flaky golden whole wheat tawa paratha", "19.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/41/Lachha-paratha.jpg/960px-Lachha-paratha.jpg", false),
                item("Aloo Paratha", "Classic spiced mashed-potato stuffed paratha", "29.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/e/ea/Aloo_Paratha.jpg/960px-Aloo_Paratha.jpg", true),
                item("Sev Paratha", "Indori-style crunchy spiced sev stuffed paratha", "39.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c3/Stuffed_paratha_%283245707066%29.jpg/960px-Stuffed_paratha_%283245707066%29.jpg", false),
                item("Pyaz Paratha", "Crisp spiced onion stuffed whole-wheat paratha", "39.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/0b/Paratha_is_a_dough_fried_flatbread_native_to_India_and_Pakistan.jpg/960px-Paratha_is_a_dough_fried_flatbread_native_to_India_and_Pakistan.jpg", false),
                item("Paneer Paratha", "Soft paratha generously stuffed with spiced paneer", "49.00", "https://upload.wikimedia.org/wikipedia/commons/3/3f/Awadhi_palak_paneer_paratha_dahi.jpg", false),
                item("Mix Paratha", "Mixed vegetable & spice stuffed tawa paratha", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/72/Paratha_with_Dal_%26_Vegetables.png/960px-Paratha_with_Dal_%26_Vegetables.png", false),
                item("Aloo Pyaz Paratha", "Hearty potato & onion stuffed paratha", "39.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/85/Aloo_Paratha_%2896238%29.jpg/960px-Aloo_Paratha_%2896238%29.jpg", false),
                item("Aloo Sev Paratha", "Potato and Indori sev stuffed paratha", "39.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/92/Aloo_Paratha_with_Sabzi.jpg/960px-Aloo_Paratha_with_Sabzi.jpg", false),
                item("Cheese Paratha", "Melted cheese stuffed golden crispy paratha", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7e/Paratha_is_a_dough_fried_flatbread_of_India_and_Pakistan.jpg/960px-Paratha_is_a_dough_fried_flatbread_of_India_and_Pakistan.jpg", false),
                item("Paneer Cheese Paratha", "Loaded paneer and melted cheese stuffed paratha", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/db/Paratha_stuffed_with_Moong_Dal_in_North_India.jpg/960px-Paratha_stuffed_with_Moong_Dal_in_North_India.jpg", false),
                item("Aloo Cheese Paratha", "Spiced potato paratha filled with gooey cheese", "59.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/46/Aloo_paratha_served_with_daal%2C_curd_and_achar.jpg/960px-Aloo_paratha_served_with_daal%2C_curd_and_achar.jpg", false),
                item("MFEO Special Paratha", "House signature loaded pure veg stuffed paratha", "89.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/02/Paratha_Sabji_MA01.jpg/960px-Paratha_Sabji_MA01.jpg", false),
                item("Extra Cheese", "Add extra melted vegetarian cheese topping", "30.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d6/Crunchy_Hot_Cheese_de_Pizza_Hut.jpg/960px-Crunchy_Hot_Cheese_de_Pizza_Hut.jpg", false)
        ));

        seedCategory("MAIN COURSE", "main-course", "Homestyle & rich Indian pure vegetarian curries", 6, List.of(
                item("Bhindi Masala", "Stir-fried okra tossed with onions & spices", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/22/Bhindi_Masala.jpg/960px-Bhindi_Masala.jpg", false),
                item("Bhindi Do Pyaza", "Okra cooked with double caramelized onions", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c0/Bharvan_Bhindi_or_Masala_Bhindi.jpg/960px-Bharvan_Bhindi_or_Masala_Bhindi.jpg", false),
                item("Jeera Aloo", "Classic cumin-tempered baby potato sabzi", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7b/Jeera_aloo.jpg/960px-Jeera_aloo.jpg", false),
                item("Aloo Masala", "Spiced potato curry cooked in homestyle gravy", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/dd/Aalu_Jeera.jpg/960px-Aalu_Jeera.jpg", false),
                item("Aloo Matar Masala", "Potatoes and green peas in spiced tomato gravy", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/94/Aloo_Matar.JPG/960px-Aloo_Matar.JPG", false),
                item("Sev Tamatar", "Signature Malwa tangy tomato curry topped with crisp sev", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/43/Sev_tameta_nu_shak.jpg/960px-Sev_tameta_nu_shak.jpg", true),
                item("Dahi Sev", "Tangy spiced curd curry topped with crunchy sev", "139.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/5/55/Cucumber_and_Tomato_Raita.jpg/960px-Cucumber_and_Tomato_Raita.jpg", false),
                item("Mix Veg", "Assorted seasonal vegetables cooked in aromatic masala", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e3/Mix_veg.jpg/960px-Mix_veg.jpg", false),
                item("Paneer Masala", "Fresh cottage cheese cubes in rich spiced gravy", "219.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/6/6f/Paneer_Butter_Masala_2.jpg/960px-Paneer_Butter_Masala_2.jpg", false),
                item("Butter Paneer Masala", "Creamy buttery tomato-cashew paneer delicacy", "219.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7e/Paneer_Butter_Masala_3.jpg/960px-Paneer_Butter_Masala_3.jpg", true),
                item("Kadhai Paneer", "Paneer & bell peppers tossed in bold kadhai spices", "219.00", "https://upload.wikimedia.org/wikipedia/commons/d/d9/Kadhai_paneer_%28paneer_shimlamirch%29.jpg", false)
        ));

        seedCategory("DAL", "dal", "Tempered yellow lentils & comforting Indian dals", 7, List.of(
                item("Dal Fry", "Classic yellow lentils simmered with onion-tomato masala", "199.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/09/Dal_Fry.JPG/960px-Dal_Fry.JPG", false),
                item("Butter Dal Jeera", "Smooth lentils finished with butter & roasted jeera", "129.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/9c/Dal_Fry_with_Garlic_Tadka.jpg/960px-Dal_Fry_with_Garlic_Tadka.jpg", false),
                item("Dal Tadka", "Aromatic yellow dal finished with sizzling spiced tadka", "139.00", "https://upload.wikimedia.org/wikipedia/commons/0/0f/Tadka_Daal_%28Indian_lentil_curry%29.jpg", false)
        ));

        seedCategory("COMBO & THALI", "combo-thali", "Value Indian meal combos & wholesome pure veg thalis", 8, List.of(
                item("Seasonal Veg (4 Roti + 2 Paratha)", "Fresh seasonal vegetable sabzi served with 4 roti & 2 paratha", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/31/Roti_with_Bhindi_Masala_and_Cucumber_Salad.jpg/960px-Roti_with_Bhindi_Masala_and_Cucumber_Salad.jpg", false),
                item("Dal Fry + Rice", "Wholesome dal fry paired with steamed basmati rice", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/16/Dal_Fry_Tadka%2C_Cumin_Rice%2C_Roasted_Papad_on_the_side.jpg/960px-Dal_Fry_Tadka%2C_Cumin_Rice%2C_Roasted_Papad_on_the_side.jpg", false),
                item("Dal Fry (4 Roti + 2 Paratha)", "Comforting dal fry served with 4 roti & 2 paratha", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/2f/Vegetarian_thali-MA08.jpg/960px-Vegetarian_thali-MA08.jpg", false),
                item("Sev Tamatar (4 Roti + 2 Paratha)", "Tangy sev tamatar curry with 4 roti & 2 paratha", "69.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/e/e7/Vegetarian_Thali_3.jpg/960px-Vegetarian_Thali_3.jpg", false),
                item("Butter Paneer Masala (4 Roti + 2 Paratha)", "Rich butter paneer masala with 4 roti & 2 paratha", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a0/North_Indian_lunch_plate_with_paneer_butter_masala%2C_steamed_basmati_rice%2C_roasted_papad%2C_and_salad_in_India_01.jpg/960px-North_Indian_lunch_plate_with_paneer_butter_masala%2C_steamed_basmati_rice%2C_roasted_papad%2C_and_salad_in_India_01.jpg", false),
                item("Regular Thali (4 Roti + Dal + Rice + Sabji)", "Complete homestyle vegetarian thali meal", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7e/Indian_Vegetarian_Thali.jpg/960px-Indian_Vegetarian_Thali.jpg", false),
                item("Special Thali (Butter Roti + Dal + Sabji + Salad + Papad + Butter Milk)", "Grand feast thali with butter roti, dal, sabji, salad, papad & chhaach", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8b/North_Indian_Vegetarian_Thali-MB51.jpg/960px-North_Indian_Vegetarian_Thali-MB51.jpg", true)
        ));

        seedCategory("BREAKFAST", "breakfast", "Fresh morning tea, coffee, toast & healthy breakfast", 9, List.of(
                item("Chai", "Hot freshly brewed Indian masala chai", "10.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/04/Masala_Chai.JPG/960px-Masala_Chai.JPG", false),
                item("Black Tea", "Refreshing hot classic black tea", "10.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8a/Cup_of_black_tea.JPG/960px-Cup_of_black_tea.JPG", false),
                item("Coffee", "Warm aromatic brewed cafe coffee", "20.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/24/Espresso_Coffee_01.jpg/960px-Espresso_Coffee_01.jpg", false),
                item("Bread Butter", "Fresh soft bread slices layered with creamy butter", "29.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/49/Toast_Sandwich.jpg/960px-Toast_Sandwich.jpg", false),
                item("Toasted Bread", "Crisp golden toasted bread served warm", "29.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/de/An_image_of_a_toast_sandwich%2C_shot_from_the_side.jpg/960px-An_image_of_a_toast_sandwich%2C_shot_from_the_side.jpg", false),
                item("Hot Milk", "Steaming glass of pure fresh warm milk", "25.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a5/Glass_of_Milk_%2833657535532%29.jpg/960px-Glass_of_Milk_%2833657535532%29.jpg", false),
                item("Oats", "Wholesome warm cooked oats breakfast bowl", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/6/68/Oatmeal_porridge_with_fruits.jpg/960px-Oatmeal_porridge_with_fruits.jpg", false)
        ));

        seedCategory("MAGGI", "maggi", "Hot & spicy cafe-style Maggi bowls", 10, List.of(
                item("Plain Maggi", "Classic hot piping masala Maggi noodles", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/42/Veg_Maggi.jpg/960px-Veg_Maggi.jpg", true),
                item("Butter Maggi", "Masala Maggi enriched with melting butter", "69.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/02/Veg_Maggi_2.jpg/960px-Veg_Maggi_2.jpg", false),
                item("Peri Peri Maggi", "Fiery peri-peri seasoned Maggi bowl", "69.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/37/Veg_Maggi_3.jpg/960px-Veg_Maggi_3.jpg", false),
                item("Vegetable Maggi", "Loaded with fresh crunchy sautéed vegetables", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7f/Vegetable_Maggi_2.jpg/960px-Vegetable_Maggi_2.jpg", false),
                item("Corn Maggi", "Sweet golden corn kernels tossed in masala Maggi", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/70/Vegetable_Maggi_3.jpg/960px-Vegetable_Maggi_3.jpg", false),
                item("Cheese Maggi", "Creamy Maggi topped generously with melted cheese", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/97/Veg_maggi_with_masala_chai.jpg/960px-Veg_maggi_with_masala_chai.jpg", false),
                item("MFEO Special Maggi", "Signature veg, corn & cheese loaded special Maggi", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7f/Vegetable_Maggi_2.jpg/960px-Vegetable_Maggi_2.jpg", false)
        ));

        seedCategory("JUICE & SHAKE", "juice-shake", "Refreshing coolers, cold coffee & thick milkshakes", 11, List.of(
                item("Banana Shake", "Creamy chilled fresh banana milkshake", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/41/Banana_Milkshake.jpg/960px-Banana_Milkshake.jpg", false),
                item("Chocolate Shake", "Thick velvety dark chocolate milkshake", "99.00", "https://upload.wikimedia.org/wikipedia/commons/a/a8/Chocolate_milkshake.jpg", false),
                item("KitKat Shake", "Crunchy chocolate wafer blended thick shake", "159.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/1c/Vegan_milkshake_at_Toothsome_Chocolate_Emporium.jpg/960px-Vegan_milkshake_at_Toothsome_Chocolate_Emporium.jpg", false),
                item("Oreo Shake", "Chilled Oreo cookie & cream thick milkshake", "129.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c3/Oreo_milkshake_-_Creperie_Doux_Sourire_2025-05-03.jpg/960px-Oreo_milkshake_-_Creperie_Doux_Sourire_2025-05-03.jpg", false),
                item("Cold Coffee", "Frothy chilled cafe cold coffee", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/6/6c/Homemade_Cold_Coffee%28Indian_Style%29-_Kolkata.jpg/960px-Homemade_Cold_Coffee%28Indian_Style%29-_Kolkata.jpg", true),
                item("Lemon Water", "Zesty refreshing chilled nimbu pani", "19.00", "https://upload.wikimedia.org/wikipedia/commons/2/28/LemonadeJuly2006.JPG", false)
        ));

        seedCategory("BURGER", "burger", "Crispy 100% vegetarian aloo & paneer burgers", 12, List.of(
                item("Aloo Tikki Burger", "Crispy spiced potato patty with fresh veggies & sauces", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/81/Veggie_burger_on_plate_%28Unsplash%29.jpg/960px-Veggie_burger_on_plate_%28Unsplash%29.jpg", false),
                item("Cheese Aloo Tikki Burger", "Aloo tikki veggie burger layered with melted cheese", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/41/The_ultimate_veggie_burger.jpg/960px-The_ultimate_veggie_burger.jpg", false),
                item("Paneer Tikki Burger", "Golden grilled paneer patty pure veg burger", "89.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/82/Caffine_Rush_Smoothie_and_Achari_Paneer_Burger_-_The_Honeyed_Tale_Cafe%2C_Vadodara_-_04.jpg/960px-Caffine_Rush_Smoothie_and_Achari_Paneer_Burger_-_The_Honeyed_Tale_Cafe%2C_Vadodara_-_04.jpg", false),
                item("Cheese Paneer Tikki Burger", "Crispy paneer burger loaded with rich cheese slice", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/0/05/Fancy_Veggie_Burger_and_Fries_-_Joe%27s_Burger_House_2024-07-07.jpg/960px-Fancy_Veggie_Burger_and_Fries_-_Joe%27s_Burger_House_2024-07-07.jpg", false),
                item("MFEO Special Burger", "Double-layered pure vegetarian house signature burger", "149.00", "https://upload.wikimedia.org/wikipedia/commons/c/c8/Monstrous_Veggie_Burger.jpg", true),
                item("Extra Cheese", "Add extra melted vegetarian cheese layer", "30.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d6/Crunchy_Hot_Cheese_de_Pizza_Hut.jpg/960px-Crunchy_Hot_Cheese_de_Pizza_Hut.jpg", false)
        ));

        seedCategory("SNACKS", "snacks", "Crispy baked samosas, nachos, fries & chaat", 13, List.of(
                item("Nachos", "Crunchy tortilla chips served with tangy salsa dip", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/79/The_Beanery_Nachos.jpg/960px-The_Beanery_Nachos.jpg", false),
                item("Cheese Nachos", "Crispy nachos drizzled with warm melted cheese sauce", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/87/Nachos-cheese.jpg/960px-Nachos-cheese.jpg", false),
                item("French Fries", "Golden salted crispy potato french fries", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/95/Plate_of_chips_at_the_Chalet_Cafe%2C_Cowfold%2C_West_Sussex%2C_England.jpg/960px-Plate_of_chips_at_the_Chalet_Cafe%2C_Cowfold%2C_West_Sussex%2C_England.jpg", false),
                item("Baked Samosa", "Flaky oven-baked pure veg spiced potato samosa", "25.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/aa/Samosa_13.jpg/960px-Samosa_13.jpg", false),
                item("Cheese Baked Samosa", "Baked samosa stuffed & topped with melted cheese", "49.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/e/ed/Samosa_4.jpg/960px-Samosa_4.jpg", false),
                item("Cheese Mayo Baked Samosa", "Baked samosa loaded with creamy veg mayo & cheese", "69.00", "https://upload.wikimedia.org/wikipedia/commons/9/95/Samosa_with_sweet_chutney.jpg", false),
                item("Peanut Chaat", "Roasted masala peanuts tossed with onion, tomato & lemon", "69.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/26/Peanut_Salad.jpg/960px-Peanut_Salad.jpg", false)
        ));

        seedCategory("PIZZA", "pizza", "Freshly baked pure-veg cheesy pizzas", 14, List.of(
                item("Onion Cheese Pizza", "Crisp onion rings over mozzarella & herb tomato base", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a1/Vegetarian_pizza%2C_Iran.jpg/960px-Vegetarian_pizza%2C_Iran.jpg", false),
                item("Capsicum Cheese Pizza", "Fresh green capsicum & melted mozzarella cheese pizza", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/3f/Vegetarian_pizza.jpg/960px-Vegetarian_pizza.jpg", false),
                item("Margherita Cheese Pizza", "Classic rich tomato sauce & bubbling mozzarella cheese", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/d4/Margherita_Originale.JPG/960px-Margherita_Originale.JPG", false),
                item("Corn Cheese Pizza", "Sweet golden corn & extra mozzarella pizza", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/81/Corn_and_cheese_pizza.jpg/960px-Corn_and_cheese_pizza.jpg", false),
                item("Tomato Cheese Pizza", "Juicy fresh tomato slices with melted cheese", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/de/Margherita_pizza_on_plate.jpg/960px-Margherita_pizza_on_plate.jpg", false),
                item("Vegetable Cheese Pizza", "Loaded garden onion, capsicum, corn & tomato veg pizza", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/7/7e/Vegetarian_Pizza.jpg/960px-Vegetarian_Pizza.jpg", false),
                item("Paneer Cheese Pizza", "Spiced paneer cubes with onion, capsicum & mozzarella", "149.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/c6/Paneer_Tikka_Pizza.jpg/960px-Paneer_Tikka_Pizza.jpg", true),
                item("MFEO Special Pizza", "Chef signature fully loaded pure vegetarian pizza", "189.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/1/17/Malai_Paneer_Pizza_from_India.jpg/960px-Malai_Paneer_Pizza_from_India.jpg", false),
                item("Extra Cheese", "Add extra melted vegetarian mozzarella topping", "30.00", "https://upload.wikimedia.org/wikipedia/commons/5/5f/Cheese_Pizza_1.0.jpg", false)
        ));

        seedCategory("SANDWICH", "sandwich", "Toasted & grilled pure-vegetarian cafe sandwiches", 15, List.of(
                item("Masala Sandwich", "Spiced mashed potato masala grilled sandwich", "49.00", "https://upload.wikimedia.org/wikipedia/commons/f/f6/Vegetable_Sandwich_Mumbai-Style.jpg", false),
                item("Vegetable Sandwich", "Fresh cucumber, tomato & onion crisp veg sandwich", "59.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/b/bb/Vegetable_Sandwich.jpg/960px-Vegetable_Sandwich.jpg", false),
                item("Corn Sandwich", "Sweet corn & herb seasoned creamy veg sandwich", "69.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/a5/Corn_veg_sandwich_%282026%29.jpg/960px-Corn_veg_sandwich_%282026%29.jpg", false),
                item("Cheese Masala Sandwich", "Spiced masala potato grilled sandwich with cheese", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/95/Vegetable_Sandwich_-_Kolkata_2013-09-24_3218.JPG/960px-Vegetable_Sandwich_-_Kolkata_2013-09-24_3218.JPG", false),
                item("Cheese Chutney Sandwich", "Mint coriander chutney & melted cheese toast", "79.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/4e/B-right-on_%28vegan%29_sandwich_-_Social_Board_2025-04-01.jpg/960px-B-right-on_%28vegan%29_sandwich_-_Social_Board_2025-04-01.jpg", false),
                item("Cheese Corn Sandwich", "Golden sweet corn & gooey melted cheese grilled toast", "99.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/39/Corn_cheese_Sandwich.jpg/960px-Corn_cheese_Sandwich.jpg", false),
                item("Paneer Cheese Sandwich", "Spiced paneer & cheese grilled club sandwich", "119.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/b/b5/Paneer_Tikka_Sandwich_at_New_Diamond_Agra_Stall.jpg/960px-Paneer_Tikka_Sandwich_at_New_Diamond_Agra_Stall.jpg", false),
                item("Pizza Sandwich", "Italian pizza herbs, veggies & molten cheese sandwich", "99.00", "https://upload.wikimedia.org/wikipedia/commons/8/89/Grilled_cheese_sandwich.jpg", false),
                item("Paneer Sandwich", "Freshly grilled spiced paneer pure veg sandwich", "89.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/88/Paneer_Tikka_Snadwich_-_Wagh_Bakri_Tea_Lounge%2C_Vadodara_-_06.jpg/960px-Paneer_Tikka_Snadwich_-_Wagh_Bakri_Tea_Lounge%2C_Vadodara_-_06.jpg", false),
                item("MFEO Special Sandwich", "Triple-layer signature cafe veg cheese sandwich", "129.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/cc/Vegetable_Sandwich_2.jpg/960px-Vegetable_Sandwich_2.jpg", true),
                item("Extra Cheese", "Add extra melted vegetarian cheese slice", "30.00", "https://thumb.wikimedia.org/wikipedia/commons/thumb/3/3c/Grilled_Cheese_Sandwich_%2816938984390%29.jpg/960px-Grilled_Cheese_Sandwich_%2816938984390%29.jpg", false)
        ));
        log.info("MFEO menu ready: {} categories and {} pure-vegetarian items verified.",
                categoryRepository.count(), foodRepository.count());
    }

    private void seedCategory(String name, String slug, String description, int order, List<FoodSeed> items) {
        Category category = categoryRepository.findBySlug(slug).orElseGet(() ->
                categoryRepository.save(new Category(name, slug, description, order)));

        category.setName(name);
        category.setDescription(description);
        category.setDisplayOrder(order);
        Category savedCategory = categoryRepository.save(category);

        int itemOrder = 1;
        for (FoodSeed seed : items) {
            final int currentOrder = itemOrder++;
            Food food = foodRepository.findByCategoryIdAndNameIgnoreCase(savedCategory.getId(), seed.name())
                    .orElseGet(() -> new Food(
                            seed.name(),
                            seed.description(),
                            new BigDecimal(seed.price()),
                            seed.imageUrl(),
                            VEG_FALLBACK,
                            seed.popular(),
                            currentOrder,
                            savedCategory
                    ));

            food.setDescription(seed.description());
            food.setPrice(new BigDecimal(seed.price()));
            food.setImageUrl(seed.imageUrl());
            food.setFallbackImageUrl(VEG_FALLBACK);
            food.setPopular(seed.popular());
            food.setAvailable(true);
            food.setVegetarian(true);
            food.setDisplayOrder(currentOrder);
            food.setCategory(savedCategory);
            foodRepository.save(food);
        }
    }

    private FoodSeed item(String name, String description, String price, String imageUrl, boolean popular) {
        return new FoodSeed(name, description, price, imageUrl, popular);
    }

    private record FoodSeed(String name, String description, String price, String imageUrl, boolean popular) {
    }
}
