import javax.swing.*;
import java.awt.*;

public class Simon {
    // --- INITIALIZE OBJECTS HERE ---
    JFrame frame; // a window
    JPanel panel, panel2, panel3, panel4;

    public Simon(){
        // --- DECLARE VARIABLES ---
        frame = new JFrame("Definitely Simon");

        panel = new JPanel();
        panel2 = new JPanel();
        panel3 = new JPanel();
        panel4 = new JPanel();

        // --- PANEL CONFIGS ---
        panel.setBorder(BorderFactory.createEmptyBorder(
                        200,
                        200,
                        200,
                        200
                )
        ); // units in pixels

        panel.setBackground(Color.BLUE);
        panel2.setBackground(Color.YELLOW);
        panel3.setBackground(Color.RED);
        panel4.setBackground(Color.GREEN);

        frame.add(panel); // keeps the panel centered
        frame.add(panel2);
        frame.add(panel3);
        frame.add(panel4);

        frame.setLayout(new GridLayout(2,2));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // allows the program to close
        //frame.pack(); // puts things together and makes the frame smallest allowed
        frame.setSize(2000,800);

        frame.setVisible(true); // shows the window of the GUI
    }
}
