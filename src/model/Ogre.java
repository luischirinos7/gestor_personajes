package model;

public class Ogre extends CharacterBase {

    public Ogre(String name, String origin, String motivation, String dominantTrait) {
        super(name, CharacterType.OGRE, origin, motivation, dominantTrait);
    }

    @Override
    public String exclusiveAction() {
        return "Usar golpe de quiebre";
    }
}
