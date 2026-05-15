package com.karunada.vanya.utils;

import com.karunada.vanya.models.WildlifeAnimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Offline-ready local data for Wildlife Wiki
 * No internet needed — stored in app memory
 */
public class WildlifeDataHelper {

    public static List<WildlifeAnimal> getAllAnimals() {
        List<WildlifeAnimal> list = new ArrayList<>();

        list.add(new WildlifeAnimal("1", "Bengal Tiger", "ಹುಲಿ", "Panthera tigris tigris",
                "🐅", "MAMMAL", "ENDANGERED",
                "The Bengal Tiger is Karnataka's most iconic predator. Found in Bandipur, Nagarhole, and BRT sanctuaries, Karnataka has over 500 tigers — one of the highest in India.",
                "Apex predator that controls deer and wild boar populations, maintaining the ecological balance of the forest.",
                "Dense forests, grasslands, near water bodies",
                "A tiger's roar can be heard up to 3 km away. They can leap 10 metres in a single bound!",
                220, 15, 500));

        list.add(new WildlifeAnimal("2", "Black Panther", "ಕಪ್ಪು ಚಿರತೆ", "Panthera pardus fusca",
                "🐆", "MAMMAL", "VULNERABLE",
                "Not a separate species — the Black Panther is a melanistic Indian Leopard. Kabini forest is one of the few places in the world where this rare beauty is regularly spotted.",
                "Controls deer and wild boar, prevents overgrazing that destroys the forest understory.",
                "Dense forests, hilly terrain, near rivers — Kabini, Nagarhole",
                "Melanism is caused by a recessive gene. Only 1 in 10 leopards in Kabini has this trait!",
                50, 14, 200));

        list.add(new WildlifeAnimal("3", "Asian Elephant", "ಆನೆ", "Elephas maximus",
                "🐘", "MAMMAL", "ENDANGERED",
                "Karnataka is home to over 6,000 Asian Elephants — the largest population in India. They are sacred in Karnataka culture and essential to forest health.",
                "Elephants are 'ecosystem engineers' — they create clearings, spread seeds, and dig waterholes used by hundreds of species.",
                "Forests, grasslands, river valleys — Nagarhole, Bandipur, Kabini",
                "An elephant can smell water from 20 km away. They mourn their dead and have been observed returning to bones of deceased relatives.",
                5000, 70, 6000));

        list.add(new WildlifeAnimal("4", "Malabar Pied Hornbill", "ಮಲಬಾರ್ ಕಾಳಿಂಗ", "Anthracoceros coronatus",
                "🦅", "BIRD", "ENDEMIC",
                "The Malabar Pied Hornbill is endemic to the Western Ghats. Its loud calls echo through the Karnataka forests. It nests inside tree cavities.",
                "Crucial seed disperser — Hornbills swallow large fruits whole and deposit seeds far from the parent tree, regenerating the forest.",
                "Western Ghats, moist deciduous forests — Kodagu, Shivamogga",
                "The female seals herself inside a tree hole using mud and droppings while incubating eggs. The male feeds her through a tiny slit for months!",
                3, 35, 2000));

        list.add(new WildlifeAnimal("5", "Indian Leopard", "ಚಿರತೆ", "Panthera pardus fusca",
                "🐈", "MAMMAL", "VULNERABLE",
                "The Indian Leopard is the most adaptable big cat in Karnataka. It can survive in forest fringes and is often the cause of human-wildlife conflict near villages.",
                "Keeps populations of langur, deer, and rodents in check — preventing crop damage by controlling their numbers naturally.",
                "Forest edges, rocky terrain, near villages — all forest districts of Karnataka",
                "Leopards can carry prey heavier than themselves up into trees to protect it from tigers and hyenas.",
                65, 12, 1800));

        list.add(new WildlifeAnimal("6", "Sandalwood Tree", "ಶ್ರೀಗಂಧ", "Santalum album",
                "🌳", "FLORA", "PROTECTED",
                "Karnataka's state tree, Sandalwood is a hemi-parasitic plant that attaches to the roots of host trees. India supplies 90% of world's sandalwood, mostly from Karnataka.",
                "Supports biodiversity by hosting fungi, insects, and birds. Its flowers are important nectar sources for native bees.",
                "Dry deciduous forests — Mysuru, Chamarajanagara, Tumakuru",
                "Sandalwood trees take 15–30 years to develop fragrant heartwood. The wood remains fragrant for decades even after cutting!",
                0, 100, 0));

        list.add(new WildlifeAnimal("7", "Indian Gaur", "ಕಾಡೆಮ್ಮೆ", "Bos gaurus",
                "🐂", "MAMMAL", "VULNERABLE",
                "The Indian Gaur (Bison) is the world's largest wild bovine. Karnataka's Nagarhole and Bandipur have healthy Gaur populations that attract tiger sightings.",
                "Grazers that maintain grassland health. Their dung fertilizes the forest floor and supports dung beetles crucial to nutrient cycling.",
                "Hilly forests, grassy clearings — Nagarhole, Bandipur, BRT",
                "A male Gaur can weigh over 1,000 kg — more than a small car! Yet they can sprint at 55 km/h.",
                1000, 24, 3000));

        list.add(new WildlifeAnimal("8", "Indian Python", "ಅಜಗರ", "Python molurus",
                "🐍", "REPTILE", "PROTECTED",
                "One of the largest snakes in the world, the Indian Python is found across Karnataka's forests. Despite its size, it is non-venomous and shy.",
                "Controls rodent and deer populations. Also prey for larger predators, forming an important mid-level link in the food chain.",
                "Dense forest near water — Coorg, Shivamogga, Western Ghats",
                "Pythons can go months without eating after a large meal. They 'see' heat using special pit organs near their mouth.",
                90, 25, 500));

        return list;
    }

    public static List<WildlifeAnimal> getByCategory(String category) {
        List<WildlifeAnimal> all = getAllAnimals();
        if (category.equals("ALL")) return all;
        List<WildlifeAnimal> filtered = new ArrayList<>();
        for (WildlifeAnimal a : all) {
            if (a.getCategory().equals(category)) filtered.add(a);
        }
        return filtered;
    }
}
