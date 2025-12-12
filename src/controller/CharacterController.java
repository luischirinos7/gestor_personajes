package controller;

import model.*;

import javax.swing.DefaultListModel;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

public class CharacterController {

    private final DefaultListModel<CharacterBase> listModel;

    public CharacterController(DefaultListModel<CharacterBase> listModel) {
        this.listModel = listModel;
    }

    // Crear personaje según el tipo y añadirlo al modelo
    public void createCharacter(CharacterType type, String name, String origin, String motivation, String trait) {
        if (type == null) return;
        if (name == null || name.trim().isEmpty()) return;

        CharacterBase c;
        switch (type) {
            case KNIGHT -> c = new Knight(name.trim(), origin, motivation, trait);
            case WITCH  -> c = new Witch(name.trim(), origin, motivation, trait);
            case OGRE   -> c = new Ogre(name.trim(), origin, motivation, trait);
            case HEALER -> c = new Healer(name.trim(), origin, motivation, trait);
            default -> throw new IllegalStateException("Tipo desconocido: " + type);
        }
        addCharacter(c);
    }

    public void addCharacter(CharacterBase c) {
        if (c == null) return;
        listModel.addElement(c);
    }

    public DefaultListModel<CharacterBase> getListModel() {
        return listModel;
    }

    public List<CharacterBase> getAllCharacters() {
        List<CharacterBase> out = new ArrayList<>();
        Enumeration<CharacterBase> en = listModel.elements();
        while (en.hasMoreElements()) out.add(en.nextElement());
        return out;
    }
}
