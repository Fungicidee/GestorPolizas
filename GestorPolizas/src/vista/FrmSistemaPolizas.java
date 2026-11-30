package vista;

import dao.*;
import modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;

public class FrmSistemaPolizas extends JFrame {

    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private final PolizaDAO polizaDAO = new PolizaDAO();

    // Componentes Clientes
    private JTextField txtIdCliente, txtNombreCli, txtTelCli, txtDirCli, txtCorreoCli, txtIneCli;
    private JTable tblClientes;
    private DefaultTableModel modClientes;

    // Componentes Vehículos
    private JTextField txtIdVehiculo, txtIdCliVeh, txtPlacas, txtSerie, txtMarca, txtModelo, txtAnio;
    private JTable tblVehiculos;
    private DefaultTableModel modVehiculos;

    // Componentes Pólizas
    private JTextField txtIdPoliza, txtIdAgentePol, txtIdCliPol, txtIdVehPol, txtIdAsegPol;
    private JTextField txtNumPoliza, txtFechaIni, txtFechaVen, txtCosto, txtIdCobertura, txtCantCobertura;
    private JComboBox<String> cmbEstadoPol;
    private JTable tblPolizas;
    private DefaultTableModel modPolizas;

    public FrmSistemaPolizas() {
        setTitle("Sistema Gestor de Pólizas - Fase 4");
        setSize(980, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("1. Gestión de Clientes", crearPanelClientes());
        tabs.addTab("2. Gestión de Vehículos", crearPanelVehiculos());
        tabs.addTab("3. Gestión de Pólizas", crearPanelPolizas());

        add(tabs);
        cargarTablaClientes();
        cargarTablaVehiculos();
        cargarTablaPolizas();
    }

    // ==================== MÓDULO 1: CLIENTES ====================
    private JPanel crearPanelClientes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(4, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));

        txtIdCliente = new JTextField(); txtIdCliente.setEditable(false);
        txtNombreCli = new JTextField();
        txtTelCli = new JTextField();
        txtDirCli = new JTextField();
        txtCorreoCli = new JTextField();
        txtIneCli = new JTextField();

        form.add(new JLabel("ID Cliente:")); form.add(txtIdCliente);
        form.add(new JLabel("Nombre Completo:")); form.add(txtNombreCli);
        form.add(new JLabel("Teléfono:")); form.add(txtTelCli);
        form.add(new JLabel("Dirección:")); form.add(txtDirCli);
        form.add(new JLabel("Correo:")); form.add(txtCorreoCli);
        form.add(new JLabel("INE (Obligatorio):")); form.add(txtIneCli);

