package model;

public abstract class CharacterBase {
    private final String name;
    private final CharacterType type;
    private final String origin;
    private final String motivation;
    private final String dominantTrait;
    private final int hp;
    private final int atk;
    private final int vel;
    private final String specialName;
    private final String specialValue;

    public CharacterBase(String name, CharacterType type, String origin, String motivation, String dominantTrait) {
        this.name = name;
        this.type = type;
        this.origin = origin == null ? "" : origin;
        this.motivation = motivation == null ? "" : motivation;
        this.dominantTrait = dominantTrait == null ? "" : dominantTrait;

        this.hp = type.getHp();
        this.atk = type.getAtk();
        this.vel = type.getVel();
        this.specialName = type.getSpecialName();
        this.specialValue = type.getSpecialValue();
    }

    public String getName() { return name; }
    public CharacterType getType() { return type; }
    public String getOrigin() { return origin; }
    public String getMotivation() { return motivation; }
    public String getDominantTrait() { return dominantTrait; }

    public int getHp() { return hp; }
    public int getAtk() { return atk; }
    public int getVel() { return vel; }
    public String getSpecialName() { return specialName; }
    public String getSpecialValue() { return specialValue; }

    @Override
    public String toString() {
        return name + " (" + type.getDisplayName() + ")";
    }

    public String move() { return "se ha movido"; }
    public String attack() { return "ha atacado"; }
    public String prepare() { return "se ha preparado"; }

    public abstract String exclusiveAction();
}
