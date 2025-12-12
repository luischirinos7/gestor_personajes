package view;

import controller.CharacterController;
import model.CharacterBase;
import model.CharacterType;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private final DefaultListModel<CharacterBase> listModel;
    private final CharacterController controller;
    private JComboBox<CharacterType> typeBox;
    private JTextField nameField;
    private JTextField originField;
    private JTextField motivationField;
    private JTextField traitField;
    private JButton createButton;
    private JList<CharacterBase> characterList;
    private JButton moveBtn;
    private JButton attackBtn;
    private JButton prepareBtn;
    private JButton specialBtn;
    private JTextArea statsArea;
    private JTextArea actionResultArea;

    public MainFrame() {
        super("administrador de personajes rpg");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.listModel = new DefaultListModel<>();
        this.controller = new CharacterController(listModel);

        initComponents();
        setupEvents();

        pack();
        setVisible(true);
    }

    private void initComponents() {
        setLayout(new BorderLayout(8,8));
        JPanel topPanel = new JPanel(new GridLayout(1,2,8,8));
        JPanel bottomPanel = new JPanel(new GridLayout(1,2,8,8));

        //crear personaje (izquierda arriba)
        JPanel createPanel = new JPanel(new GridLayout(6,2,6,6));
        createPanel.setBorder(BorderFactory.createTitledBorder("Crear Personaje"));

        typeBox = new JComboBox<>(CharacterType.values());
        nameField = new JTextField();
        originField = new JTextField();
        motivationField = new JTextField();
        traitField = new JTextField();
        createButton = new JButton("Crear");

        createPanel.add(new JLabel("Tipo:"));
        createPanel.add(typeBox);
        createPanel.add(new JLabel("Nombre:"));
        createPanel.add(nameField);
        createPanel.add(new JLabel("Origen:"));
        createPanel.add(originField);
        createPanel.add(new JLabel("Motivacion:"));
        createPanel.add(motivationField);
        createPanel.add(new JLabel("Rasgo dominante:"));
        createPanel.add(traitField);
        createPanel.add(new JLabel());
        createPanel.add(createButton);

        //lista personajes (derecha arriba)
        characterList = new JList<>(listModel);
        characterList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScroll = new JScrollPane(characterList);
        listScroll.setBorder(BorderFactory.createTitledBorder("Personajes Creados"));

        topPanel.add(createPanel);
        topPanel.add(listScroll);

        //estadisticas (izquierda abajo)
        statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        JScrollPane statsScroll = new JScrollPane(statsArea);
        statsScroll.setBorder(BorderFactory.createTitledBorder("Estadisticas"));

        //acciones + resultado (derecha abajo)
        JPanel actionsWrapper = new JPanel(new BorderLayout(6,6));
        JPanel actionsPanel = new JPanel(new GridLayout(2,2,6,6));
        actionsPanel.setBorder(BorderFactory.createTitledBorder("Acciones"));

        moveBtn = new JButton("Moverse");
        attackBtn = new JButton("Atacar");
        prepareBtn = new JButton("Prepararse");
        specialBtn = new JButton("Especial");

        actionsPanel.add(moveBtn);
        actionsPanel.add(attackBtn);
        actionsPanel.add(prepareBtn);
        actionsPanel.add(specialBtn);

        actionResultArea = new JTextArea();
        actionResultArea.setEditable(false);
        actionResultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        JScrollPane resultScroll = new JScrollPane(actionResultArea);
        resultScroll.setBorder(BorderFactory.createTitledBorder("Resultado"));

        actionsWrapper.add(actionsPanel, BorderLayout.CENTER);
        actionsWrapper.add(resultScroll, BorderLayout.SOUTH);

        bottomPanel.add(statsScroll);
        bottomPanel.add(actionsWrapper);

        add(topPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupEvents() {
        createButton.addActionListener(e -> {
            CharacterType type = (CharacterType) typeBox.getSelectedItem();
            controller.createCharacter(type,
                    nameField.getText(),
                    originField.getText(),
                    motivationField.getText(),
                    traitField.getText()
            );
            nameField.setText("");
            originField.setText("");
            motivationField.setText("");
            traitField.setText("");
        });

        characterList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                CharacterBase sel = characterList.getSelectedValue();
                if (sel != null) {
                    showStats(sel);
                    specialBtn.setText(sel.exclusiveAction());
                }
            }
        });

        moveBtn.addActionListener(e -> executeAction("Moverse"));
        attackBtn.addActionListener(e -> executeAction("Atacar"));
        prepareBtn.addActionListener(e -> executeAction("Prepararse"));
        specialBtn.addActionListener(e -> executeAction(specialBtn.getText()));
    }

    private void showStats(CharacterBase c) {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(c.getName()).append("\n");
        sb.append("Tipo: ").append(c.getType().getDisplayName()).append("\n");
        sb.append("Origen: ").append(c.getOrigin()).append("\n");
        sb.append("Motivacion: ").append(c.getMotivation()).append("\n");
        sb.append("Rasgo dominante: ").append(c.getDominantTrait()).append("\n\n");

        sb.append("=== Estadísticas ===\n");
        sb.append("Vida (HP): ").append(c.getHp()).append("\n");
        sb.append("Ataque (ATK): ").append(c.getAtk()).append("\n");
        sb.append("Velocidad (VEL): ").append(c.getVel()).append("\n");
        sb.append(c.getSpecialName()).append(": ").append(c.getSpecialValue()).append("\n");

        statsArea.setText(sb.toString());
    }

    private void executeAction(String action) {
        CharacterBase sel = characterList.getSelectedValue();
        if (sel == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un personaje primero.", "Atencion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        actionResultArea.setText(sel.getName() + " acaba de " + action + ".");
    }

    public DefaultListModel<CharacterBase> getListModel() {
        return listModel;
    }
}
