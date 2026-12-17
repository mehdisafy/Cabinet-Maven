
package com.cabinetdentaire;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Gestion Cabinet Dentaire");

            frame.setSize(800, 500);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);

            JLabel message = new JLabel(
                    "Bienvenue dans notre application Cabinet Dentaire",
                    SwingConstants.CENTER
            );

            frame.add(message);
            frame.setVisible(true);
        });
    }
}
