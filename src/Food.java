import java.awt.*;

public class Food extends GameEntity {

    @Override
    protected void Render(Graphics g){
        g.setColor(Color.red);
        g.fillRect(this.getX() * TILE_SIZE, this.getY() * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    public Food(int x, int y){
        this.pos_x = x;
        this.pos_y = y;
    }
}
