package mycalculator;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class calculator {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Frontend Calculator");

        JLabel label1 = new JLabel("Number 1:");
        label1.setBounds(20, 20, 80, 25);
        JTextField field1 = new JTextField();
        field1.setBounds(100, 20, 150, 25);

        JLabel label2 = new JLabel("Number 2:");
        label2.setBounds(20, 60, 80, 25);
        JTextField field2 = new JTextField();
        field2.setBounds(100, 60, 150, 25);

        String[] operations = {"Add", "Subtract", "Multiply", "Divide"};
        JComboBox<String> comboBox = new JComboBox<>(operations);
        comboBox.setBounds(100, 100, 150, 25);

        JButton button = new JButton("Calculate");
        button.setBounds(100, 140, 150, 30);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(20, 180, 250, 25);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(field1.getText());
                    double num2 = Double.parseDouble(field2.getText());
                    String op = (String) comboBox.getSelectedItem();
                    double result = 0;

                    switch (op) {
                        case "Add": result = num1 + num2; break;
                        case "Subtract": result = num1 - num2; break;
                        case "Multiply": result = num1 * num2; break;
                        case "Divide":
                            if (num2 == 0) {
                                resultLabel.setText("Cannot divide by zero");
                                return;
                            }
                            result = num1 / num2;
                            break;
                    }

                    resultLabel.setText("Result: " + result);
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Enter valid numbers.");
                }
            }
        });

        frame.add(label1);
        frame.add(field1);
        frame.add(label2);
        frame.add(field2);
        frame.add(comboBox);
        frame.add(button);
        frame.add(resultLabel);

        frame.setSize(350, 280);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
