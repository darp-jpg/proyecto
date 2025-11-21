package Ventana;

import Personajes.Enemigo;
import Personajes.Jugador;
import crecimiento.Comida;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    Jugador jugador = new Jugador(100, 100, 50);
    Enemigo enemigo = new Enemigo(800, 500, 50);

    ArrayList<Comida> comidas = new ArrayList<>();
    Timer timer = new Timer(10, this);
    Random rand = new Random();

    int nivel = 1;

    public GamePanel() {
        setFocusable(true);
        addKeyListener(this);

        int w = Math.max(getWidth(), 900);
        int h = Math.max(getHeight(), 700);
        generarComidas(5, w, h);
        timer.start();
    }


    public void generarComidas(int n, int panelW, int panelH) {
        for (int i = 0; i < n; i++) comidas.add(new Comida(panelW, panelH));
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);


        Graphics2D g2 = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0, 0, Color.YELLOW, 0, getHeight(), Color.ORANGE);
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());

        jugador.draw(g);
        enemigo.draw(g);

        for (Comida c : comidas) c.draw(g);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        enemigo.mover(getWidth(), getHeight());

        Rectangle rJugador = jugador.getRect();
        Rectangle rEnemigo = enemigo.getRect();


        int comidasComidas = 0;
        Iterator<Comida> it = comidas.iterator();
        while (it.hasNext()) {
            Comida c = it.next();
            if (rJugador.intersects(c.getRect())) {
                jugador.crecer(4);
                it.remove();
                comidasComidas++;
            }
        }

        for (int i = 0; i < comidasComidas; i++) comidas.add(new Comida(Math.max(getWidth(), 100), Math.max(getHeight(), 100)));


        if (rJugador.intersects(rEnemigo)) {
            if (jugador.size > enemigo.size) {
                subirNivel();
            } else {
                perder("El enemigo era más grande y te comió");
            }
        }


        keepPlayerInside();

        repaint();
    }

    private void keepPlayerInside() {
        if (jugador.x < 0) jugador.x = 0;
        if (jugador.y < 0) jugador.y = 0;
        if (jugador.x + jugador.size > getWidth()) jugador.x = Math.max(0, getWidth() - jugador.size);
        if (jugador.y + jugador.size > getHeight()) jugador.y = Math.max(0, getHeight() - jugador.size);
    }

    public void subirNivel() {
        nivel++;

        if (nivel > 5) {
            ganar();
            return;
        }


        int nuevoTamaño = enemigo.size + 30;


        int w = Math.max(getWidth(), 100);
        int h = Math.max(getHeight(), 100);

        enemigo = new Enemigo(
                rand.nextInt(Math.max(1, w - nuevoTamaño)),
                rand.nextInt(Math.max(1, h - nuevoTamaño)),
                nuevoTamaño
        );


        comidas.clear();
        generarComidas(5, Math.max(getWidth(), 100), Math.max(getHeight(), 100));


        JOptionPane.showMessageDialog(this, "¡Nivel " + nivel + "!\nEl enemigo es más grande ahora.");
    }

    public void ganar() {
        timer.stop();
        JOptionPane.showMessageDialog(this, "¡GANASTE! Venciste a los 5 enemigos.");
        System.exit(0);
    }

    public void perder(String msg) {
        timer.stop();
        JOptionPane.showMessageDialog(this, "PERDISTE: " + msg);
        System.exit(0);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        jugador.mover(e.getKeyCode());
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}