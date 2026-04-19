import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Database.initialize();

        JFrame frame = new JFrame("Snake");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel gamePanel = new GamePanel();
        frame.add(gamePanel, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Játék");
        JMenu scoresMenu = new JMenu("Toplista");
        JMenuItem newGame = new JMenuItem("Új játék");
        JMenuItem topTen = new JMenuItem("Top 10");

        gameMenu.add(newGame);
        scoresMenu.add(topTen);
        menuBar.add(gameMenu);
        menuBar.add(scoresMenu);
        frame.setJMenuBar(menuBar);

        newGame.addActionListener(e -> {
            frame.getContentPane().removeAll();
            GamePanel newPanel = new GamePanel();
            frame.getContentPane().add(newPanel, BorderLayout.CENTER);
            frame.revalidate();
            newPanel.requestFocusInWindow();
        });

        topTen.addActionListener(e -> {
            java.util.List<PlayerScore> scores = Database.getTopTen();
            StringBuilder sb = new StringBuilder("Top 10:\n");
            for (PlayerScore ps : scores) {
                sb.append(ps.name).append(" - ").append(ps.score).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        });

        frame.pack();
        frame.setVisible(true);
    }
}