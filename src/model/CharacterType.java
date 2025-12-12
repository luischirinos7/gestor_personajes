package model;

public enum CharacterType {
    KNIGHT("Caballero", 150, 25, 3, "Vida de Escudo (VE)", "50"),
    WITCH("Bruja", 80, 40, 4, "Cantidad de Esqueletos", "4"),
    OGRE("Ogro", 200, 50, 2, "Aguante (AGU)", "25%"),
    HEALER("Sanador", 100, 15, 5, "Conocimiento Medicinal (CM)", "30%");

    private final String displayName;
    private final int hp;
    private final int atk;
    private final int vel;
    private final String specialName;
    private final String specialValue;

    CharacterType(String displayName, int hp, int atk, int vel, String specialName, String specialValue) {
        this.displayName = displayName;
        this.hp = hp;
        this.atk = atk;
        this.vel = vel;
        this.specialName = specialName;
        this.specialValue = specialValue;
    }

    public String getDisplayName() { return displayName; }
    public int getHp() { return hp; }
    public int getAtk() { return atk; }
    public int getVel() { return vel; }
    public String getSpecialName() { return specialName; }
    public String getSpecialValue() { return specialValue; }

    @Override
    public String toString() {
        return displayName;
    }
}
