import java.awt.*;

public class SnakeHead extends SnakeSegment{

    private Direction direction;

    public SnakeHead(int x, int y, Direction direction){
        this.pos_x = x;
        this.pos_y = y;
        this.direction = direction;
    }

    @Override
    protected void Render(Graphics g)
    {
        g.setColor(Color.getHSBColor(0.35f,1.0f,0.45f));
        g.fillRect(pos_x * TILE_SIZE, pos_y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    public Direction getDirection()
    {
        return this.direction;
    }

    public void setDirection(Direction d) {
        switch (direction) {
            case DOWN -> {
                if (d != Direction.UP) this.direction = d;
            }
            case UP -> {
                if (d != Direction.DOWN) this.direction = d;
            }
            case LEFT -> {
                if (d != Direction.RIGHT) this.direction = d;
            }
            case RIGHT -> {
                if (d != Direction.LEFT) this.direction = d;
            }
        }
    }
}
