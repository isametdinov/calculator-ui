import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorUI extends JFrame implements ActionListener {

    private JTextField display;
    private double num1 = 0, num2 = 0;
    private String operator = "";

    public CalculatorUI() {
        setTitle("Calculator");
        setSize(320, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30, 30, 30));

        // DISPLAY
        display = new JTextField("0");
        display.setFont(new Font("Segoe UI", Font.PLAIN, 40));
        display.setForeground(Color.WHITE);
        display.setBackground(new Color(30, 30, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        // BUTTON PANEL
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 4, 8, 8));
        panel.setBackground(new Color(30, 30, 30));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
                "%", "CE", "C", "⌫",
                "1/x", "x²", "√", "÷",
                "7", "8", "9", "×",
                "4", "5", "6", "−",
                "1", "2", "3", "+",
                "+/−", "0", ".", "="
        };

        for (String text : buttons) {
            JButton btn = createButton(text);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setOpaque(true);

        // COLORS (Windows style)
        if (text.equals("=")) {
            btn.setBackground(new Color(0, 120, 215)); // blue
            btn.setForeground(Color.WHITE);
        } else if (text.matches("[0-9.]")) {
            btn.setBackground(new Color(50, 50, 50));
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(new Color(60, 60, 60));
            btn.setForeground(Color.WHITE);
        }

        btn.addActionListener(this);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            if (cmd.matches("[0-9]")) {
                if (display.getText().equals("0"))
                    display.setText(cmd);
                else
                    display.setText(display.getText() + cmd);

            } else if (cmd.equals(".")) {
                if (!display.getText().contains("."))
                    display.setText(display.getText() + ".");

            } else if (cmd.matches("[+\\-×÷]")) {
                num1 = Double.parseDouble(display.getText());
                operator = cmd;
                display.setText("0");

            } else if (cmd.equals("=")) {
                num2 = Double.parseDouble(display.getText());
                double result = 0;

                switch (operator) {
                    case "+" -> result = num1 + num2;
                    case "−" -> result = num1 - num2;
                    case "×" -> result = num1 * num2;
                    case "÷" -> result = num2 != 0 ? num1 / num2 : 0;
                }

                display.setText(String.valueOf(result));

            } else if (cmd.equals("C") || cmd.equals("CE")) {
                display.setText("0");
                num1 = num2 = 0;
                operator = "";

            } else if (cmd.equals("⌫")) {
                String text = display.getText();
                if (text.length() > 1)
                    display.setText(text.substring(0, text.length() - 1));
                else
                    display.setText("0");

            } else if (cmd.equals("+/−")) {
                double val = Double.parseDouble(display.getText());
                display.setText(String.valueOf(-val));

            } else if (cmd.equals("√")) {
                double val = Double.parseDouble(display.getText());
                display.setText(String.valueOf(Math.sqrt(val)));

            } else if (cmd.equals("x²")) {
                double val = Double.parseDouble(display.getText());
                display.setText(String.valueOf(val * val));

            } else if (cmd.equals("1/x")) {
                double val = Double.parseDouble(display.getText());
                display.setText(val != 0 ? String.valueOf(1 / val) : "0");

            } else if (cmd.equals("%")) {
                double val = Double.parseDouble(display.getText());
                display.setText(String.valueOf(val / 100));
            }

        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculatorUI().setVisible(true);
        });
    }
}