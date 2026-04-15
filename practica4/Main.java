package practica4;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Juego Laberinto");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 650);

        MazePanel panel = new MazePanel();
        frame.add(panel);

        frame.setVisible(true);
    }
}
