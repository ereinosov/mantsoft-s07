package contable;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::mostrar);
    }

    public static void mostrar() {
        JFrame ventana = new JFrame("Aplicacion de Facturacion Contable");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel contenido = new JPanel(new BorderLayout(12, 12));
        contenido.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        JTextField producto = new JTextField("Monitor");
        JTextField precio = new JTextField("125.00");
        JTextField cantidad = new JTextField("4");
        formulario.add(new JLabel("Producto"));
        formulario.add(producto);
        formulario.add(new JLabel("Precio unitario ($)"));
        formulario.add(precio);
        formulario.add(new JLabel("Cantidad"));
        formulario.add(cantidad);

        JTextArea resultado = new JTextArea(7, 30);
        resultado.setEditable(false);
        resultado.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JButton calcular = new JButton("Calcular factura");
        JButton limpiar = new JButton("Limpiar");
        JButton salir = new JButton("Salir");

        calcular.addActionListener(e -> {
            try {
                if (producto.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Ingrese el producto.");
                }
                Factura factura = new Calculadora().calcular(
                        new BigDecimal(precio.getText().trim().replace(',', '.')),
                        Integer.parseInt(cantidad.getText().trim()));
                resultado.setText("Subtotal:       $" + factura.subtotal
                        + "\nDescuento:      $" + factura.descuento
                        + "\nBase imponible: $" + factura.baseImponible
                        + "\nIVA (15%):      $" + factura.iva
                        + "\nTotal:          $" + factura.total);
            } catch (IllegalArgumentException ex) {
                resultado.setText("");
                JOptionPane.showMessageDialog(ventana, "Verifique los datos ingresados.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
        limpiar.addActionListener(e -> {
            producto.setText("");
            precio.setText("");
            cantidad.setText("");
            resultado.setText("");
        });
        salir.addActionListener(e -> ventana.dispose());

        JPanel botones = new JPanel();
        botones.add(calcular);
        botones.add(limpiar);
        botones.add(salir);

        contenido.add(formulario, BorderLayout.NORTH);
        contenido.add(new JScrollPane(resultado), BorderLayout.CENTER);
        contenido.add(botones, BorderLayout.SOUTH);

        ventana.setContentPane(contenido);
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
