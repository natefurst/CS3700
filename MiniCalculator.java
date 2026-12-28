import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MiniCalculator extends JFrame implements ActionListener {

    // text fields
    JTextField firstField = new JTextField(8);
    JTextField secondField = new JTextField(8);
    JTextField resultField = new JTextField(8);

    // buttons
    JButton addButton = new JButton("+");
    JButton subButton = new JButton("-");
    JButton mulButton = new JButton("x");
    JButton divButton = new JButton("/");
    JButton remButton = new JButton("Rem");

    public MiniCalculator() {
        Font myFont = new Font("Arial", Font.PLAIN, 14);

        // labels
        JLabel titleLabel = new JLabel("Mini Calculator");
        JLabel firstLabel = new JLabel("Enter First Number:");
        JLabel secondLabel = new JLabel("Enter Second Number:");
        JLabel resultLabel = new JLabel("Result:");

        // title font
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        titleLabel.setForeground(Color.BLACK);

        // other font size 14
        firstLabel.setFont(myFont);
        firstLabel.setForeground(Color.BLACK);
        secondLabel.setFont(myFont);
        secondLabel.setForeground(Color.BLACK);
        resultLabel.setFont(myFont);
        resultLabel.setForeground(Color.BLACK);

        firstField.setFont(myFont);
        firstField.setForeground(Color.BLACK);
        secondField.setFont(myFont);
        secondField.setForeground(Color.BLACK);

        addButton.setFont(myFont);
        addButton.setForeground(Color.BLACK);
        subButton.setFont(myFont);
        subButton.setForeground(Color.BLACK);
        mulButton.setFont(myFont);
        mulButton.setForeground(Color.BLACK);
        divButton.setFont(myFont);
        divButton.setForeground(Color.BLACK);
        remButton.setFont(myFont);
        remButton.setForeground(Color.BLACK);

        // result blue and the user can't type in it
        resultField.setFont(myFont);
        resultField.setForeground(Color.BLUE);
        resultField.setBackground(Color.WHITE);
        resultField.setEditable(false);

        // make buttons call actionPerformed when clicked
        addButton.addActionListener(this);
        subButton.addActionListener(this);
        mulButton.addActionListener(this);
        divButton.addActionListener(this);
        remButton.addActionListener(this);

        // one panel for each row
        JPanel titleRow = new JPanel();
        titleRow.add(titleLabel);

        JPanel firstRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        firstRow.add(firstLabel);
        firstRow.add(firstField);

        JPanel secondRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        secondRow.add(secondLabel);
        secondRow.add(secondField);

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonRow.add(addButton);
        buttonRow.add(subButton);
        buttonRow.add(mulButton);
        buttonRow.add(divButton);
        buttonRow.add(remButton);

        JPanel resultRow = new JPanel();
        resultRow.add(resultLabel);
        resultRow.add(resultField);

        // put the 5 rows in the window
        setLayout(new GridLayout(5, 1));
        add(titleRow);
        add(firstRow);
        add(secondRow);
        add(buttonRow);
        add(resultRow);

        setSize(330, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // runs when any button is clicked
    public void actionPerformed(ActionEvent e) {
        String firstText = firstField.getText().trim();
        String secondText = secondField.getText().trim();
        double num1;
        double num2;
        double result;

        // clear the old answer
        resultField.setText("");

        // check for blanks first
        if (firstText.equals("")) {
            JOptionPane.showMessageDialog(this, "The first number cannot be blank");
            return;
        }
        if (secondText.equals("")) {
            JOptionPane.showMessageDialog(this, "The second number cannot be blank");
            return;
        }

        // change the text to doubles
        try {
            num1 = Double.parseDouble(firstText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "The first number must have only digits");
            return;
        }
        try {
            num2 = Double.parseDouble(secondText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "The second number must have only digits");
            return;
        }

        // no divisuin by zero
        if (e.getSource() == divButton && num2 == 0) {
            JOptionPane.showMessageDialog(this, "Cannot divide by zero, change the second number");
            return;
        }

        // do math for button that was clicked
        if (e.getSource() == addButton) {
            result = num1 + num2;
        } else if (e.getSource() == subButton) {
            result = num1 - num2;
        } else if (e.getSource() == mulButton) {
            result = num1 * num2;
        } else if (e.getSource() == divButton) {
            result = num1 / num2;
        } else {
            result = num1 % num2;
        }

        resultField.setText("" + result);
    }

    public static void main(String[] args) {

        MiniCalculator calc = new MiniCalculator();
        calc.setVisible(true);
    }
}
