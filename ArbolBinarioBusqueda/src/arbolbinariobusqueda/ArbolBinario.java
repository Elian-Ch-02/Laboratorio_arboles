package arbolbinariobusqueda;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class ArbolBinario {

    public NodoArbol raiz;

    public ArbolBinario() {
        raiz = null;
    }

    public ArbolBinario(NodoArbol raiz) {
        this.raiz = raiz;
    }

    public void insertar(int valor) {
        if (raiz == null) {
            raiz = new NodoArbol(valor, null, null, null);
            raiz.nivel = 0;
        } else {
            raiz = raiz.insertar(valor, raiz, raiz.nivel + 1);
        }
    }

    public void eliminar(int valor) {
        if (raiz == null) {
            System.out.println("El árbol está vacío");
        } else {
            raiz = raiz.eliminar(valor, raiz);
        }
    }

    public boolean buscar(int valor) {
        if (raiz == null) return false;
        return raiz.buscar(valor, raiz);
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public void dibujarArbol(Graphics g) {
        if (raiz == null) return;

        Color colorRelleno = new Color(100, 149, 237); // Azul cornflower
        Color colorTexto = Color.WHITE;
        Color colorBorde = Color.BLACK;

        g.setFont(new Font("Arial", Font.BOLD, 14));

        raiz.posicionNodo(60, 50);        // Posición inicial del raíz

        raiz.dibujarRamas(g);
        raiz.dibujarNodo(g, colorRelleno, colorTexto, colorBorde);
    }

    // Recorridos
    public String recorridoInOrden() {
        if (raiz == null) return "Árbol vacío";
        StringBuilder resultado = new StringBuilder();
        raiz.recorridoInOrden(resultado);
        return resultado.toString().trim();
    }

    public String recorridoPreOrden() {
        if (raiz == null) return "Árbol vacío";
        StringBuilder resultado = new StringBuilder();
        raiz.recorridoPreOrden(resultado);
        return resultado.toString().trim();
    }

    public String recorridoPostOrden() {
        if (raiz == null) return "Árbol vacío";
        StringBuilder resultado = new StringBuilder();
        raiz.recorridoPostOrden(resultado);
        return resultado.toString().trim();
    }

    public int calcularAltura() {
        if (raiz == null) return 0;
        return raiz.calcularAltura();
    }

    public int contarNodos() {
        if (raiz == null) return 0;
        return raiz.contarNodos();
    }

    public int sumarNodos() {
        if (raiz == null) return 0;
        return raiz.sumarNodos();
    }

    public int encontrarMaximo() {
        if (raiz == null) throw new IllegalStateException("El árbol está vacío");
        NodoArbol actual = raiz;
        while (actual.derecho != null) actual = actual.derecho;
        return actual.info;
    }

    public int encontrarMinimo() {
        if (raiz == null) throw new IllegalStateException("El árbol está vacío");
        NodoArbol actual = raiz;
        while (actual.izquierdo != null) actual = actual.izquierdo;
        return actual.info;
    }

    public boolean estaBalanceado() {
        return verificarBalance(raiz);
    }

    private boolean verificarBalance(NodoArbol nodo) {
        if (nodo == null) return true;
        int alturaIzq = nodo.izquierdo == null ? 0 : nodo.izquierdo.calcularAltura();
        int alturaDer = nodo.derecho == null ? 0 : nodo.derecho.calcularAltura();
        if (Math.abs(alturaIzq - alturaDer) > 1) return false;
        return verificarBalance(nodo.izquierdo) && verificarBalance(nodo.derecho);
    }

    public int sumarMultiplos(int divisor) {
        if (raiz == null) return 0;
        return sumarMultiplosRecursivo(raiz, divisor);
    }

    private int sumarMultiplosRecursivo(NodoArbol nodo, int divisor) {
        if (nodo == null) return 0;
        int suma = (nodo.info % divisor == 0) ? nodo.info : 0;
        suma += sumarMultiplosRecursivo(nodo.izquierdo, divisor);
        suma += sumarMultiplosRecursivo(nodo.derecho, divisor);
        return suma;
    }

    public void limpiar() {
        raiz = null;
    }
}
