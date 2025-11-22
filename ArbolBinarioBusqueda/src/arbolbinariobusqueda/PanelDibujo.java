/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolbinariobusqueda;

/**
 *
 * @author Elian
 */


import java.awt.*;
import javax.swing.*;

public class PanelDibujo extends JPanel {

    private ArbolBinario arbol;

    public PanelDibujo(ArbolBinario arbol) {
        this.arbol = arbol;
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 500));
    }

    public void setArbol(ArbolBinario arbol) {
        this.arbol = arbol;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (arbol == null || arbol.estaVacio()) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g.setColor(Color.GRAY);
            String mensaje = "Árbol vacío - Inserte nodos para visualizar";
            FontMetrics fm = g.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(mensaje)) / 2;
            int y = getHeight() / 2;
            g.drawString(mensaje, x, y);
        } else {
            arbol.dibujarArbol(g);
        }
    }
}
