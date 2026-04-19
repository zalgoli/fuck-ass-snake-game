import java.awt.*;

public abstract class GameEntity {

    protected int pos_x;
    protected int pos_y;
    protected static final int TILE_SIZE = 30;

    protected abstract void Render(Graphics g);

    public int getX()
    {
        return this.pos_x;
    }

    public int getY()
    {
        return this.pos_y;
    }

}
