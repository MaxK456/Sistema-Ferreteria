package controlador;

import dao.ProductoDAO;
import modelo.Producto;
import observer.ProductoObservable;
import vista.FrmProducto;
import vista.FrmListaProductos;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class ProductoController {
    private FrmProducto vista;
    private ProductoDAO productoDAO;

    public ProductoController(FrmProducto vista) {
        this.vista = vista;
        this.productoDAO = new ProductoDAO();
        iniciarEventos();
    }

    private void iniciarEventos() {
        vista.getBtnGuardar().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                guardarProducto();
            }
        });

        vista.getLblAgregar().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                vista.dispose(); // Cierra el formulario actual
            }
        });
    }

    private void guardarProducto() {
        try {
            String nombre = vista.getProductoTxt().getText().trim();
            String descripcion = vista.getDescripcionTxt().getText().trim();
            double precio = Double.parseDouble(vista.getPrecioTxt().getText().trim());
            int stock = Integer.parseInt(vista.getStockTxt().getText().trim());

            if (nombre.isEmpty() || descripcion.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Por favor completa todos los campos.");
                return;
            }

            Producto productoExistente = vista.getProductoEditar();
            boolean exito;

            if (productoExistente != null) {
                Producto actualizado = new Producto(productoExistente.getId(), nombre, descripcion, precio, stock);
                exito = productoDAO.actualizarProducto(actualizado);
            } else {
                Producto nuevo = new Producto(0, nombre, descripcion, precio, stock);
                exito = productoDAO.registrarProducto(nuevo);
            }

if (exito) {
    ProductoObservable.notificarObservers();
    String mensaje = (productoExistente != null)
            ? "Producto actualizado correctamente."
            : "Producto registrado correctamente.";
    JOptionPane.showMessageDialog(vista, "✅ " + mensaje);
    vista.dispose();

    // Siempre traemos al frente la lista, esté abierta o no
FrmListaProductos lista = FrmListaProductos.getInstancia();
lista.setVisible(true);
lista.setExtendedState(JFrame.NORMAL);
lista.toFront();


} else {
    JOptionPane.showMessageDialog(vista, "❌ Error al guardar producto.");
}


        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Por favor, ingresa valores numéricos válidos en precio y stock.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error inesperado: " + e.getMessage());
            e.printStackTrace(); // Para depuración en consola
        }
    }
}
