import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PredioView extends JFrame {

    private JComboBox<String> cmbCampo;
    private JTextField txtTiempo;
    private JTextField txtBuscar;
    private JButton btnBuscar;

    private JTable tabla;
    private DefaultTableModel modelo;

    private PredioController controlador;

    public PredioView() {

        controlador = new PredioController();
        controlador.cargarArchivo("predios.csv");

        setTitle("Ordenamiento Predios");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponents();

        cargarTodosLosDatos();

        setVisible(true);
    }

    private void initComponents() {

        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel(null);
        panelSuperior.setPreferredSize(new Dimension(1200, 60));

        cmbCampo = new JComboBox<>(new String[]{
                "NPN",
                "Municipio",
                "Direccion",
                "Ficha"
        });

        cmbCampo.setBounds(10, 15, 120, 30);

        txtTiempo = new JTextField();
        txtTiempo.setBounds(140, 15, 120, 30);
        txtTiempo.setEditable(false);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(270, 15, 100, 30);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(380, 15, 250, 30);

        panelSuperior.add(cmbCampo);
        panelSuperior.add(txtTiempo);
        panelSuperior.add(btnBuscar);
        panelSuperior.add(txtBuscar);

        add(panelSuperior, BorderLayout.NORTH);

        modelo = new DefaultTableModel();

        modelo.addColumn("#");
        modelo.addColumn("NPN");
        modelo.addColumn("Municipio");
        modelo.addColumn("Dirección");
        modelo.addColumn("Ficha");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscar());
    }

    private void cargarTodosLosDatos() {

        modelo.setRowCount(0);

        int fila = 1;

        for (Predio p : controlador.getPredios()) {

            modelo.addRow(new Object[]{
                    fila++,
                    p.getNpn(),
                    p.getMunicipio(),
                    p.getDireccion(),
                    p.getFicha()
            });
        }
    }

    private void buscar() {

        String criterio = txtBuscar.getText().trim();

        if (criterio.isEmpty()) {

            cargarTodosLosDatos();
            return;
        }

        int campo = cmbCampo.getSelectedIndex() + 1;

        btnBuscar.setEnabled(false);

        new Thread(() -> {

            long inicio = System.nanoTime();

            List<Predio> resultados =
                    controlador.buscar(
                            campo,
                            criterio
                    );

            long fin = System.nanoTime();

            SwingUtilities.invokeLater(() -> {

                modelo.setRowCount(0);

                int fila = 1;

                for (Predio p : resultados) {

                    modelo.addRow(new Object[]{
                            fila++,
                            p.getNpn(),
                            p.getMunicipio(),
                            p.getDireccion(),
                            p.getFicha()
                    });
                }

                txtTiempo.setText(
                        String.format(
                                "%.3f ms",
                                (fin - inicio) / 1000000.0
                        )
                );

                btnBuscar.setEnabled(true);
            });

        }).start();
    }
}