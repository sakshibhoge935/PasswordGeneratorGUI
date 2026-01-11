import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class PasswordGeneratorGUI extends JFrame {
    private JTextField lengthField;
    private JTextArea resultArea;

    public PasswordGeneratorGUI() {
        setTitle("Password Generator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Panel and layout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel label = new JLabel("Enter Password Length:");
        lengthField = new JTextField();
        JButton generateButton = new JButton("Generate Password");
        resultArea = new JTextArea();
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setEditable(false);

        // Add components
        panel.add(label);
        panel.add(lengthField);
        panel.add(generateButton);
        panel.add(new JScrollPane(resultArea));

        // Add action to button
        generateButton.addActionListener(e -> generatePassword());

        // Add panel to frame
        add(panel);
        setVisible(true);
    }

    private void generatePassword() {
        try {
            int length = Integer.parseInt(lengthField.getText().trim());

            if (length <= 0) {
                resultArea.setText("Please enter a positive number.");
                return;
            }

            String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_+-={}[]:;?/<>";
            StringBuilder password = new StringBuilder();
            Random random = new Random();

            for (int i = 0; i < length; i++) {
                int index = random.nextInt(characters.length());
                password.append(characters.charAt(index));
            }

            resultArea.setText("Generated Password:\n" + password.toString());

        } catch (NumberFormatException ex) {
            resultArea.setText("Invalid input. Please enter a number.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PasswordGeneratorGUI());
    }
}
