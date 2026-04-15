package practica4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class MazePanel extends JPanel {

    private int[][] maze;
    private final int SIZE = 10;
    private final int CELL = 50;

    private List<Point> path;
    private int stepIndex = 0;
    private Timer timer;

    public MazePanel() {
        setLayout(new BorderLayout());

        maze = new int[SIZE][SIZE];
        path = new ArrayList<>();

        JPanel gridPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawMaze(g);
            }
        };

        gridPanel.setPreferredSize(new Dimension(500, 500));

        gridPanel.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                int row = e.getY() / CELL;
                int col = e.getX() / CELL;

                maze[row][col] = (maze[row][col] == 1) ? 0 : 1;
                repaint();
            }
        });

        add(gridPanel, BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton solveBtn = new JButton("Solve Animado");
        JButton resetBtn = new JButton("Reset");
        JButton customBtn = new JButton("Custom");

        JComboBox<String> presets = new JComboBox<>(new String[]{
                "Laberinto 1", "Laberinto 2", "Laberinto 3", "Laberinto 4", "Laberinto 5"
        });

        buttons.add(presets);
        buttons.add(solveBtn);
        buttons.add(resetBtn);
        buttons.add(customBtn);

        add(buttons, BorderLayout.SOUTH);

        solveBtn.addActionListener(e -> {
            resetMarks();
            path.clear();
            stepIndex = 0;

            if (findPath(0, 0)) {

                timer = new Timer(150, new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (stepIndex < path.size()) {
                            Point p = path.get(stepIndex);
                            maze[p.x][p.y] = 2;
                            stepIndex++;
                            repaint();
                        } else {
                            timer.stop();
                        }
                    }
                });

                timer.start();
            }
        });

        resetBtn.addActionListener(e -> {
            maze = new int[SIZE][SIZE];
            repaint();
        });

        customBtn.addActionListener(e -> {
            maze = new int[SIZE][SIZE];
            repaint();
        });

        presets.addActionListener(e -> {
            loadPreset(presets.getSelectedIndex());
            repaint();
        });
    }

    private void drawMaze(Graphics g) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {

                if (i == 0 && j == 0) {
                    g.setColor(Color.GREEN); 
                } else if (i == SIZE - 1 && j == SIZE - 1) {
                    g.setColor(Color.RED); 
                } else if (maze[i][j] == 1) {
                    g.setColor(Color.BLACK);
                } else if (maze[i][j] == 2) {
                    g.setColor(Color.BLUE); 
                } else {
                    g.setColor(Color.WHITE);
                }

                g.fillRect(j * CELL, i * CELL, CELL, CELL);
                g.setColor(Color.GRAY);
                g.drawRect(j * CELL, i * CELL, CELL, CELL);
            }
        }
    }

    private boolean findPath(int x, int y) {
        if (!isValid(x, y)) return false;

        path.add(new Point(x, y));
        maze[x][y] = 3;

        if (x == SIZE - 1 && y == SIZE - 1) return true;

        if (findPath(x + 1, y) || findPath(x, y + 1) ||
            findPath(x - 1, y) || findPath(x, y - 1)) {
            return true;
        }

        path.remove(path.size() - 1);
        return false;
    }

    private boolean isValid(int x, int y) {
        return (x >= 0 && y >= 0 && x < SIZE && y < SIZE && maze[x][y] == 0);
    }

    private void resetMarks() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (maze[i][j] == 2 || maze[i][j] == 3)
                    maze[i][j] = 0;
            }
        }
    }

    private void loadPreset(int index) {
        switch (index) {
            case 0:
                maze = new int[][]{
                        {0,1,0,0,0,1,0,0,0,0},
                        {0,1,0,1,0,1,0,1,1,0},
                        {0,0,0,1,0,0,0,0,1,0},
                        {1,1,0,1,1,1,1,0,1,0},
                        {0,0,0,0,0,0,1,0,0,0},
                        {0,1,1,1,1,0,1,1,1,0},
                        {0,0,0,0,1,0,0,0,0,0},
                        {0,1,1,0,1,1,1,1,1,0},
                        {0,0,0,0,0,0,0,0,1,0},
                        {1,1,1,1,1,1,1,0,0,0}
                };
                break;
            case 1:
                maze = new int[][]{
                        {0,0,1,0,0,0,1,0,0,0},
                        {1,0,1,0,1,0,1,0,1,0},
                        {1,0,0,0,1,0,0,0,1,0},
                        {1,1,1,0,1,1,1,0,1,0},
                        {0,0,0,0,0,0,1,0,0,0},
                        {0,1,1,1,1,0,1,1,1,0},
                        {0,0,0,0,1,0,0,0,0,0},
                        {0,1,1,0,1,1,1,1,1,0},
                        {0,0,0,0,0,0,0,0,1,0},
                        {1,1,1,1,1,1,1,0,0,0}
                };
                break;
            case 2:
                maze = new int[][]{
                        {0,0,0,1,0,0,0,1,0,0},
                        {1,1,0,1,0,1,0,1,0,1},
                        {0,0,0,0,0,1,0,0,0,0},
                        {0,1,1,1,0,1,1,1,1,0},
                        {0,0,0,1,0,0,0,0,1,0},
                        {1,1,0,1,1,1,1,0,1,0},
                        {0,0,0,0,0,0,1,0,0,0},
                        {0,1,1,1,1,0,1,1,1,0},
                        {0,0,0,0,1,0,0,0,0,0},
                        {1,1,1,0,1,1,1,1,1,0}
                };
                break;
            case 3:
                maze = new int[][]{
                        {0,1,0,0,0,0,1,0,0,0},
                        {0,1,0,1,1,0,1,0,1,0},
                        {0,0,0,0,1,0,0,0,1,0},
                        {1,1,1,0,1,1,1,0,1,0},
                        {0,0,0,0,0,0,1,0,0,0},
                        {0,1,1,1,1,0,1,1,1,0},
                        {0,0,0,0,1,0,0,0,0,0},
                        {0,1,1,0,1,1,1,1,1,0},
                        {0,0,0,0,0,0,0,0,1,0},
                        {1,1,1,1,1,1,1,0,0,0}
                };
                break;
            case 4:
                maze = new int[][]{
                        {0,0,0,0,0,1,0,0,0,0},
                        {1,1,1,1,0,1,0,1,1,0},
                        {0,0,0,1,0,0,0,1,0,0},
                        {0,1,0,1,1,1,0,1,0,1},
                        {0,1,0,0,0,0,0,0,0,1},
                        {0,1,1,1,1,1,1,1,0,0},
                        {0,0,0,0,0,0,0,1,0,0},
                        {1,1,1,1,1,1,0,1,1,0},
                        {0,0,0,0,0,0,0,0,0,0},
                        {1,1,1,1,1,1,1,1,1,0}
                };
                break;
        }
    }
}