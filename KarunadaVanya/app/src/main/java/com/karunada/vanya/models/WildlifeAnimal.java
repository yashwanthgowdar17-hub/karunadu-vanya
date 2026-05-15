package com.karunada.vanya.models;

/**
 * WildlifeAnimal - stored locally (offline-ready Wiki)
 * Also synced to Firestore for admin updates
 */
public class WildlifeAnimal {

    private String id;
    private String name;
    private String kannadaName;
    private String scientificName;
    private String emoji;
    private String category;       // MAMMAL, BIRD, FLORA, REPTILE
    private String conservationStatus; // ENDANGERED, VULNERABLE, ENDEMIC, PROTECTED
    private String description;
    private String ecologicalRole;
    private String habitat;
    private String funFact;
    private double weightKg;
    private int lifespanYears;
    private int karnatakaPopulation;

    public WildlifeAnimal() {}

    public WildlifeAnimal(String id, String name, String kannadaName, String scientificName,
                           String emoji, String category, String conservationStatus,
                           String description, String ecologicalRole, String habitat,
                           String funFact, double weightKg, int lifespanYears, int karnatakaPopulation) {
        this.id = id;
        this.name = name;
        this.kannadaName = kannadaName;
        this.scientificName = scientificName;
        this.emoji = emoji;
        this.category = category;
        this.conservationStatus = conservationStatus;
        this.description = description;
        this.ecologicalRole = ecologicalRole;
        this.habitat = habitat;
        this.funFact = funFact;
        this.weightKg = weightKg;
        this.lifespanYears = lifespanYears;
        this.karnatakaPopulation = karnatakaPopulation;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getKannadaName() { return kannadaName; }
    public String getScientificName() { return scientificName; }
    public String getEmoji() { return emoji; }
    public String getCategory() { return category; }
    public String getConservationStatus() { return conservationStatus; }
    public String getDescription() { return description; }
    public String getEcologicalRole() { return ecologicalRole; }
    public String getHabitat() { return habitat; }
    public String getFunFact() { return funFact; }
    public double getWeightKg() { return weightKg; }
    public int getLifespanYears() { return lifespanYears; }
    public int getKarnatakaPopulation() { return karnatakaPopulation; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setKannadaName(String kannadaName) { this.kannadaName = kannadaName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }
    public void setEmoji(String emoji) { this.emoji = emoji; }
    public void setCategory(String category) { this.category = category; }
    public void setConservationStatus(String conservationStatus) { this.conservationStatus = conservationStatus; }
    public void setDescription(String description) { this.description = description; }
    public void setEcologicalRole(String ecologicalRole) { this.ecologicalRole = ecologicalRole; }
    public void setHabitat(String habitat) { this.habitat = habitat; }
    public void setFunFact(String funFact) { this.funFact = funFact; }
    public void setWeightKg(double weightKg) { this.weightKg = weightKg; }
    public void setLifespanYears(int lifespanYears) { this.lifespanYears = lifespanYears; }
    public void setKarnatakaPopulation(int karnatakaPopulation) { this.karnatakaPopulation = karnatakaPopulation; }
}
