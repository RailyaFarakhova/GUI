
import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Phone implements ActionListener{ // this means that GUI uses some methods from the other class without being a child
    // --- PRIMITIVE VARIABLES HERE ---
    int count = 0;
    String phoneNum = "";
    String codefinalNum = "";
    String finalNum = "";
    String num = "";

    // --- INITIALIZE OBJECTS HERE ---
    JFrame frame; // a window
    JPanel panel; // go inside windows
    JButton button, button2, button3, button4, button5, button6, button7, button8, button9, button10;
    JButton symbol, symbol2;
    JLabel label; //

    public Phone(){
        // --- DECLARE VARIABLES ---
        frame = new JFrame("Definitely A Phone Dial");

        symbol = new JButton("*");
        symbol.setFont(new Font("Arial", Font.PLAIN, 30));
        symbol.addActionListener(this);
        symbol.setPreferredSize(new Dimension(100,105));

        symbol2 = new JButton("#");
        symbol2.setFont(new Font("Arial", Font.PLAIN, 15));
        symbol2.addActionListener(this);
        symbol2.setPreferredSize(new Dimension(100,105));

        button = new JButton("<html>0<br>Z</html>");
        button.setFont(new Font("Arial", Font.PLAIN, 15));
        button.addActionListener(this); // this points back to the button;
        button.setPreferredSize(new Dimension(100,105));

        button2 = new JButton("1");
        button2.setFont(new Font("Arial", Font.PLAIN, 15));
        button2.addActionListener(this);
        button2.setPreferredSize(new Dimension(100,105));

        button3 = new JButton("<html><center>2<br>ABC</html>");
        button3.setFont(new Font("Arial", Font.PLAIN, 15));
        button3.addActionListener(this);
        button3.setPreferredSize(new Dimension(100,105));

        button4 = new JButton("<html><center>3<br>DEF</html>");
        button4.setFont(new Font("Arial", Font.PLAIN, 15));
        button4.addActionListener(this);
        button4.setPreferredSize(new Dimension(100,105));

        button5 = new JButton("<html><center>4<br>GHI</html>");
        button5.setFont(new Font("Arial", Font.PLAIN, 15));
        button5.addActionListener(this);
        button5.setPreferredSize(new Dimension(100,105));

        button6 = new JButton("<html><center>5<br>JKL</html>");
        button6.setFont(new Font("Arial", Font.PLAIN, 15));
        button6.addActionListener(this);
        button6.setPreferredSize(new Dimension(100,105));

        button7 = new JButton("<html><center>6<br>MNO</html>");
        button7.setFont(new Font("Arial", Font.PLAIN, 15));
        button7.addActionListener(this);
        button7.setPreferredSize(new Dimension(100,105));

        button8 = new JButton("<html><center>7<br>PRS</html>");
        button8.setFont(new Font("Arial", Font.PLAIN, 15));
        button8.addActionListener(this);
        button8.setPreferredSize(new Dimension(100,105));

        button9 = new JButton("<html><center>8<br>TUV</html>");
        button9.setFont(new Font("Arial", Font.PLAIN, 15));
        button9.addActionListener(this);
        button9.setPreferredSize(new Dimension(100,105));

        button10 = new JButton("<html><center>9<br>WXY</html>");
        button10.setFont(new Font("Arial", Font.PLAIN, 15));
        button10.addActionListener(this);
        button10.setPreferredSize(new Dimension(100,105));

        label = new JLabel("Times clicked: " + count + " ");
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setPreferredSize(new Dimension(1000, 100));

        panel = new JPanel();

        // --- PANEL CONFIGS ---
        panel.setBorder(BorderFactory.createEmptyBorder(
                GUIConstants.BorderSizeTop,
                GUIConstants.BorderSizeLeft,
                GUIConstants.BorderSizeBottom,
                GUIConstants.BorderSizeRight
                )
        ); // units in pixels
        panel.setLayout(new GridLayout(5, 3));
        panel.setBackground(Color.GREEN);

        // --- BUTTON CONFIGS ---

        // --- LABEL CONFIGS ---

        // --- LINK IT TOGETHER ---

            // --- FIRST ROW ---
            panel.add(button2);
            panel.add(button3);
            panel.add(button4);

            // --- SECOND ROW ---
            panel.add(button5);
            panel.add(button6);
            panel.add(button7);

            // --- THIRD ROW ---
            panel.add(button8);
            panel.add(button9);
            panel.add(button10);

            // --- FOURTH ROW ---
            panel.add(symbol);
            panel.add(button);
            panel.add(symbol2);

        panel.add(label);

        frame.add(panel, BorderLayout.NORTH); // keeps the panel centered
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // allows the program to close
        //frame.pack(); // puts things together and makes the frame smallest allowed
        frame.setSize(350,600);

        frame.setVisible(true); // shows the window of the GUI
    }

    @Override
    public void actionPerformed(ActionEvent e){
        String button = e.getActionCommand();

        switch (button) {
            case "<html>0<br>Z</html>" -> phoneNum = phoneNum + "0";
            case "1" -> phoneNum = phoneNum + "1";
            case "<html><center>2<br>ABC</html>" -> phoneNum = phoneNum + "2";
            case "<html><center>3<br>DEF</html>" -> phoneNum = phoneNum + "3";
            case "<html><center>4<br>GHI</html>" -> phoneNum = phoneNum + "4";
            case "<html><center>5<br>JKL</html>" -> phoneNum = phoneNum + "5";
            case "<html><center>6<br>MNO</html>" -> phoneNum = phoneNum + "6";
            case "<html><center>7<br>PRS</html>" -> phoneNum = phoneNum + "7";
            case "<html><center>8<br>TUV</html>" -> phoneNum = phoneNum + "8";
            case "<html><center>9<br>WXY</html>" -> phoneNum = phoneNum + "9";
            default -> phoneNum = " ";
        }

        switch(phoneNum.length()){
            case 7 -> {
                String start = phoneNum.substring(0,3);
                String end = phoneNum.substring(3,7);

                finalNum = "(" + start + ")" + end;
                num = finalNum;
            }
            case 10 -> {
                String start = phoneNum.substring(0,3);
                String middle = phoneNum.substring(3,6);
                String end = phoneNum.substring(6,10);

                finalNum = "(" + start + ")" + middle + "-" + end;
                num = finalNum;
            }
            case 11 -> {
                String code = phoneNum.substring(0,1);
                String start = phoneNum.substring(1,4);
                String middle = phoneNum.substring(4,7);
                String end = phoneNum.substring(7,11);

                finalNum = "+" + code + "(" + start + ")" + middle + "-" + end;
                num = finalNum;
            }
            case 12 -> {
                String code = phoneNum.substring(0,2);
                String start = phoneNum.substring(2,5);
                String middle = phoneNum.substring(5,8);
                String end = phoneNum.substring(8,12);

                finalNum = "+" + code + "(" + start + ")" + middle + "-" + end;
                num = finalNum;
            }
            default -> num = phoneNum;
        }

        if(phoneNum.length()>=12){
            num = "";
        }

        label.setText("Keypad: " + num);
        panel.updateUI();
    }
}
