import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorUI extends JFrame implements ActionListener {

    private JTextField display;
    private String operator = "";
    private double num1 = 0, num2 = 0;

    public CalculatorUI() {
        setTitle("Calculator");
        setSize(320, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(Color.BLACK);

        // Display
        display = new JTextField();
        display.setFont(new Font("Segoe UI", Font.BOLD, 36));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBackground(Color.BLACK);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
                "C", "", "", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ".", "=", ""
        };

        for (String text : buttons) {
            if (text.equals("")) {
                panel.add(new JLabel());
                continue;
            }

            JButton btn = new RoundButton(text);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
            btn.setFocusPainted(false);
            btn.setForeground(Color.WHITE);

            // Styling
            if (text.matches("[0-9.]")) {
                btn.setBackground(new Color(60, 60, 60)); // dark gray
            } else if (text.matches("[+\\-*/=]")) {
                btn.setBackground(new Color(255, 149, 0)); // orange
            } else if (text.equals("C")) {
                btn.setBackground(new Color(170, 170, 170)); // light gray
                btn.setForeground(Color.BLACK);
            }

            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
    }

    // Rounded Button Class
    class RoundButton extends JButton {
        public RoundButton(String label) {
            super(label);
            setContentAreaFilled(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 50, 50);

            super.paintComponent(g);
        }

        @Override
        protected void paintBorder(Graphics g) {
            // no border
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        try {
            if (command.matches("[0-9.]")) {
                display.setText(display.getText() + command);
            } else if (command.matches("[+\\-*/]")) {
                num1 = Double.parseDouble(display.getText());
                operator = command;
                display.setText("");
            } else if (command.equals("=")) {
                num2 = Double.parseDouble(display.getText());

                double result = switch (operator) {
                    case "+" -> num1 + num2;
                    case "-" -> num1 - num2;
                    case "*" -> num1 * num2;
                    case "/" -> num2 != 0 ? num1 / num2 : 0;
                    default -> 0;
                };

                display.setText(String.valueOf(result));
            } else if (command.equals("C")) {
                display.setText("");
                num1 = num2 = 0;
                operator = "";
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorUI calc = new CalculatorUI();
            calc.setVisible(true);
        });
    }
}