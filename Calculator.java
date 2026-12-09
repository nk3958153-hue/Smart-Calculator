
import javax.swing.*;
import java.awt.*;

public class Calculator extends JFrame {

    JTextField display;
    double num1, num2, result;
    String operator = "";
    boolean newNumber = true;

    Calculator() {

        setTitle("Smart Calculator");
        setResizable(false);
        setSize(400, 500);
        setMinimumSize(new Dimension(400, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        getContentPane().setBackground(new Color(30, 30, 30));

        // Display
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 30));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(45, 45, 45));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        add(display, BorderLayout.NORTH);

        // Buttons
        JPanel panel = new JPanel(new GridLayout(5, 4, 8, 8));
        panel.setBackground(new Color(30, 30, 30));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
            "C", "DEL", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "+/-", "0", ".", "="
        };

        for (String s : buttons) {

            JButton btn = new JButton(s);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.setFocusPainted(false);
            btn.setForeground(Color.WHITE);

            if ("/*-+".contains(s) && s.length() == 1 || s.equals("=")) {
                btn.setBackground(new Color(110, 80, 200));
            }
            else if (s.equals("C") || s.equals("DEL")) {
                btn.setBackground(new Color(190, 65, 65));
            }
            else {
                btn.setBackground(new Color(65, 65, 65));
            }

            btn.addActionListener(e -> calculate(s));
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
        setFocusable(true);

addKeyListener(new java.awt.event.KeyAdapter() {
    public void keyPressed(java.awt.event.KeyEvent e) {
        char key = e.getKeyChar();

        if (Character.isDigit(key) || "+-*/.".indexOf(key) >= 0) {
            calculate(String.valueOf(key));
        }
        else if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            calculate("=");
        }
        else if (e.getKeyCode() == java.awt.event.KeyEvent.VK_BACK_SPACE) {
            calculate("DEL");
        }
        else if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            calculate("C");
        }
    }
});
        setVisible(true);
    }

    void calculate(String s) {

        try {

            if (s.matches("[0-9]")) {

                if (newNumber || display.getText().equals("0")) {
                    display.setText(s);
                }
                else {
                    display.setText(display.getText() + s);
                }

                newNumber = false;
            }

            else if (s.equals(".")) {

                if (newNumber) {
                    display.setText("0.");
                    newNumber = false;
                }
                else if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            }

            else if (s.equals("C")) {

                display.setText("0");
                num1 = 0;
                num2 = 0;
                operator = "";
                newNumber = true;
            }

            else if (s.equals("DEL")) {

                String value = display.getText();

                if (value.length() > 1) {
                    display.setText(value.substring(0, value.length() - 1));
                }
                else {
                    display.setText("0");
                }
            }

            else if (s.equals("+/-")) {

                double value = Double.parseDouble(display.getText());
                display.setText(format(-value));
            }

            else if (s.equals("%")) {

                double value = Double.parseDouble(display.getText());
                display.setText(format(value / 100));
            }

            else if ("+-*/".contains(s) && s.length() == 1) {

                num1 = Double.parseDouble(display.getText());
                operator = s;
                newNumber = true;
            }

            else if (s.equals("=")) {

                if (!operator.isEmpty()) {

                    num2 = Double.parseDouble(display.getText());

                    switch (operator) {

                        case "+":
                            result = num1 + num2;
                            break;

                        case "-":
                            result = num1 - num2;
                            break;

                        case "*":
                            result = num1 * num2;
                            break;

                        case "/":

                            if (num2 == 0) {
                                display.setText("Cannot divide by zero");
                                operator = "";
                                newNumber = true;
                                return;
                            }

                            result = num1 / num2;
                            break;
                    }

                    display.setText(format(result));
                    operator = "";
                    newNumber = true;
                }
            }

        }
        catch (Exception e) {

            display.setText("Error");
            operator = "";
            newNumber = true;
        }
    }

    String format(double value) {

        if (value == (long) value) {
            return String.valueOf((long) value);
        }

        return String.valueOf(value);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Calculator());
    }
}
