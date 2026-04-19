import java.awt.*;

public class SnakeBody extends SnakeSegment{

    public SnakeBody(int x, int y)
    {
        this.pos_x = x;
        this.pos_y = y;
    }

    protected void Render(Graphics g)
    {
        g.setColor(Color.getHSBColor(0.35f, 1.0f,0.2f));
        g.fillRect(pos_x * TILE_SIZE, pos_y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }
}
