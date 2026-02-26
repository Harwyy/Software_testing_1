package ThirdPoint;

public abstract class Creature {
    private final int id;
    private final int intelligenceLevel;
    private final String species;

    public Creature(int id, int intelligenceLevel, String species) {
        this.id = id;
        this.intelligenceLevel = intelligenceLevel;
        this.species = species;
    }

    public int getId() { return id; }
    public int getIntelligenceLevel() { return intelligenceLevel; }
    public String getSpecies() { return species; }
}
