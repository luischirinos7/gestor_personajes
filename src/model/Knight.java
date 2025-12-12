package model;

public class Knight extends CharacterBase {

    public Knight(String name, String origin, String motivation, String dominantTrait) {
        super(name, CharacterType.KNIGHT, origin, motivation, dominantTrait);
    }

    @Override
    public String exclusiveAction() {
        return "Usar escudo";
    }
}
