package crecimiento;

import java.awt.*;
import java.util.Random;

public class Comida {

    int x, y, size = 20;
    Random rand = new Random();


    public Comida() {
        this(900, 700);
    }


    public Comida(int panelW, int panelH) {
        int maxX = Math.max(1, panelW - size - 10);
        int maxY = Math.max(1, panelH - size - 10);
        x = rand.nextInt(maxX);
        y = rand.nextInt(maxY);
    }

    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillOval(x, y, size, size);

        g.setColor(Color.DARK_GRAY);
        g.drawOval(x, y, size, size);
    }

    public Rectangle getRect() {
        return new Rectangle(x, y, size, size);
    }
}
