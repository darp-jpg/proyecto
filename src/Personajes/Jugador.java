package Personajes;

import java.awt.*;
import java.awt.event.KeyEvent;

public class Jugador {
    public int x, y;
    public int size;

    public Jugador(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void mover(int key) {
        if (key == KeyEvent.VK_W) y -= 10;
        if (key == KeyEvent.VK_S) y += 10;
        if (key == KeyEvent.VK_A) x -= 10;
        if (key == KeyEvent.VK_D) x += 10;
    }

    public void crecer(int n) {
        size += n;
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillOval(x, y, size, size);
    }

    public Rectangle getRect() {
        return new Rectangle(x, y, size, size);
    }
}