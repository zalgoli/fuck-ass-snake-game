import java.util.LinkedList;
import java.awt.*;

public class Snake{

    private LinkedList<SnakeSegment> snake;

    public Snake(){
        this.snake = new LinkedList<>();
        snake.add(new SnakeHead(10,10,Direction.RIGHT));
        snake.add(new SnakeBody(9,10));
    }

    public void move(){
        SnakeHead head = (SnakeHead) snake.getFirst();
        int newX = head.pos_x;
        int newY = head.pos_y;

        switch(head.getDirection())
        {
            case UP -> newY -= 1;
            case DOWN -> newY += 1;
            case RIGHT -> newX += 1;
            case LEFT -> newX -= 1;
        }

        snake.removeLast();
        snake.addFirst(new SnakeHead(newX, newY, head.getDirection()));
    }

    public void grow(){
        SnakeHead head = (SnakeHead) snake.getFirst();
        int newX = head.pos_x;
        int newY = head.pos_y;

        switch(head.getDirection()) {
            case UP -> newY -= 1;
            case DOWN -> newY += 1;
            case RIGHT -> newX += 1;
            case LEFT -> newX -= 1;
        }
        // removeLast() NINCS - ettől nő!
        snake.addFirst(new SnakeHead(newX, newY, head.getDirection()));
    }

    public boolean selfCollision(){
        SnakeHead h = (SnakeHead) snake.getFirst();
        int headX = h.getX();
        int headY = h.getY();

        for (SnakeSegment s : snake){
            if(s instanceof SnakeBody){
                if(s.getX() == headX && s.getY() == headY){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean occupies(int x, int y){
        for(SnakeSegment s : snake){
            if (s.getX() == x && s.getY() == y){
                return true;
            }
        }
        return false;
    }

    public void setDirection(Direction d){
        SnakeHead head = (SnakeHead) snake.getFirst();
        head.setDirection(d);
    }

    public void render(Graphics g){
        for(SnakeSegment s : snake){
            s.Render(g);
        }
    }

    public SnakeHead getHead(){
        return (SnakeHead) snake.getFirst();
    }

}
