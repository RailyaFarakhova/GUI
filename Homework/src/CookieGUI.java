
import javax.swing.*;

import java.awt.*;

public class CookieGUI{ // this means that GUI uses some methods from the other class without being a child
    // --- PRIMITIVE VARIABLES HERE ---
    int count = 0;

    // --- INITIALIZE OBJECTS HERE ---
    JFrame frame; // a window
    JPanel panel; // go inside windows
    JButton addOne;
    JLabel label; //

    public CookieGUI(){
        // --- DECLARE VARIABLES ---
        frame = new JFrame("Cookie Clicker");

        addOne = new JButton("Boop");
        addOne.setFont(new Font("Arial", Font.PLAIN, 15));
        addOne.addActionListener(e -> label.setText("Times clicked: " + ++count));
        addOne.setPreferredSize(new Dimension(100,105));

        label = new JLabel("Times clicked: " + count + " ");
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setPreferredSize(new Dimension(1000, 100));

        panel = new JPanel();

        // --- PANEL CONFIGS ---
        panel.setBorder(BorderFactory.createEmptyBorder(
                        50,
                        100,
                        20,
                        50
                )
        ); // units in pixels
        panel.setLayout(new GridLayout(5, 5));
        panel.setBackground(Color.GREEN);

        // --- BUTTON CONFIGS ---

        // --- LABEL CONFIGS ---

        // --- LINK IT TOGETHER ---

        panel.add(addOne);
        panel.add(label);

        frame.add(panel, BorderLayout.NORTH); // keeps the panel centered
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // allows the program to close
        frame.pack(); // puts things together and makes the frame smallest allowed
        frame.setSize(1200,800);

        frame.setVisible(true); // shows the window of the GUI
    }
}

