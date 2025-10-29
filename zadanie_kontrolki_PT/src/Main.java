import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    public Main() {
        super("Formularz weryfikacji");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new GridLayout(2,3, 5, 5));
        this.setSize(500, 500);

        JLabel labelWiek = new JLabel("Podaj wiek:", SwingConstants.CENTER);
        labelWiek.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField textWiek = new JTextField();
        JCheckBox regulamin = new JCheckBox("Akceptuję regulamin");
        JButton btnZatwierdz = new JButton("Zatwierdź");

        add(labelWiek);
        add(textWiek);
        add(regulamin);
        add(btnZatwierdz);

        btnZatwierdz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textWiek.getText();
                if (!text.isEmpty()){
                    int wiek = Integer.parseInt(text);
                    if (wiek >= 18 && regulamin.isSelected()){
                        JOptionPane.showMessageDialog(null, "Rejestracja pomyślna!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Wymagany wiek 18+ i akceptacja regulaminu!");
                    }
                }
                if (text.isEmpty()){
                    JOptionPane.showMessageDialog(null, "Podaj wiek!");
                }

            }
        });
        setVisible(true);
        pack();
    }

    public static void main(String[] args) {
        new Main();
    }
}
