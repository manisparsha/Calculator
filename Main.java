import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


class Main extends JFrame implements ActionListener {

    JTextField t1, t2, result;
    JButton add, sub, mul, div, mod;

    Main() {
        setTitle("Calculator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ===== TOP =====
        JLabel title = new JLabel("Simple Calculator", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // ===== CENTER (INPUTS) =====
        JPanel centerPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        t1 = new JTextField();
        t2 = new JTextField();
        result = new JTextField();
        result.setEditable(false);

        centerPanel.add(new JLabel("First Number:"));
        centerPanel.add(t1);
        centerPanel.add(new JLabel("Second Number:"));
        centerPanel.add(t2);
        centerPanel.add(new JLabel("Result:"));
        centerPanel.add(result);

        add(centerPanel, BorderLayout.CENTER);

        // ===== BOTTOM (BUTTONS) =====
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));

        add = new JButton("Add");
        sub = new JButton("Subtract");
        mul = new JButton("Multiply");
        div = new JButton("Divide");
        mod = new JButton("Modulus");

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        mod.addActionListener(this);

        buttonPanel.add(add);
        buttonPanel.add(sub);
        buttonPanel.add(mul);
        buttonPanel.add(div);
        buttonPanel.add(mod);

        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());

            if (e.getSource() == add)
                result.setText(String.valueOf(a + b));
            else if (e.getSource() == sub)
                result.setText(String.valueOf(a - b));
            else if (e.getSource() == mul)
                result.setText(String.valueOf(a * b));
            else if (e.getSource() == div) {
                if (b == 0)
                    JOptionPane.showMessageDialog(this, "Division by zero not allowed");
                else
                    result.setText(String.valueOf(a / b));
            } else if (e.getSource() == mod) {
                if (b == 0)
                    JOptionPane.showMessageDialog(this, "Modulus by zero not allowed");
                else
                    result.setText(String.valueOf(a % b));
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers");
        }
    }
}
