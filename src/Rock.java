import java.awt.*;

public class Rock extends GameEntity{

    @Override
    protected void Render(Graphics g){
        g.setColor(Color.BLACK);
        g.fillRect(this.pos_x * TILE_SIZE, this.pos_y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    public Rock(int x, int y){
        this.pos_x = x;
        this.pos_y = y;
    }
}
