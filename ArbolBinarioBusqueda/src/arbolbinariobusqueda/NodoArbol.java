package arbolbinariobusqueda;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;

public class NodoArbol {

    public int info;
    public NodoArbol izquierdo;
    public NodoArbol derecho;
    public NodoArbol padre;
    public int altura;
    public int nivel;

    private static final int RADIO = 30;
    private static final int DISTANCIA_H = 80;
    private static final int DISTANCIA_V = 60;

    private int coordenadaX;
    int coordenadaY;

    // Constructores
    public NodoArbol() {
        izquierdo = null;
        derecho = null;
        padre = null;
        altura = 0;
        nivel = 0;
    }

    public NodoArbol(int info, NodoArbol izquierdo, NodoArbol derecho, NodoArbol padre) {
        this.info = info;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
        this.padre = padre;
        altura = 0;
        nivel = 0;
    }

    // Inserción recursiva
    // En NodoArbol.java → método insertar
public NodoArbol insertar(int x, NodoArbol t, int level) {
    if (t == null) {
        t = new NodoArbol(x, null, null, null);
        t.nivel = level;
    } else if (x < t.info) {
        level++;
        t.izquierdo = insertar(x, t.izquierdo, level);
    } else if (x > t.info) {
        level++;
        t.derecho = insertar(x, t.derecho, level);
    }
    // ← Se eliminó el else con System.out.println
    return t;
}

    // Eliminación recursiva
    public NodoArbol eliminar(int x, NodoArbol t) {
        if (t == null) {
            System.out.println("Nodo NO Existente en el Árbol");
            return t;
        }

        if (x < t.info) {
            t.izquierdo = eliminar(x, t.izquierdo);
        } else if (x > t.info) {
            t.derecho = eliminar(x, t.derecho);
        } else {
            // Caso 1: 0 o 1 hijo
            if (t.izquierdo == null) return t.derecho;
            else if (t.derecho == null) return t.izquierdo;

            // Caso 2: 2 hijos → sucesor (mínimo del subárbol derecho)
            t.info = encontrarMinimo(t.derecho);
            t.derecho = eliminar(t.info, t.derecho);
        }
        return t;
    }

    private int encontrarMinimo(NodoArbol nodo) {
        int minimo = nodo.info;
        while (nodo.izquierdo != null) {
            minimo = nodo.izquierdo.info;
            nodo = nodo.izquierdo;
        }
        return minimo;
    }

    // Búsqueda recursiva
    public boolean buscar(int x, NodoArbol t) {
        if (t == null) return false;
        if (x < t.info) return buscar(x, t.izquierdo);
        else if (x > t.info) return buscar(x, t.derecho);
        return true;
    }

    // Cálculo de coordenadas para dibujo (nota: puede solapar en árboles muy desbalanceados a la izquierda)
    public int posicionNodo(int xmin, int ymin) {
        coordenadaY = ymin;
        if (izquierdo != null) {
            izquierdo.posicionNodo(xmin, ymin + DISTANCIA_V);
        }
        coordenadaX = xmin;
        xmin += DISTANCIA_H;
        if (derecho != null) {
            xmin = derecho.posicionNodo(xmin, ymin + DISTANCIA_V);
        }
        return xmin;
    }

    // Dibujo de ramas
    public void dibujarRamas(Graphics g) {
        if (izquierdo != null) {
            g.drawLine(coordenadaX, coordenadaY, izquierdo.coordenadaX, izquierdo.coordenadaY);
            izquierdo.dibujarRamas(g);
        }
        if (derecho != null) {
            g.drawLine(coordenadaX, coordenadaY, derecho.coordenadaX, derecho.coordenadaY);
            derecho.dibujarRamas(g);
        }
    }

    // Dibujo del nodo
    public void dibujarNodo(Graphics g, Color colorRelleno, Color colorTexto, Color colorBorde) {
        g.setColor(colorRelleno);
        g.fillOval(coordenadaX - RADIO / 2, coordenadaY - RADIO / 2, RADIO, RADIO);
        g.setColor(colorBorde);
        g.drawOval(coordenadaX - RADIO / 2, coordenadaY - RADIO / 2, RADIO, RADIO);
        g.setColor(colorTexto);

        String texto = String.valueOf(info);
        FontMetrics fm = g.getFontMetrics();
        int textoAncho = fm.stringWidth(texto);
        int textoAlto = fm.getAscent();
        g.drawString(texto, coordenadaX - textoAncho / 2, coordenadaY + textoAlto / 4);

        if (izquierdo != null) izquierdo.dibujarNodo(g, colorRelleno, colorTexto, colorBorde);
        if (derecho != null) derecho.dibujarNodo(g, colorRelleno, colorTexto, colorBorde);
    }

    // Recorridos
    public void recorridoInOrden(StringBuilder resultado) {
        if (izquierdo != null) izquierdo.recorridoInOrden(resultado);
        resultado.append(info).append(" ");
        if (derecho != null) derecho.recorridoInOrden(resultado);
    }

    public void recorridoPreOrden(StringBuilder resultado) {
        resultado.append(info).append(" ");
        if (izquierdo != null) izquierdo.recorridoPreOrden(resultado);
        if (derecho != null) derecho.recorridoPreOrden(resultado);
    }

    public void recorridoPostOrden(StringBuilder resultado) {
        if (izquierdo != null) izquierdo.recorridoPostOrden(resultado);
        if (derecho != null) derecho.recorridoPostOrden(resultado);
        resultado.append(info).append(" ");
    }

    // Altura, conteo y suma
    public int calcularAltura() {
        int alturaIzq = (izquierdo == null) ? 0 : izquierdo.calcularAltura();
        int alturaDer = (derecho == null) ? 0 : derecho.calcularAltura();
        return 1 + Math.max(alturaIzq, alturaDer);
    }

    public int contarNodos() {
        int contador = 1;
        if (izquierdo != null) contador += izquierdo.contarNodos();
        if (derecho != null) contador += derecho.contarNodos();
        return contador;
    }

    public int sumarNodos() {
        int suma = info;
        if (izquierdo != null) suma += izquierdo.sumarNodos();
        if (derecho != null) suma += derecho.sumarNodos();
        return suma;
    }
}
