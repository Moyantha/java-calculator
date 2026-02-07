import org.w3c.dom.DOMErrorHandler;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField display;
    private double num1 = 0;
    private double num2 = 0;
    private char operator;


    //constructor
    public Calculator(){
        setTitle("Calculator");
        setSize(300,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //Display
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display,BorderLayout.NORTH);

        //Buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,4,10,10));

        String[] buttons = { "7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "C", "0", "=", "+"};

        for (int i = 0; i < buttons.length; i++) {
            JButton btn = new JButton(buttons[i]);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        if (input.charAt(0) >= '0' && input.charAt(0) <= '9'){
            display.setText(display.getText() + input);
        }
        else if (input.equals("C")){
            display.setText("");
            num1 = num2 = 0;
        }
        else if (input.equals("=")){
            num2 = Double.parseDouble(display.getText());

            switch (operator){
                case '+':
                    num1 += num2;
                    break;
                case '-':
                    num1 -= num2;
                    break;
                case '*':
                    num1 *= num2;
                    break;
                case '/':
                    num1 /= num2;
                    break;
            }

            display.setText(String.valueOf(num1));

        }
        else{
            operator = input.charAt(0);
            num1 = Double.parseDouble(display.getText());
            display.setText("");
        }

    }

    public static void main(String[] args){
        new Calculator();
    }
}