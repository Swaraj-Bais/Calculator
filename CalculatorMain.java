import java.awt.*;
import java.awt.event.*;
import java.util.Stack;
import javax.swing.*;

class Calculator extends JFrame implements ActionListener {
    TextField t1, t2;
    JLabel l1 = new JLabel();
    JButton add, sub, mul, div, ac, bb, res, per, back;
    JButton[] b = new JButton[10];

    public Calculator() {
        JPanel p1 = new JPanel(new GridLayout(5, 4, 3, 3));
        t1 = new TextField();
        t1.setBackground(Color.WHITE);
        t1.setFont(new Font("", Font.BOLD, 20));
        t1.setEditable(false);
        t1.setBounds(2, 0, 383, 80);
        this.add(t1);
        t2 = new TextField();
        t2.setBackground(Color.WHITE);
        t2.setFont(new Font("", Font.BOLD, 20));
        t2.setEditable(false);
        t2.setBounds(2, 79, 383, 81);
        this.add(t2);
        p1.setBounds(2, 161, 383, 301);
        p1.setBackground(Color.lightGray);
        this.add(p1);
        add = new JButton("+");
        add.setFont(new Font("", Font.BOLD, 20));
        sub = new JButton("-");
        sub.setFont(new Font("", Font.BOLD, 20));
        mul = new JButton("x");
        mul.setFont(new Font("", Font.BOLD, 20));
        div = new JButton("/");
        div.setFont(new Font("", Font.BOLD, 20));
        ac = new JButton("AC");
        ac.setFont(new Font("", Font.BOLD, 20));
        b[0] = new JButton("0");
        b[0].setFont(new Font("", Font.BOLD, 20));
        b[1] = new JButton("1");
        b[1].setFont(new Font("", Font.BOLD, 20));
        b[2] = new JButton("2");
        b[2].setFont(new Font("", Font.BOLD, 20));
        b[3] = new JButton("3");
        b[3].setFont(new Font("", Font.BOLD, 20));
        b[4] = new JButton("4");
        b[4].setFont(new Font("", Font.BOLD, 20));
        b[5] = new JButton("5");
        b[5].setFont(new Font("", Font.BOLD, 20));
        b[6] = new JButton("6");
        b[6].setFont(new Font("", Font.BOLD, 20));
        b[7] = new JButton("7");
        b[7].setFont(new Font("", Font.BOLD, 20));
        b[8] = new JButton("8");
        b[8].setFont(new Font("", Font.BOLD, 20));
        b[9] = new JButton("9");
        b[9].setFont(new Font("", Font.BOLD, 20));
        bb = new JButton(".");
        bb.setFont(new Font("", Font.BOLD, 20));
        res = new JButton("=");
        res.setFont(new Font("", Font.BOLD, 20));
        per = new JButton("%");
        per.setFont(new Font("", Font.BOLD, 20));
        back = new JButton("<-");
        back.setFont(new Font("", Font.BOLD, 20));
        p1.add(ac);
        p1.add(back);
        p1.add(per);
        p1.add(div);
        p1.add(b[7]);
        p1.add(b[8]);
        p1.add(b[9]);
        p1.add(mul);
        p1.add(b[4]);
        p1.add(b[5]);
        p1.add(b[6]);
        p1.add(sub);
        p1.add(b[1]);
        p1.add(b[2]);
        p1.add(b[3]);
        p1.add(add);
        p1.add(l1);
        p1.add(b[0]);
        p1.add(bb);
        p1.add(res);
        add.addActionListener(this);
        per.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        ac.addActionListener(this);
        bb.addActionListener(this);
        res.addActionListener(this);
        back.addActionListener(this);
        b[0].addActionListener(this);
        b[1].addActionListener(this);
        b[2].addActionListener(this);
        b[3].addActionListener(this);
        b[4].addActionListener(this);
        b[5].addActionListener(this);
        b[6].addActionListener(this);
        b[7].addActionListener(this);
        b[8].addActionListener(this);
        b[9].addActionListener(this);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        Object o1 = e.getSource();
        Stack<Double> operand = new Stack<>();
        Stack<Character> operator = new Stack<>();
        String str = t1.getText();
        if (o1 == ac) {
            t1.setText("");
            t2.setText("");
        } else if (o1 == back) {
            if (str.length() > 0) {
                t1.setText(str.substring(0, str.length() - 1));
            }
        } else if (o1 == per) {
            try {
                double num = Double.parseDouble(str);
                double p1 = num / 100;
                t2.setText(Double.toString(p1));
            } catch (Exception ee) {
                t2.setText("ERROR");
            }
        } else if (o1 == bb) {
            if (!(str.contains("."))) {
                t1.setText(t1.getText() + ".");
            }
        } else if (o1 == res) {
            try {
                int i = 0;
                while (i < str.length()) {
                    char ch = str.charAt(i);

                    if (Character.isDigit(ch)) {
                        StringBuilder sb = new StringBuilder();
                        while (i < str.length() && Character.isDigit(str.charAt(i))) {
                            sb.append(str.charAt(i++));
                        }
                        operand.push(Double.parseDouble(sb.toString()));
                    } else if (ch == '+' || ch == '-' || ch == 'x' || ch == '/') {
                        while (!operator.isEmpty() && precedence(ch, operator.peek())) {
                            processOperator(operator.pop(), operand);
                        }
                        operator.push(ch);
                        i++;
                    } else {
                        i++;
                    }
                }

                while (!operator.isEmpty()) {
                    processOperator(operator.pop(), operand);
                }
                double result = operand.pop();
                t2.setText(String.format("%.2f", result));
            } catch (Exception ee) {
                t2.setText("Error");
            }
        } else {
            t1.setText(t1.getText() + ((JButton) o1).getText());
        }

    }

    private void processOperator(char operator, Stack<Double> values) {
        double b = values.pop();
        double a = values.pop();
        double result = 0;

        switch (operator) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case 'x':
                result = a * b;
                break;
            case '/':
                try {
                    result = a / b;
                } catch (ArithmeticException e) {
                    t2.setText("Cannot divide by zero");
                }
                break;
        }
        values.push(result);
    }

    private boolean precedence(char crr, char top) {
        if ((crr == '+' || crr == '-') && (top == '+' || top == '-')) {
            return false;  
        }
        if ((crr == 'x' || crr == '/') && (top == '+' || top == '-' || top == 'x' || top == '/')) {
            return false;  
        }
        return true;
    }
}

public class CalculatorMain {
    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        c1.setSize(400, 500);
        c1.setTitle("Calculator");
        c1.setLayout(null);
        c1.setResizable(false);
        ImageIcon i1 = new ImageIcon("logo.png");
        c1.setIconImage(i1.getImage());
        c1.setVisible(true);
    }
}