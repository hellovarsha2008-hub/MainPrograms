package record;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class main13 extends JFrame implements ActionListener
{
    JTextField t1;
    JLabel l2;
    JButton b1,b2,b3;

    main13()
    {
        setTitle("Temperature Converter");
        setSize(450,350);
        setLayout(new FlowLayout());

        JLabel l1 = new JLabel("Enter Temperature:");
        t1 = new JTextField(15);

        b1 = new JButton("C to F");
        b2 = new JButton("F to C");
        b3 = new JButton("Clear");

        l2 = new JLabel("Result:");

        JLabel l3 = new JLabel("NAME: VARSHA.S.S");
        JLabel l4 = new JLabel("REG.NO: 2117250020494");

        JPanel p = new JPanel();
        p.setLayout(new GridLayout(2,1));

        p.add(l3);
        p.add(l4);

        add(l1);
        add(t1);
        add(b1);
        add(b2);
        add(b3);
        add(l2);
        add(p);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == b3)
        {
            t1.setText("");
            l2.setText("Result:");
        }
        else
        {
            try
            {
                if(t1.getText().trim().isEmpty())
                {
                    JOptionPane.showMessageDialog(this,
                    "Please enter a temperature value.");
                    return;
                }

                double temp = Double.parseDouble(t1.getText());

                if(e.getSource() == b1)
                {
                    double f = (temp * 9/5) + 32;
                    l2.setText("Result: " +
                    String.format("%.2f",f) + " °F");
                }
                else
                {
                    double c = (temp - 32) * 5/9;
                    l2.setText("Result: " +
                    String.format("%.2f",c) + " °C");
                }
            }
            catch(NumberFormatException ex)
            {
                JOptionPane.showMessageDialog(this,
                "Invalid input! Please enter a numeric value.");
            }
        }
    }

    public static void main(String args[])
    {
        new main13();
    }
}

