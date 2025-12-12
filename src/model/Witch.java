package model;

public class Witch extends CharacterBase {

    public Witch(String name, String origin, String motivation, String dominantTrait) {
        super(name, CharacterType.WITCH, origin, motivation, dominantTrait);
    }

    @Override
    public String exclusiveAction() {
        return "Invocar esqueletos";
    }
}
