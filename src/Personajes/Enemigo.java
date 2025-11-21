package Personajes;

import java.awt.*;
import java.util.Random;

public class Enemigo {
    public int x, y;
    public int size;
    int velX = 2, velY = 2;
    Random rand = new Random();

    public Enemigo(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void mover(int w, int h) {
        x += velX;
        y += velY;

        if (x <= 0 || x + size >= w) velX = -velX;
        if (y <= 0 || y + size >= h) velY = -velY;

    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x, y, size, size);
    }

    public Rectangle getRect() {
        return new Rectangle(x, y, size, size);
    }
}
