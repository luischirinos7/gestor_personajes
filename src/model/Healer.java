package model;

public class Healer extends CharacterBase {

    public Healer(String name, String origin, String motivation, String dominantTrait) {
        super(name, CharacterType.HEALER, origin, motivation, dominantTrait);
    }

    @Override
    public String exclusiveAction() {
        return "Curar";
    }
}
