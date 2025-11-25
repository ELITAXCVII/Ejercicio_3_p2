import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel Principal;
    private JSpinner spnID;
    private JButton btnAgregar;
    private JList lstListar;
    private JList lstListarProductos;
    private JButton btnOrdenarPrecio;
    private JButton btnOrdenarID;
    private JButton btnBuscarID;
    private JTextField txtIDBUSCAR;
    private JButton btnBuscarNombre;
    private JTextField txtNOMBREBUSCAR;
    private JTextField txtNombre;
    private JTextField txtPrecio;

    InventarioProductos inventarioProductosp= new InventarioProductos();

    public void llenarJList() {
        DefaultListModel dlm= new DefaultListModel<>();
        for (Producto m: inventarioProductosp.getProductos()){
            dlm.addElement(m);
        }
        lstListar.setModel(dlm);
    }

    public void mostrarOrden(){
        DefaultListModel dm= new DefaultListModel<>();
        for (Producto m: inventarioProductosp.getProductos()){
            dm.addElement(m);
        }
        lstListarProductos.setModel(dm);
    }

    public Ventana() {
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id  = Integer.parseInt(spnID.getValue().toString());
                String nombre = txtNombre.getText();
                double precio = Double.parseDouble(txtPrecio.getText());

                if (inventarioProductosp.VerificarId(id)){
                    Producto p = new Producto(id, nombre, precio);
                    inventarioProductosp.agregar(p);
                    JOptionPane.showMessageDialog(null, "Se agregó el nuevo producto.");
                }else{
                    JOptionPane.showMessageDialog(null, "ID NO VALIDO.");
                }
                llenarJList();
            }
        });

        btnOrdenarPrecio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventarioProductosp.ordenarPorPrecio();
                mostrarOrden();
            }
        });


        btnOrdenarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                inventarioProductosp.ordenarId();
                mostrarOrden();
            }
        });


        btnBuscarID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(txtIDBUSCAR.getText());

                if (inventarioProductosp.buscarId(id)){
                    for (Producto p: inventarioProductosp.getProductos()){
                        if (p.getId() == id){
                            DefaultListModel m= new DefaultListModel();
                            m.addElement(p);
                            lstListarProductos.setModel(m);
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "No se esncontró el producto con ese id.");
                }
            }
        });

        btnBuscarNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNOMBREBUSCAR.getText();

                if (inventarioProductosp.buscarNombre(nombre)){
                    for (Producto p: inventarioProductosp.getProductos()){
                        if (p.getNombre().equals(nombre)){
                            DefaultListModel nm= new DefaultListModel();
                            nm.addElement(p);
                            lstListarProductos.setModel(nm);
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "No se esncontró el producto con ese nombre.");
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