        JPanel botones = new JPanel();
        JButton btnGuardar = new JButton("Registrar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        botones.add(btnGuardar); botones.add(btnActualizar); botones.add(btnEliminar); botones.add(btnLimpiar);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(botones, BorderLayout.SOUTH);

        modClientes = new DefaultTableModel(new String[]{"ID", "Despacho", "Nombre", "Teléfono", "Dirección", "Correo", "INE"}, 0);
        tblClientes = new JTable(modClientes);

        tblClientes.getSelectionModel().addListSelectionListener(e -> {
            int fila = tblClientes.getSelectedRow();
            if (fila >= 0) {
                txtIdCliente.setText(modClientes.getValueAt(fila, 0).toString());
                txtNombreCli.setText(modClientes.getValueAt(fila, 2).toString());
                txtTelCli.setText(modClientes.getValueAt(fila, 3).toString());
                txtDirCli.setText(modClientes.getValueAt(fila, 4).toString());
                txtCorreoCli.setText(modClientes.getValueAt(fila, 5).toString());
                txtIneCli.setText(modClientes.getValueAt(fila, 6).toString());
            }
        });

        btnGuardar.addActionListener(e -> {
            if (txtNombreCli.getText().isEmpty() || txtIneCli.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre e INE son obligatorios (RN-05).");
                return;
            }
            Cliente c = new Cliente(0, 1, txtNombreCli.getText(), txtTelCli.getText(), txtDirCli.getText(), txtCorreoCli.getText(), txtIneCli.getText());
            if (clienteDAO.registrar(c)) {
                JOptionPane.showMessageDialog(this, "Cliente registrado.");
                cargarTablaClientes();
                limpiarClientes();
            }
        });

        btnActualizar.addActionListener(e -> {
            if (txtIdCliente.getText().isEmpty()) return;
            Cliente c = new Cliente(Integer.parseInt(txtIdCliente.getText()), 1, txtNombreCli.getText(), txtTelCli.getText(), txtDirCli.getText(), txtCorreoCli.getText(), txtIneCli.getText());
            if (clienteDAO.actualizar(c)) {
                JOptionPane.showMessageDialog(this, "Cliente actualizado.");
                cargarTablaClientes();
            }
        });

        btnEliminar.addActionListener(e -> {
            if (txtIdCliente.getText().isEmpty()) return;
            if (clienteDAO.eliminar(Integer.parseInt(txtIdCliente.getText()))) {
                JOptionPane.showMessageDialog(this, "Cliente eliminado.");
                cargarTablaClientes();
                limpiarClientes();
            } else {
                JOptionPane.showMessageDialog(this, "No se puede eliminar: tiene vehículos o pólizas asociadas (RN-09).");
            }
        });

        btnLimpiar.addActionListener(e -> limpiarClientes());

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblClientes), BorderLayout.CENTER);
        return panel;
    }

    private void cargarTablaClientes() {
        modClientes.setRowCount(0);
        for (Cliente c : clienteDAO.listar()) {
            modClientes.addRow(new Object[]{c.getIdCliente(), c.getIdDespacho(), c.getNombre(), c.getTelefono(), c.getDireccion(), c.getCorreo(), c.getIne()});
        }
    }

    private void limpiarClientes() {
        txtIdCliente.setText(""); txtNombreCli.setText(""); txtTelCli.setText("");
        txtDirCli.setText(""); txtCorreoCli.setText(""); txtIneCli.setText("");
    }

    // ==================== MÓDULO 2: VEHÍCULOS ====================
    private JPanel crearPanelVehiculos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(4, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Vehículo"));

        txtIdVehiculo = new JTextField(); txtIdVehiculo.setEditable(false);
        txtIdCliVeh = new JTextField();
        txtPlacas = new JTextField();
        txtSerie = new JTextField();
        txtMarca = new JTextField();
        txtModelo = new JTextField();
        txtAnio = new JTextField();

        form.add(new JLabel("ID Vehículo:")); form.add(txtIdVehiculo);
        form.add(new JLabel("ID Cliente Propietario:")); form.add(txtIdCliVeh);
        form.add(new JLabel("Placas:")); form.add(txtPlacas);
        form.add(new JLabel("Número de Serie (NIV):")); form.add(txtSerie);
        form.add(new JLabel("Marca:")); form.add(txtMarca);
        form.add(new JLabel("Modelo:")); form.add(txtModelo);
        form.add(new JLabel("Año:")); form.add(txtAnio);

        JPanel botones = new JPanel();
        JButton btnGuardar = new JButton("Registrar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        botones.add(btnGuardar); botones.add(btnActualizar); botones.add(btnEliminar); botones.add(btnLimpiar);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(botones, BorderLayout.SOUTH);

        modVehiculos = new DefaultTableModel(new String[]{"ID Vehículo", "ID Cliente", "Placas", "Num. Serie", "Marca", "Modelo", "Año"}, 0);
        tblVehiculos = new JTable(modVehiculos);

        tblVehiculos.getSelectionModel().addListSelectionListener(e -> {
            int fila = tblVehiculos.getSelectedRow();
            if (fila >= 0) {
                txtIdVehiculo.setText(modVehiculos.getValueAt(fila, 0).toString());
                txtIdCliVeh.setText(modVehiculos.getValueAt(fila, 1).toString());
                txtPlacas.setText(modVehiculos.getValueAt(fila, 2).toString());
                txtSerie.setText(modVehiculos.getValueAt(fila, 3).toString());
                txtMarca.setText(modVehiculos.getValueAt(fila, 4).toString());
                txtModelo.setText(modVehiculos.getValueAt(fila, 5).toString());
                txtAnio.setText(modVehiculos.getValueAt(fila, 6).toString());
            }
        });

        btnGuardar.addActionListener(e -> {
            try {
                Vehiculo v = new Vehiculo(0, Integer.parseInt(txtIdCliVeh.getText()), txtPlacas.getText(),
                        txtSerie.getText(), txtMarca.getText(), txtModelo.getText(), Integer.parseInt(txtAnio.getText()));
                if (vehiculoDAO.registrar(v)) {
                    JOptionPane.showMessageDialog(this, "Vehículo registrado.");
                    cargarTablaVehiculos();
                    limpiarVehiculos();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Verifique los datos numéricos (ID Cliente y Año).");
            }
        });

        btnActualizar.addActionListener(e -> {
            if (txtIdVehiculo.getText().isEmpty()) return;
            Vehiculo v = new Vehiculo(Integer.parseInt(txtIdVehiculo.getText()), Integer.parseInt(txtIdCliVeh.getText()),
                    txtPlacas.getText(), txtSerie.getText(), txtMarca.getText(), txtModelo.getText(), Integer.parseInt(txtAnio.getText()));
            if (vehiculoDAO.actualizar(v)) {
                JOptionPane.showMessageDialog(this, "Vehículo actualizado.");
                cargarTablaVehiculos();
            }
        });

        btnEliminar.addActionListener(e -> {
            if (txtIdVehiculo.getText().isEmpty()) return;
            if (vehiculoDAO.eliminar(Integer.parseInt(txtIdVehiculo.getText()))) {
                JOptionPane.showMessageDialog(this, "Vehículo eliminado.");
                cargarTablaVehiculos();
                limpiarVehiculos();
            }
        });

        btnLimpiar.addActionListener(e -> limpiarVehiculos());

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblVehiculos), BorderLayout.CENTER);
        return panel;
    }

    private void cargarTablaVehiculos() {
        modVehiculos.setRowCount(0);
        for (Vehiculo v : vehiculoDAO.listar()) {
            modVehiculos.addRow(new Object[]{v.getIdVehiculo(), v.getIdCliente(), v.getPlacas(), v.getNumSerie(), v.getMarca(), v.getModelo(), v.getAnio()});
        }
    }

    private void limpiarVehiculos() {
        txtIdVehiculo.setText(""); txtIdCliVeh.setText(""); txtPlacas.setText("");
        txtSerie.setText(""); txtMarca.setText(""); txtModelo.setText(""); txtAnio.setText("");
    }

    // ==================== MÓDULO 3: PÓLIZAS ====================
    private JPanel crearPanelPolizas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(6, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos de la Póliza y Cobertura Inicial"));

        txtIdPoliza = new JTextField(); txtIdPoliza.setEditable(false);
        txtIdAgentePol = new JTextField("1");
        txtIdCliPol = new JTextField();
        txtIdVehPol = new JTextField();
        txtIdAsegPol = new JTextField("1");
        txtNumPoliza = new JTextField();
        txtFechaIni = new JTextField("2026-11-30");
        txtFechaVen = new JTextField("2027-11-30");
        txtCosto = new JTextField();
        cmbEstadoPol = new JComboBox<>(new String[]{"Vigente", "Por Vencer", "Vencida", "Cancelada"});
        txtIdCobertura = new JTextField("1");
        txtCantCobertura = new JTextField("1");

        form.add(new JLabel("ID Póliza:")); form.add(txtIdPoliza);
        form.add(new JLabel("Número Póliza:")); form.add(txtNumPoliza);
        form.add(new JLabel("ID Cliente:")); form.add(txtIdCliPol);
        form.add(new JLabel("ID Vehículo:")); form.add(txtIdVehPol);
        form.add(new JLabel("ID Agente:")); form.add(txtIdAgentePol);
        form.add(new JLabel("ID Aseguradora:")); form.add(txtIdAsegPol);
        form.add(new JLabel("Fecha Inicio (AAAA-MM-DD):")); form.add(txtFechaIni);
        form.add(new JLabel("Fecha Vencimiento:")); form.add(txtFechaVen);
        form.add(new JLabel("Costo Total:")); form.add(txtCosto);
        form.add(new JLabel("Estado:")); form.add(cmbEstadoPol);
        form.add(new JLabel("ID Cobertura (1=Amplia, 2=Lim, 3=Daños):")); form.add(txtIdCobertura);
        form.add(new JLabel("Cantidad Coberturas:")); form.add(txtCantCobertura);

        JPanel botones = new JPanel();
        JButton btnGuardar = new JButton("Registrar Póliza");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        botones.add(btnGuardar); botones.add(btnActualizar); botones.add(btnEliminar); botones.add(btnLimpiar);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(botones, BorderLayout.SOUTH);

        modPolizas = new DefaultTableModel(new String[]{"ID", "Núm. Póliza", "Cliente", "Vehículo", "Agente", "Aseguradora", "Inicio", "Vencimiento", "Costo", "Estado"}, 0);
        tblPolizas = new JTable(modPolizas);

        tblPolizas.getSelectionModel().addListSelectionListener(e -> {
            int fila = tblPolizas.getSelectedRow();
            if (fila >= 0) {
                txtIdPoliza.setText(modPolizas.getValueAt(fila, 0).toString());
                txtNumPoliza.setText(modPolizas.getValueAt(fila, 1).toString());
                txtIdCliPol.setText(modPolizas.getValueAt(fila, 2).toString());
                txtIdVehPol.setText(modPolizas.getValueAt(fila, 3).toString());
                txtIdAgentePol.setText(modPolizas.getValueAt(fila, 4).toString());
                txtIdAsegPol.setText(modPolizas.getValueAt(fila, 5).toString());
                txtFechaIni.setText(modPolizas.getValueAt(fila, 6).toString());
                txtFechaVen.setText(modPolizas.getValueAt(fila, 7).toString());
                txtCosto.setText(modPolizas.getValueAt(fila, 8).toString());
                cmbEstadoPol.setSelectedItem(modPolizas.getValueAt(fila, 9).toString());
            }
        });

        btnGuardar.addActionListener(e -> {
            try {
                Date fIni = Date.valueOf(txtFechaIni.getText());
                Date fVen = Date.valueOf(txtFechaVen.getText());
                if (!fVen.after(fIni)) {
                    JOptionPane.showMessageDialog(this, "La fecha de vencimiento debe ser posterior a la de inicio (RN-03).");
                    return;
                }
                Poliza p = new Poliza(0, Integer.parseInt(txtIdAgentePol.getText()), Integer.parseInt(txtIdCliPol.getText()),
                        Integer.parseInt(txtIdVehPol.getText()), Integer.parseInt(txtIdAsegPol.getText()),
                        txtNumPoliza.getText(), fIni, fVen, Double.parseDouble(txtCosto.getText()),
                        cmbEstadoPol.getSelectedItem().toString());

                int idGenerado = polizaDAO.registrar(p);
                if (idGenerado > 0) {
                    polizaDAO.agregarCoberturaAPoliza(idGenerado, Integer.parseInt(txtIdCobertura.getText()), Integer.parseInt(txtCantCobertura.getText()));
                    JOptionPane.showMessageDialog(this, "Póliza y cobertura registradas correctamente.");
                    cargarTablaPolizas();
                    limpiarPolizas();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en formato de datos o IDs inexistentes: " + ex.getMessage());
            }
        });

        btnActualizar.addActionListener(e -> {
            if (txtIdPoliza.getText().isEmpty()) return;
            Poliza p = new Poliza(Integer.parseInt(txtIdPoliza.getText()), Integer.parseInt(txtIdAgentePol.getText()),
                    Integer.parseInt(txtIdCliPol.getText()), Integer.parseInt(txtIdVehPol.getText()),
                    Integer.parseInt(txtIdAsegPol.getText()), txtNumPoliza.getText(),
                    Date.valueOf(txtFechaIni.getText()), Date.valueOf(txtFechaVen.getText()),
                    Double.parseDouble(txtCosto.getText()), cmbEstadoPol.getSelectedItem().toString());
            if (polizaDAO.actualizar(p)) {
                JOptionPane.showMessageDialog(this, "Póliza actualizada.");
                cargarTablaPolizas();
            }
        });

        btnEliminar.addActionListener(e -> {
            if (txtIdPoliza.getText().isEmpty()) return;
            if (polizaDAO.eliminar(Integer.parseInt(txtIdPoliza.getText()))) {
                JOptionPane.showMessageDialog(this, "Póliza eliminada.");
                cargarTablaPolizas();
                limpiarPolizas();
            }
        });

        btnLimpiar.addActionListener(e -> limpiarPolizas());

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblPolizas), BorderLayout.CENTER);
        return panel;
    }

    private void cargarTablaPolizas() {
        modPolizas.setRowCount(0);
        for (Poliza p : polizaDAO.listar()) {
            modPolizas.addRow(new Object[]{p.getIdPoliza(), p.getNumeroPoliza(), p.getIdCliente(), p.getIdVehiculo(),
                    p.getIdAgente(), p.getIdAseguradora(), p.getFechaInicio(), p.getFechaVencimiento(), p.getCostoTotal(), p.getEstado()});
        }
    }

    private void limpiarPolizas() {
        txtIdPoliza.setText(""); txtNumPoliza.setText(""); txtIdCliPol.setText("");
        txtIdVehPol.setText(""); txtCosto.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmSistemaPolizas().setVisible(true));
    }
}