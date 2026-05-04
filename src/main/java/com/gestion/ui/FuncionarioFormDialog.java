package com.gestion.ui;

import com.gestion.dao.CargoDao;
import com.gestion.dao.DepartamentoDao;
import com.gestion.dao.impl.CargoDaoImpl;
import com.gestion.dao.impl.DepartamentoDaoImpl;
import com.gestion.exception.ValidacionException;
import com.gestion.model.Cargo;
import com.gestion.model.Departamento;
import com.gestion.model.Funcionario;
import com.gestion.util.Validador;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

/**
 * Diálogo Swing para crear o editar un Funcionario.
 * Centraliza todos los campos del formulario y la validación visual.
 */
public class FuncionarioFormDialog extends JDialog {

    private Funcionario funcionario;
    private boolean confirmado = false;

    // Campos del formulario
    private JTextField txtCedula;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JTextField txtCorreo;
    private JTextField txtTelefono;
    private JTextField txtFechaIngreso;
    private JTextField txtSalario;
    private JCheckBox chkActivo;
    private JComboBox<Departamento> cboDepartamento;
    private JComboBox<Cargo> cboCargo;

    private final DepartamentoDao departamentoDao = new DepartamentoDaoImpl();
    private final CargoDao cargoDao = new CargoDaoImpl();

