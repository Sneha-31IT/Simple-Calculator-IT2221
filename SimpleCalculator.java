
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField display;
    JLabel history;

    double num1, num2, result;
    String operator = "";

    SimpleCalculator() {

        setTitle("Simple Calculator");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top display panel
        JPanel top = new JPanel(new GridLayout(2, 1, 5, 5));
        top.setBackground(Color.WHITE);

        history = new JLabel("Calculation will appear here");
        history.setFont(new Font("Arial", Font.PLAIN, 16));
        history.setHorizontalAlignment(JLabel.RIGHT);

        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);

        top.add(history);
        top.add(display);

        add(top, BorderLayout.NORTH);

        // Calculator buttons
        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
        panel.setBackground(Color.WHITE);

        String buttons[] = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String text : buttons) {

            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.setBackground(Color.WHITE);
            button.setForeground(Color.BLACK);
            button.addActionListener(this);

            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();
        String value = display.getText();

        if (command.matches("[0-9]")) {

            if (value.equals("0")) {
                display.setText(command);
            } else {
                display.setText(value + command);
            }
        }

        else if (command.equals("C")) {

            display.setText("0");
            history.setText("Calculation will appear here");

            num1 = 0;
            num2 = 0;
            operator = "";
        }

        else if (command.equals(".")) {

            if (!value.contains(".")) {
                display.setText(value + ".");
            }
        }

        else if (command.equals("=")) {

            if (operator.equals("")) return;

            num2 = Double.parseDouble(value);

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
                        history.setText("Cannot divide by zero");
                        display.setText("Error");
                        operator = "";
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            // Show both input numbers
            history.setText(
                num1 + " " + operator + " " + num2 + " ="
            );

            // Show final output
            display.setText(String.valueOf(result));

            operator = "";
        }

        else {

            num1 = Double.parseDouble(value);
            operator = command;

            // Show first input and operator
            history.setText(num1 + " " + operator);

            display.setText("0");
        }
    }

    public static void main(String[] args) {

        new SimpleCalculator();
    }
}
