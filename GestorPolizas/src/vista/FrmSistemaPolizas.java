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
    private JTextField txtIdCliente, txtNombreCli, txtTelCli, txtDirCli, txtCorreoCli, txtIneCli, txtBuscarCli;
    private JTable tblClientes;
    private DefaultTableModel modClientes;

    // Componentes Vehículos
    private JTextField txtIdVehiculo, txtIdCliVeh, txtPlacas, txtSerie, txtMarca, txtModelo, txtAnio, txtBuscarVeh;
    private JTable tblVehiculos;
    private DefaultTableModel modVehiculos;

    // Componentes Pólizas
    private JTextField txtIdPoliza, txtIdAgentePol, txtIdCliPol, txtIdVehPol, txtIdAsegPol;
    private JTextField txtNumPoliza, txtFechaIni, txtFechaVen, txtCosto, txtIdCobertura, txtCantCobertura, txtBuscarPol;
    private JComboBox<String> cmbEstadoPol;
    private JTable tblPolizas;
    private DefaultTableModel modPolizas;

    public FrmSistemaPolizas() {
        setTitle("Sistema Gestor de Pólizas - Fase 4");
        setSize(1020, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("1. Gestión de Clientes", crearPanelClientes());
        tabs.addTab("2. Gestión de Vehículos", crearPanelVehiculos());
        tabs.addTab("3. Gestión de Pólizas", crearPanelPolizas());

        add(tabs);
        cargarTablaClientes("");
        cargarTablaVehiculos("");
        cargarTablaPolizas("");
    }

    // ==================== MÓDULO 1: CLIENTES ====================
    private JPanel crearPanelClientes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));

        txtIdCliente = new JTextField();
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

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnConsultar = new JButton("Consultar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        txtBuscarCli = new JTextField(14);

        acciones.add(btnRegistrar);
        acciones.add(btnActualizar);
        acciones.add(btnEliminar);
        acciones.add(new JLabel("Buscar (ID/Nombre/INE):"));
        acciones.add(txtBuscarCli);
        acciones.add(btnConsultar);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(acciones, BorderLayout.SOUTH);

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

        btnRegistrar.addActionListener(e -> {
            if (txtNombreCli.getText().trim().isEmpty() || txtIneCli.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre e INE son obligatorios.");
                return;
            }
            Cliente c = new Cliente(0, 1, txtNombreCli.getText().trim(), txtTelCli.getText().trim(),
                    txtDirCli.getText().trim(), txtCorreoCli.getText().trim(), txtIneCli.getText().trim());
            if (clienteDAO.registrar(c)) {
                JOptionPane.showMessageDialog(this, "Cliente registrado correctamente.");
                cargarTablaClientes(txtBuscarCli.getText().trim());
                vaciarCamposClientes();
            }
        });

        btnConsultar.addActionListener(e -> cargarTablaClientes(txtBuscarCli.getText().trim()));

        btnActualizar.addActionListener(e -> {
            if (txtIdCliente.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione o ingrese el ID del cliente a actualizar.");
                return;
            }
            try {
                Cliente c = new Cliente(Integer.parseInt(txtIdCliente.getText().trim()), 1,
                        txtNombreCli.getText().trim(), txtTelCli.getText().trim(),
                        txtDirCli.getText().trim(), txtCorreoCli.getText().trim(), txtIneCli.getText().trim());
                if (clienteDAO.actualizar(c)) {
                    JOptionPane.showMessageDialog(this, "Cliente actualizado correctamente.");
                    cargarTablaClientes(txtBuscarCli.getText().trim());
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El ID del cliente debe ser numérico.");
            }
        });

        btnEliminar.addActionListener(e -> {
            if (txtIdCliente.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione o ingrese el ID del cliente a eliminar.");
                return;
            }
            try {
                int id = Integer.parseInt(txtIdCliente.getText().trim());
                if (clienteDAO.eliminar(id)) {
                    JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente.");
                    cargarTablaClientes(txtBuscarCli.getText().trim());
                    vaciarCamposClientes();
                } else {
                    JOptionPane.showMessageDialog(this, "No se puede eliminar: el cliente tiene registros asociados.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El ID del cliente debe ser numérico.");
            }
        });

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblClientes), BorderLayout.CENTER);
        return panel;
    }

    private void cargarTablaClientes(String filtro) {
        modClientes.setRowCount(0);
        String f = filtro.toLowerCase();
        for (Cliente c : clienteDAO.listar()) {
            boolean coincide = f.isEmpty()
                    || String.valueOf(c.getIdCliente()).equals(f)
                    || (c.getNombre() != null && c.getNombre().toLowerCase().contains(f))
                    || (c.getIne() != null && c.getIne().toLowerCase().contains(f));
            if (coincide) {
                modClientes.addRow(new Object[]{
                    c.getIdCliente(), c.getIdDespacho(), c.getNombre(),
                    c.getTelefono(), c.getDireccion(), c.getCorreo(), c.getIne()
                });
            }
        }
    }

    private void vaciarCamposClientes() {
        txtIdCliente.setText("");
        txtNombreCli.setText("");
        txtTelCli.setText("");
        txtDirCli.setText("");
        txtCorreoCli.setText("");
        txtIneCli.setText("");
    }

    // ==================== MÓDULO 2: VEHÍCULOS ====================
    private JPanel crearPanelVehiculos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(4, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos del Vehículo"));

        txtIdVehiculo = new JTextField();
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

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnConsultar = new JButton("Consultar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        txtBuscarVeh = new JTextField(14);

        acciones.add(btnRegistrar);
        acciones.add(btnActualizar);
        acciones.add(btnEliminar);
        acciones.add(new JLabel("Buscar (ID/Placas/Marca):"));
        acciones.add(txtBuscarVeh);
        acciones.add(btnConsultar);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(acciones, BorderLayout.SOUTH);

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

        btnRegistrar.addActionListener(e -> {
            try {
                Vehiculo v = new Vehiculo(0, Integer.parseInt(txtIdCliVeh.getText().trim()),
                        txtPlacas.getText().trim(), txtSerie.getText().trim(),
                        txtMarca.getText().trim(), txtModelo.getText().trim(),
                        Integer.parseInt(txtAnio.getText().trim()));
                if (vehiculoDAO.registrar(v)) {
                    JOptionPane.showMessageDialog(this, "Vehículo registrado correctamente.");
                    cargarTablaVehiculos(txtBuscarVeh.getText().trim());
                    vaciarCamposVehiculos();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Verifique los datos numéricos (ID Cliente y Año) y que el cliente exista.");
            }
        });

        btnConsultar.addActionListener(e -> cargarTablaVehiculos(txtBuscarVeh.getText().trim()));

        btnActualizar.addActionListener(e -> {
            if (txtIdVehiculo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione o ingrese el ID del vehículo a actualizar.");
                return;
            }
            try {
                Vehiculo v = new Vehiculo(Integer.parseInt(txtIdVehiculo.getText().trim()),
                        Integer.parseInt(txtIdCliVeh.getText().trim()), txtPlacas.getText().trim(),
                        txtSerie.getText().trim(), txtMarca.getText().trim(),
                        txtModelo.getText().trim(), Integer.parseInt(txtAnio.getText().trim()));
                if (vehiculoDAO.actualizar(v)) {
                    JOptionPane.showMessageDialog(this, "Vehículo actualizado correctamente.");
                    cargarTablaVehiculos(txtBuscarVeh.getText().trim());
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Verifique los datos ingresados: " + ex.getMessage());
            }
        });

        btnEliminar.addActionListener(e -> {
            if (txtIdVehiculo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione o ingrese el ID del vehículo a eliminar.");
                return;
            }
            try {
                int id = Integer.parseInt(txtIdVehiculo.getText().trim());
                if (vehiculoDAO.eliminar(id)) {
                    JOptionPane.showMessageDialog(this, "Vehículo eliminado correctamente.");
                    cargarTablaVehiculos(txtBuscarVeh.getText().trim());
                    vaciarCamposVehiculos();
                } else {
                    JOptionPane.showMessageDialog(this, "No se puede eliminar: el vehículo tiene pólizas asociadas.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El ID del vehículo debe ser numérico.");
            }
        });

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblVehiculos), BorderLayout.CENTER);
        return panel;
    }

    private void cargarTablaVehiculos(String filtro) {
        modVehiculos.setRowCount(0);
        String f = filtro.toLowerCase();
        for (Vehiculo v : vehiculoDAO.listar()) {
            boolean coincide = f.isEmpty()
                    || String.valueOf(v.getIdVehiculo()).equals(f)
                    || (v.getPlacas() != null && v.getPlacas().toLowerCase().contains(f))
                    || (v.getMarca() != null && v.getMarca().toLowerCase().contains(f));
            if (coincide) {
                modVehiculos.addRow(new Object[]{
                    v.getIdVehiculo(), v.getIdCliente(), v.getPlacas(),
                    v.getNumSerie(), v.getMarca(), v.getModelo(), v.getAnio()
                });
            }
        }
    }

    private void vaciarCamposVehiculos() {
        txtIdVehiculo.setText("");
        txtIdCliVeh.setText("");
        txtPlacas.setText("");
        txtSerie.setText("");
        txtMarca.setText("");
        txtModelo.setText("");
        txtAnio.setText("");
    }

    // ==================== MÓDULO 3: PÓLIZAS ====================
    private JPanel crearPanelPolizas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(6, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Datos de la Póliza y Cobertura"));

        txtIdPoliza = new JTextField();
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
        form.add(new JLabel("ID Cobertura:")); form.add(txtIdCobertura);
        form.add(new JLabel("Cantidad Coberturas:")); form.add(txtCantCobertura);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnConsultar = new JButton("Consultar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        txtBuscarPol = new JTextField(14);

        acciones.add(btnRegistrar);
        acciones.add(btnActualizar);
        acciones.add(btnEliminar);
        acciones.add(new JLabel("Buscar (ID/Núm/Estado):"));
        acciones.add(txtBuscarPol);
        acciones.add(btnConsultar);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(acciones, BorderLayout.SOUTH);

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

        btnRegistrar.addActionListener(e -> {
            try {
                Date fIni = Date.valueOf(txtFechaIni.getText().trim());
                Date fVen = Date.valueOf(txtFechaVen.getText().trim());
                if (!fVen.after(fIni)) {
                    JOptionPane.showMessageDialog(this, "La fecha de vencimiento debe ser posterior a la de inicio.");
                    return;
                }
                Poliza p = new Poliza(0, Integer.parseInt(txtIdAgentePol.getText().trim()),
                        Integer.parseInt(txtIdCliPol.getText().trim()), Integer.parseInt(txtIdVehPol.getText().trim()),
                        Integer.parseInt(txtIdAsegPol.getText().trim()), txtNumPoliza.getText().trim(),
                        fIni, fVen, Double.parseDouble(txtCosto.getText().trim()),
                        cmbEstadoPol.getSelectedItem().toString());

                int idGenerado = polizaDAO.registrar(p);
                if (idGenerado > 0) {
                    polizaDAO.agregarCoberturaAPoliza(idGenerado,
                            Integer.parseInt(txtIdCobertura.getText().trim()),
                            Integer.parseInt(txtCantCobertura.getText().trim()));
                    JOptionPane.showMessageDialog(this, "Póliza registrada correctamente.");
                    cargarTablaPolizas(txtBuscarPol.getText().trim());
                    vaciarCamposPolizas();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en formato de datos o IDs inexistentes: " + ex.getMessage());
            }
        });

        btnConsultar.addActionListener(e -> cargarTablaPolizas(txtBuscarPol.getText().trim()));

        btnActualizar.addActionListener(e -> {
            if (txtIdPoliza.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione o ingrese el ID de la póliza a actualizar.");
                return;
            }
            try {
                Date fIni = Date.valueOf(txtFechaIni.getText().trim());
                Date fVen = Date.valueOf(txtFechaVen.getText().trim());
                if (!fVen.after(fIni)) {
                    JOptionPane.showMessageDialog(this, "La fecha de vencimiento debe ser posterior a la de inicio.");
                    return;
                }
                Poliza p = new Poliza(Integer.parseInt(txtIdPoliza.getText().trim()),
                        Integer.parseInt(txtIdAgentePol.getText().trim()), Integer.parseInt(txtIdCliPol.getText().trim()),
                        Integer.parseInt(txtIdVehPol.getText().trim()), Integer.parseInt(txtIdAsegPol.getText().trim()),
                        txtNumPoliza.getText().trim(), fIni, fVen,
                        Double.parseDouble(txtCosto.getText().trim()), cmbEstadoPol.getSelectedItem().toString());
                if (polizaDAO.actualizar(p)) {
                    JOptionPane.showMessageDialog(this, "Póliza actualizada correctamente.");
                    cargarTablaPolizas(txtBuscarPol.getText().trim());
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage());
            }
        });

        btnEliminar.addActionListener(e -> {
            if (txtIdPoliza.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione o ingrese el ID de la póliza a eliminar.");
                return;
            }
            try {
                int id = Integer.parseInt(txtIdPoliza.getText().trim());
                if (polizaDAO.eliminar(id)) {
                    JOptionPane.showMessageDialog(this, "Póliza eliminada correctamente.");
                    cargarTablaPolizas(txtBuscarPol.getText().trim());
                    vaciarCamposPolizas();
                } else {
                    JOptionPane.showMessageDialog(this, "No se puede eliminar la póliza (verifique pagos asociados).");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El ID de la póliza debe ser numérico.");
            }
        });

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblPolizas), BorderLayout.CENTER);
        return panel;
    }

    private void cargarTablaPolizas(String filtro) {
        modPolizas.setRowCount(0);
        String f = filtro.toLowerCase();
        for (Poliza p : polizaDAO.listar()) {
            boolean coincide = f.isEmpty()
                    || String.valueOf(p.getIdPoliza()).equals(f)
                    || (p.getNumeroPoliza() != null && p.getNumeroPoliza().toLowerCase().contains(f))
                    || (p.getEstado() != null && p.getEstado().toLowerCase().contains(f));
            if (coincide) {
                modPolizas.addRow(new Object[]{
                    p.getIdPoliza(), p.getNumeroPoliza(), p.getIdCliente(), p.getIdVehiculo(),
                    p.getIdAgente(), p.getIdAseguradora(), p.getFechaInicio(), p.getFechaVencimiento(),
                    p.getCostoTotal(), p.getEstado()
                });
            }
        }
    }

    private void vaciarCamposPolizas() {
        txtIdPoliza.setText("");
        txtNumPoliza.setText("");
        txtIdCliPol.setText("");
        txtIdVehPol.setText("");
        txtCosto.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmSistemaPolizas().setVisible(true));
    }
}