import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Labubu {
    private JLabel Name;
    private JPanel LabubuProject;
    private JTextField NameField;
    private JLabel NameLabel;
    private JLabel ColorLabel;
    private JLabel GenderLabel;
    private JList<LabubuConstructor> list1;
    private JComboBox<String> ColorBox;
    private JComboBox<String> genderBox;
    private JRadioButton common;
    private JRadioButton rare;
    private JRadioButton Legendery;
    private JLabel RarityLabel;
    private JLabel OutputraritySS;
    private JTextField rarityField;
    private JButton addButton;
    private JButton removeButton;
    private JButton BuyButton;

    private ButtonGroup rarityGroup;
    private DefaultListModel<LabubuConstructor> listModel;

    private final int COMMON_PRICE = 15;
    private final int RARE_PRICE = 30;
    private final int LEGENDARY_PRICE = 50;

    public Labubu() {
        rarityGroup = new ButtonGroup();

        rarityGroup.add(common);
        rarityGroup.add(rare);
        rarityGroup.add(Legendery);

        common.setText("Common - " + COMMON_PRICE + "€");
        rare.setText("Rare - " + RARE_PRICE + "€");
        Legendery.setText("Legendary - " + LEGENDARY_PRICE + "€");

        OutputraritySS.setText("Choose rarity first");
        rarityField.setText("");
        rarityField.setEnabled(false);

        listModel = new DefaultListModel<>();
        list1.setModel(listModel);

        common.addActionListener(e -> {
            OutputraritySS.setText("Common selected. Price: " + COMMON_PRICE + "€. Enter eye color:");
            rarityField.setText("");
            rarityField.setEnabled(true);
            rarityField.requestFocus();
        });

        rare.addActionListener(e -> {
            OutputraritySS.setText("Rare selected. Price: " + RARE_PRICE + "€. Enter accessory:");
            rarityField.setText("");
            rarityField.setEnabled(true);
            rarityField.requestFocus();
        });

        Legendery.addActionListener(e -> {
            OutputraritySS.setText("Legendary selected. Price: " + LEGENDARY_PRICE + "€. Enter clothes:");
            rarityField.setText("");
            rarityField.setEnabled(true);
            rarityField.requestFocus();
        });

        addButton.addActionListener(e -> addLabubuToList());

        removeButton.addActionListener(e -> removeSelectedLabubu());

        BuyButton.addActionListener(e -> buySelectedLabubu());
    }

    private void addLabubuToList() {
        String name = NameField.getText();
        String color = (String) ColorBox.getSelectedItem();
        String gender = (String) genderBox.getSelectedItem();
        String rarityValue = rarityField.getText();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter name!");
            return;
        }

        if (!common.isSelected() && !rare.isSelected() && !Legendery.isSelected()) {
            JOptionPane.showMessageDialog(null, "Choose rarity!");
            return;
        }

        if (rarityValue.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter rarity information!");
            return;
        }

        LabubuConstructor labubu;

        if (common.isSelected()) {
            labubu = new Common(color, gender, name, rarityValue);
        } else if (rare.isSelected()) {
            labubu = new Rare(color, gender, name, rarityValue);
        } else {
            labubu = new Legendery(color, gender, name, rarityValue);
        }

        listModel.addElement(labubu);

        NameField.setText("");
        rarityField.setText("");
        rarityGroup.clearSelection();
        OutputraritySS.setText("Choose rarity first");
        rarityField.setEnabled(false);
    }

    private void removeSelectedLabubu() {
        int selectedIndex = list1.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(null, "Choose Labubu to remove!");
            return;
        }

        listModel.remove(selectedIndex);
    }

    private void buySelectedLabubu() {
        int selectedIndex = list1.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(null, "Choose Labubu to buy!");
            return;
        }

        LabubuConstructor selectedLabubu = listModel.getElementAt(selectedIndex);
        int price = getPrice(selectedLabubu);

        int answer = JOptionPane.showConfirmDialog(
                null,
                "Do you want to buy this Labubu?\n\n" +
                        selectedLabubu.toString() +
                        "\nPrice: " + price + "€",
                "Buy Labubu",
                JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {
            saveOrderToTxt(selectedLabubu, price);
            listModel.remove(selectedIndex);

            JOptionPane.showMessageDialog(
                    null,
                    "Purchase successful!\nOrder saved to orders.txt"
            );
        }
    }

    private int getPrice(LabubuConstructor labubu) {
        if (labubu instanceof Common) {
            return COMMON_PRICE;
        } else if (labubu instanceof Rare) {
            return RARE_PRICE;
        } else if (labubu instanceof Legendery) {
            return LEGENDARY_PRICE;
        }

        return 0;
    }

    private void saveOrderToTxt(LabubuConstructor labubu, int price) {
        try {
            FileWriter writer = new FileWriter("orders.txt", true);

            String time = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            writer.write("===== NEW ORDER =====\n");
            writer.write("Date: " + time + "\n");
            writer.write("Labubu: " + labubu.toString() + "\n");
            writer.write("Price: " + price + "€\n");
            writer.write("=====================\n\n");

            writer.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving order!");
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Labubu");
        frame.setContentPane(new Labubu().LabubuProject);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setSize(700, 450);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void createUIComponents() {
        ColorBox = new JComboBox<>();
        ColorBox.addItem("Red");
        ColorBox.addItem("Orange");
        ColorBox.addItem("Yellow");
        ColorBox.addItem("Green");
        ColorBox.addItem("Blue");
        ColorBox.addItem("Violet");
        ColorBox.addItem("Purple");
        ColorBox.addItem("Pink");
        ColorBox.addItem("Black");
        ColorBox.addItem("White");

        genderBox = new JComboBox<>();
        genderBox.addItem("Male");
        genderBox.addItem("Female");
        genderBox.addItem("Undecided");

        list1 = new JList<>();
    }
}