package Ventana;

import javax.swing.*;

public class Ventana extends JFrame {

    public Ventana() {
        setTitle("Quien come a quien");
        setSize(1000, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(new GamePanel());
        setVisible(true);



        }
    }
