/**
 *
 * @author Elian
 */

package arbolbinariobusqueda;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class FormularioArbol extends JFrame {

    private ArbolBinario miArbol;
    private PanelDibujo panelDibujo;

    private JTextField txtInsertar, txtEliminar, txtBuscar;
    private JButton btnInsertar, btnEliminar, btnBuscar, btnLimpiar;
    private JButton btnInOrden, btnPreOrden, btnPostOrden;
    private JButton btnAltura, btnContarNodos, btnSumarNodos, btnMaxMin, btnBalanceado;
    private JTextArea txtResultados;
    private JScrollPane scrollResultados;

    public FormularioArbol() {
        miArbol = new ArbolBinario();

        setTitle("Simulador de Árbol Binario de Búsqueda - IN2064 Estructuras de Datos");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
        agregarListeners();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Título
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(41, 128, 185));
        JLabel lblTitulo = new JLabel("Simulador de Árbol Binario de Búsqueda");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo);

        // Panel de dibujo
        panelDibujo = new PanelDibujo(miArbol);
        panelDibujo.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        // Panel derecho (controles)
        JPanel panelDerecho = new JPanel();
        panelDerecho.setLayout(new BoxLayout(panelDerecho, BoxLayout.Y_AXIS));
        panelDerecho.setPreferredSize(new Dimension(320, 0));

        // === Operaciones básicas ===
        JPanel pOper = new JPanel(new GridLayout(4, 2, 10, 10));
        pOper.setBorder(new TitledBorder("Operaciones Básicas"));

        pOper.add(new JLabel("Insertar:"));
        txtInsertar = new JTextField();
        pOper.add(txtInsertar);

        btnInsertar = new JButton("Insertar");
        pOper.add(btnInsertar);

        pOper.add(new JLabel("Eliminar:"));
        txtEliminar = new JTextField();
        pOper.add(txtEliminar);

        btnEliminar = new JButton("Eliminar");
        pOper.add(btnEliminar);

        pOper.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField();
        pOper.add(txtBuscar);

        btnBuscar = new JButton("Buscar");
        pOper.add(btnBuscar);

        btnLimpiar = new JButton("Limpiar Árbol");
        pOper.add(btnLimpiar);

        // === Recorridos ===
        JPanel pRec = new JPanel(new GridLayout(3, 1, 10, 10));
        pRec.setBorder(new TitledBorder("Recorridos"));

        btnInOrden = new JButton("In-Orden");
        pRec.add(btnInOrden);

        btnPreOrden = new JButton("Pre-Orden");
        pRec.add(btnPreOrden);

        btnPostOrden = new JButton("Post-Orden");
        pRec.add(btnPostOrden);

        // === Estadísticas ===
        JPanel pEst = new JPanel(new GridLayout(5, 1, 10, 10));
        pEst.setBorder(new TitledBorder("Estadísticas"));

        btnAltura = new JButton("Altura del Árbol");
        pEst.add(btnAltura);

        btnContarNodos = new JButton("Contar Nodos");
        pEst.add(btnContarNodos);

        btnSumarNodos = new JButton("Sumar Valores");
        pEst.add(btnSumarNodos);

        btnMaxMin = new JButton("Máx / Mín");
        pEst.add(btnMaxMin);

        btnBalanceado = new JButton("¿Está Balanceado?");
        pEst.add(btnBalanceado);

        // Resultados
        JPanel pRes = new JPanel(new BorderLayout());
        pRes.setBorder(new TitledBorder("Resultados"));
        txtResultados = new JTextArea(8, 1);
        txtResultados.setEditable(false);
        scrollResultados = new JScrollPane(txtResultados);
        pRes.add(scrollResultados);

        panelDerecho.add(pOper);
        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(pRec);
        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(pEst);
        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(pRes);

        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelDibujo, BorderLayout.CENTER);
        panelPrincipal.add(panelDerecho, BorderLayout.EAST);

        add(panelPrincipal);
    }

    private void agregarListeners() {
        btnInsertar.addActionListener(e -> insertarNodo());
        btnEliminar.addActionListener(e -> eliminarNodo());
        btnBuscar.addActionListener(e -> buscarNodo());
        btnLimpiar.addActionListener(e -> limpiarArbol());

        btnInOrden.addActionListener(e -> txtResultados.setText("In-Orden: " + miArbol.recorridoInOrden()));
        btnPreOrden.addActionListener(e -> txtResultados.setText("Pre-Orden: " + miArbol.recorridoPreOrden()));
        btnPostOrden.addActionListener(e -> txtResultados.setText("Post-Orden: " + miArbol.recorridoPostOrden()));

        btnAltura.addActionListener(e -> txtResultados.setText("Altura del árbol: " + miArbol.calcularAltura()));
        btnContarNodos.addActionListener(e -> txtResultados.setText("Cantidad de nodos: " + miArbol.contarNodos()));
        btnSumarNodos.addActionListener(e -> txtResultados.setText("Suma de valores: " + miArbol.sumarNodos()));

        btnMaxMin.addActionListener(e -> {
            if (miArbol.estaVacio()) {
                txtResultados.setText("Árbol vacío");
                return;
            }
            txtResultados.setText("Máximo: " + miArbol.encontrarMaximo() + " | Mínimo: " + miArbol.encontrarMinimo());
        });

        btnBalanceado.addActionListener(e -> {
            String msj = miArbol.estaBalanceado() ? "SÍ está balanceado" : "NO está balanceado";
            txtResultados.setText("¿Balanceado? → " + msj);
        });
    }

    private void insertarNodo() {
        String texto = txtInsertar.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int valor = Integer.parseInt(texto);
            if (miArbol.buscar(valor)) {
                JOptionPane.showMessageDialog(this, "El valor " + valor + " ya existe", "Duplicado", JOptionPane.WARNING_MESSAGE);
                txtResultados.setText("✗ Duplicado: " + valor);
            } else {
                miArbol.insertar(valor);
                panelDibujo.repaint();
                txtResultados.setText("✓ Insertado: " + valor);
            }
            txtInsertar.setText("");
            txtInsertar.requestFocus();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número inválido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarNodo() {
        String texto = txtEliminar.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int valor = Integer.parseInt(texto);
            if (!miArbol.buscar(valor)) {
                JOptionPane.showMessageDialog(this, "Nodo no encontrado", "Error", JOptionPane.WARNING_MESSAGE);
                txtResultados.setText("✗ No existe: " + valor);
            } else {
                miArbol.eliminar(valor);
                panelDibujo.repaint();
                txtResultados.setText("✗ Eliminado: " + valor);
            }
            txtEliminar.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número inválido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarNodo() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) return;
        try {
            int valor = Integer.parseInt(texto);
            boolean encontrado = miArbol.buscar(valor);
            txtResultados.setText(encontrado ? "✓ Encontrado: " + valor : "✗ No encontrado: " + valor);
            txtBuscar.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número inválido", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarArbol() {
        if (miArbol.estaVacio()) {
            JOptionPane.showMessageDialog(this, "El árbol ya está vacío");
            return;
        }
        int op = JOptionPane.showConfirmDialog(this, "¿Eliminar todo el árbol?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            miArbol.limpiar();
            panelDibujo.repaint();
            txtResultados.setText("Árbol limpiado");
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new FormularioArbol().setVisible(true));
    }
}