    public FuncionarioFormDialog(Frame parent, String titulo, Funcionario funcionario) {
        super(parent, titulo, true);
        this.funcionario = funcionario != null ? funcionario : new Funcionario();
        initUI();
        cargarCombos();
        if (funcionario != null) {
            cargarDatos();
        }
        pack();
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 250));

        // Panel título
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(41, 128, 185));
        panelTitulo.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel lblTitulo = new JLabel(getTitle());
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo);
        add(panelTitulo, BorderLayout.NORTH);

        // Panel formulario
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(new EmptyBorder(20, 25, 10, 25));
        panelForm.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Inicializar campos
        txtCedula = crearTextField(15);
        txtNombres = crearTextField(25);
        txtApellidos = crearTextField(25);
        txtCorreo = crearTextField(30);
        txtTelefono = crearTextField(15);
        txtFechaIngreso = crearTextField(12);
        txtFechaIngreso.setToolTipText("Formato: AAAA-MM-DD");
        txtSalario = crearTextField(15);
        chkActivo = new JCheckBox("Activo");
        chkActivo.setSelected(true);
        chkActivo.setBackground(Color.WHITE);
        chkActivo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        cboDepartamento = new JComboBox<>();
        cboDepartamento.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cboDepartamento.setPreferredSize(new Dimension(200, 30));

        cboCargo = new JComboBox<>();
        cboCargo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cboCargo.setPreferredSize(new Dimension(200, 30));

        // Agregar campos al formulario
        int fila = 0;
        agregarCampo(panelForm, gbc, "Cédula: *", txtCedula, fila++);
        agregarCampo(panelForm, gbc, "Nombres: *", txtNombres, fila++);
        agregarCampo(panelForm, gbc, "Apellidos: *", txtApellidos, fila++);
        agregarCampo(panelForm, gbc, "Correo: *", txtCorreo, fila++);
        agregarCampo(panelForm, gbc, "Teléfono:", txtTelefono, fila++);
        agregarCampo(panelForm, gbc, "Fecha Ingreso: *", txtFechaIngreso, fila++);
        agregarCampo(panelForm, gbc, "Salario: *", txtSalario, fila++);
        agregarCampo(panelForm, gbc, "Departamento: *", cboDepartamento, fila++);
        agregarCampo(panelForm, gbc, "Cargo: *", cboCargo, fila++);
        agregarCampo(panelForm, gbc, "Estado:", chkActivo, fila++);

        // Nota campos obligatorios
        gbc.gridx = 0; gbc.gridy = fila; gbc.gridwidth = 2;
        JLabel lblNota = new JLabel("* Campos obligatorios");
        lblNota.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblNota.setForeground(Color.GRAY);
        panelForm.add(lblNota, gbc);

        add(panelForm, BorderLayout.CENTER);

        // Panel botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotones.setBorder(new EmptyBorder(5, 15, 15, 15));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar = new JButton("💾 Guardar");
        btnGuardar.setBackground(new Color(41, 128, 185));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnGuardar.setPreferredSize(new Dimension(120, 35));
        btnGuardar.setBorderPainted(false);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGuardar.addActionListener(e -> guardar());

        JButton btnCancelar = new JButton("✖ Cancelar");
        btnCancelar.setBackground(new Color(189, 195, 199));
        btnCancelar.setForeground(Color.DARK_GRAY);
        btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCancelar.setPreferredSize(new Dimension(120, 35));
        btnCancelar.setBorderPainted(false);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(e -> dispose());

        panelBotones.add(btnCancelar);
        panelBotones.add(btnGuardar);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private JTextField crearTextField(int columnas) {
        JTextField tf = new JTextField(columnas);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setPreferredSize(new Dimension(200, 30));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 200)),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        return tf;
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, String etiqueta, JComponent campo, int fila) {
        gbc.gridx = 0; gbc.gridy = fila; gbc.gridwidth = 1; gbc.weightx = 0;
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbl.setForeground(new Color(60, 60, 80));
        panel.add(lbl, gbc);

        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(campo, gbc);
    }

    private void cargarCombos() {
        try {
            List<Departamento> departamentos = departamentoDao.listar();
            for (Departamento d : departamentos) {
                cboDepartamento.addItem(d);
            }

            List<Cargo> cargos = cargoDao.listar();
            for (Cargo c : cargos) {
                cboCargo.addItem(c);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar los datos de referencia:\n" + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDatos() {
        txtCedula.setText(funcionario.getCedula());
        txtNombres.setText(funcionario.getNombres());
        txtApellidos.setText(funcionario.getApellidos());
        txtCorreo.setText(funcionario.getCorreo());
        txtTelefono.setText(funcionario.getTelefono() != null ? funcionario.getTelefono() : "");
        txtFechaIngreso.setText(funcionario.getFechaIngreso());
        txtSalario.setText(String.valueOf(funcionario.getSalario()));
        chkActivo.setSelected(funcionario.isActivo());

        // Seleccionar departamento y cargo del funcionario
        for (int i = 0; i < cboDepartamento.getItemCount(); i++) {
            if (cboDepartamento.getItemAt(i).getId() == funcionario.getIdDepartamento()) {
                cboDepartamento.setSelectedIndex(i);
                break;
            }
        }
        for (int i = 0; i < cboCargo.getItemCount(); i++) {
            if (cboCargo.getItemAt(i).getId() == funcionario.getIdCargo()) {
                cboCargo.setSelectedIndex(i);
                break;
            }
        }
    }

    private void guardar() {
        try {
            // Recoger datos del formulario
            funcionario.setCedula(txtCedula.getText().trim());
            funcionario.setNombres(txtNombres.getText().trim());
            funcionario.setApellidos(txtApellidos.getText().trim());
            funcionario.setCorreo(txtCorreo.getText().trim());
            funcionario.setTelefono(txtTelefono.getText().trim());
            funcionario.setFechaIngreso(txtFechaIngreso.getText().trim());
            funcionario.setActivo(chkActivo.isSelected());

            try {
                funcionario.setSalario(Double.parseDouble(txtSalario.getText().trim().replace(",", ".")));
            } catch (NumberFormatException ex) {
                throw new ValidacionException("salario", "El salario debe ser un número válido (ej: 3500000).");
            }

            Departamento depSeleccionado = (Departamento) cboDepartamento.getSelectedItem();
            Cargo cargoSeleccionado = (Cargo) cboCargo.getSelectedItem();

            if (depSeleccionado == null || cargoSeleccionado == null) {
                throw new ValidacionException("Debe seleccionar departamento y cargo.");
            }

            funcionario.setIdDepartamento(depSeleccionado.getId());
            funcionario.setIdCargo(cargoSeleccionado.getId());

            // Validar antes de guardar
            Validador.validarFuncionario(funcionario);

            confirmado = true;
            dispose();

        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(this,
                "⚠ " + e.getMessage(),
                "Error de validación",
                JOptionPane.WARNING_MESSAGE);
        }
    }

    public Funcionario getFuncionario() { return funcionario; }
    public boolean isConfirmado() { return confirmado; }
}
