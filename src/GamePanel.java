import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Random;

public class GamePanel extends JPanel {

    private Snake snake;
    private List<Rock> rocks;
    private Food food;
    private int score;
    private Timer timer;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        snake.render(g);
        for(Rock r : rocks){
            r.Render(g);
        }
        food.Render(g);
    }

    protected void checkCollisions(){
        int headX = snake.getHead().getX();
        int headY = snake.getHead().getY();

        if(headX > 19 || headX < 0 || headY > 19 || headY < 0) gameOver();
        if(snake.selfCollision()) gameOver();

        for(Rock r : rocks){
            if(r.getX() == headX && r.getY() == headY){
                gameOver();
            }
        }

        if(food.getX() == headX && food.getY() == headY){
            snake.grow();
            food = spawnFood();
            score+=1;
        }

    }

    protected void gameOver(){
        timer.stop();
        String name = JOptionPane.showInputDialog(null, "Haha elbasztad! :D És csak ennyi pontod lett: " + score + "\nAdd meg a neved te szerencsétlen: ");
        if (name != null && !name.isEmpty()){
            Database.saveScore(name, score);
        }
    }

    protected Food spawnFood(){
        Random random = new Random();
        boolean isFreeSpot;
        int x, y;
        do{
           isFreeSpot = true;
           x = random.nextInt(20);
           y = random.nextInt(20);

           for(Rock r : rocks){
               if (r.getY() == y && r.getX() == x){
                   isFreeSpot = false;
               }
           }

           if (snake.occupies(x,y)) isFreeSpot = false;

        } while(!isFreeSpot);
        return new Food(x,y);
    }

    public GamePanel() {
        setPreferredSize(new Dimension(600, 600));
        setFocusable(true);
        rocks = LevelLoader.loadLevel("src/level1.txt");
        snake = new Snake();
        food = spawnFood();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_W -> snake.setDirection(Direction.UP);
                    case KeyEvent.VK_S -> snake.setDirection(Direction.DOWN);
                    case KeyEvent.VK_A -> snake.setDirection(Direction.LEFT);
                    case KeyEvent.VK_D -> snake.setDirection(Direction.RIGHT);
                }
            }
        });

        timer = new Timer(150, e -> {
            snake.move();
            checkCollisions();
            repaint();
        });
        timer.start();
    }
}
