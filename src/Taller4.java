import java.io.*;
import java.util.*;
import java.awt.*;
import javax.swing.*;

class Factura {
    private String numeroFactura;
    private String fecha;
    private String cliente;
    private String detalleProducto;
    private int cantidad;
    private double precioUnitario;

    public Factura(String numeroFactura, String fecha, String cliente,
                   String detalleProducto, int cantidad, double precioUnitario) {
        this.numeroFactura = numeroFactura;
        this.fecha = fecha;
        this.cliente = cliente;
        this.detalleProducto = detalleProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getNumeroFactura() { return numeroFactura; }
    public String getFecha() { return fecha; }
    public String getCliente() { return cliente; }
    public String getDetalleProducto() { return detalleProducto; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }

    public double getSubtotal() {
        return cantidad * precioUnitario;
    }

    public double getIVA() {
        return getSubtotal() * 0.12;
    }

    public double getTotal() {
        return getSubtotal() + getIVA();
    }

    @Override
    public String toString() {
        return "Factura N°: " + numeroFactura +
               "\nFecha: " + fecha +
               "\nCliente: " + cliente +
               "\nProducto: " + detalleProducto +
               "\nCantidad: " + cantidad +
               "\nPrecio Unitario: " + precioUnitario +
               "\nSubtotal: " + getSubtotal() +
               "\nIVA: " + getIVA() +
               "\nTotal: " + getTotal() + "\n";
    }
}

//  Gestor de facturas
class FacturaManager {
    private ArrayList<Factura> facturas = new ArrayList<>();

    public void agregarFactura(Factura f) {
        facturas.add(f);
    }

    public Factura buscarFactura(String numero) {
        for (Factura f : facturas) {
            if (f.getNumeroFactura().equalsIgnoreCase(numero)) {
                return f;
            }
        }
        return null;
    }

    public ArrayList<Factura> getFacturas() {
        return facturas;
    }
}

//  Gestor de Archivos TXT
class ArchivoManager {

    public static void guardarFacturasTXT(ArrayList<Factura> lista, String ruta) {
        try {
            FileWriter fw = new FileWriter(ruta);
            PrintWriter pw = new PrintWriter(fw);

            for (Factura f : lista) {
                pw.println("Factura: " + f.getNumeroFactura());
                pw.println("Cliente: " + f.getCliente());
                pw.println("Total: " + f.getTotal());
                pw.println("----------------------------------");
            }

            pw.close();
            JOptionPane.showMessageDialog(null, "Archivo creado en:\n" + ruta);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar archivo: " + e.getMessage());
        }
    }
}

//  Ventana Principal con MENÚ
public class Taller4 {

    private static FacturaManager gestor = new FacturaManager();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> mostrarMenu());
    }

    public static void mostrarMenu() {

        JFrame frame = new JFrame("Sistema de Facturación");
        frame.setSize(450, 300);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(4, 1));

        JButton btn1 = new JButton("1. Registrar Factura");
        JButton btn2 = new JButton("2. Consulta Específica");
        JButton btn3 = new JButton("3. Exportar Facturas a TXT");
        JButton btn4 = new JButton("4. Salir");

        btn1.addActionListener(e -> registrarFactura());
        btn2.addActionListener(e -> consultaEspecifica());
        btn3.addActionListener(e -> exportarArchivo());
        btn4.addActionListener(e -> System.exit(0));

        frame.add(btn1);
        frame.add(btn2);
        frame.add(btn3);
        frame.add(btn4);

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Registrar factura 
    public static void registrarFactura() {

        JTextField num = new JTextField();
        JTextField fecha = new JTextField();
        JTextField cliente = new JTextField();
        JTextField detalle = new JTextField();
        JTextField cantidad = new JTextField();
        JTextField precio = new JTextField();

        Object[] campos = {
            "Número de Factura:", num,
            "Fecha:", fecha,
            "Cliente:", cliente,
            "Detalle Producto:", detalle,
            "Cantidad:", cantidad,
            "Precio Unitario:", precio
        };

        int opcion = JOptionPane.showConfirmDialog(null, campos,
                "Registro de Factura", JOptionPane.OK_CANCEL_OPTION);

        if (opcion == JOptionPane.OK_OPTION) {
            try {
                Factura f = new Factura(
                        num.getText(),
                        fecha.getText(),
                        cliente.getText(),
                        detalle.getText(),
                        Integer.parseInt(cantidad.getText()),
                        Double.parseDouble(precio.getText())
                );

                gestor.agregarFactura(f);
                JOptionPane.showMessageDialog(null, "Factura registrada correctamente.");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error en los datos ingresados.");
            }
        }
    }

    // Consulta específica
    public static void consultaEspecifica() {

        String numero = JOptionPane.showInputDialog("Ingrese el número de factura:");

        if (numero == null) return;

        Factura f = gestor.buscarFactura(numero);

        if (f == null) {
            JOptionPane.showMessageDialog(null, "Factura no se encuentra registrada.");
        } else {
            JOptionPane.showMessageDialog(null, f.toString());
        }
    }

    // Exportar facturas a archivo TXT
    public static void exportarArchivo() {

        String ruta = "facturas_exportadas.txt";
        ArchivoManager.guardarFacturasTXT(gestor.getFacturas(), ruta);
    }

}