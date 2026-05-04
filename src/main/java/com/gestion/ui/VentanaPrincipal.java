package com.gestion.ui;

import com.gestion.config.DatabaseConnection;
import com.gestion.dao.FuncionarioDao;
import com.gestion.dao.impl.FuncionarioDaoImpl;
import com.gestion.exception.DaoException;
import com.gestion.model.Funcionario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

/**
 * Ventana principal de la aplicación de Gestión de Funcionarios.
 * Implementa la interfaz CRUD usando Java Swing.
 */
public class VentanaPrincipal extends JFrame {

    private final FuncionarioDao funcionarioDao = new FuncionarioDaoImpl();

    private JTable tabla;
    private FuncionarioTableModel modeloTabla;
    private JTextField txtBuscar;
    private JLabel lblTotal;

    // Colores del tema
    private static final Color COLOR_PRIMARIO  = new Color(41, 128, 185);
    private static final Color COLOR_SECUNDARIO = new Color(52, 152, 219);
    private static final Color COLOR_EXITO     = new Color(39, 174, 96);
    private static final Color COLOR_PELIGRO   = new Color(192, 57, 43);
    private static final Color COLOR_FONDO     = new Color(236, 240, 241);
    private static final Color COLOR_HEADER    = new Color(44, 62, 80);

    public VentanaPrincipal() {
        super("Sistema de Gestión de Funcionarios");
        initUI();
        cargarFuncionarios();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                salir();
            }
        });

        setSize(1050, 680);
        setMinimumSize(new Dimension(900, 550));
        setLocationRelativeTo(null);
        getContentPane().setBackground(COLOR_FONDO);
        setLayout(new BorderLayout(0, 0));

        add(crearPanelHeader(), BorderLayout.NORTH);
        add(crearPanelCentral(), BorderLayout.CENTER);
        add(crearPanelFooter(), BorderLayout.SOUTH);
    }

    // ============================================================
    // SECCIÓN: Construcción de la UI
    // ============================================================

    private JPanel crearPanelHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_HEADER);
        header.setBorder(new EmptyBorder(15, 25, 15, 25));

        // Logo y título
        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelTitulo.setOpaque(false);

        JLabel lblIcono = new JLabel("👔");
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));

        JPanel panelTexto = new JPanel(new GridLayout(2, 1));
        panelTexto.setOpaque(false);

        JLabel lblTitulo = new JLabel("Gestión de Funcionarios");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel("Sistema CRUD | Patrón DAO | SQLite");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setForeground(new Color(189, 195, 199));

        panelTexto.add(lblTitulo);
        panelTexto.add(lblSubtitulo);
        panelTitulo.add(lblIcono);
        panelTitulo.add(panelTexto);

        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelBusqueda.setOpaque(false);

        JLabel lblBuscar = new JLabel("🔍");
        lblBuscar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        lblBuscar.setForeground(Color.WHITE);

        txtBuscar = new JTextField(22);
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtBuscar.setPreferredSize(new Dimension(220, 32));
        txtBuscar.setToolTipText("Buscar por nombre, apellido o cédula");
        txtBuscar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 120, 150)),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { buscar(); }
            public void removeUpdate(DocumentEvent e) { buscar(); }
            public void changedUpdate(DocumentEvent e) { buscar(); }
        });

        JButton btnLimpiar = crearBotonIcono("✖", "Limpiar búsqueda", new Color(100, 120, 150));
        btnLimpiar.addActionListener(e -> { txtBuscar.setText(""); cargarFuncionarios(); });

        panelBusqueda.add(lblBuscar);
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnLimpiar);

        header.add(panelTitulo, BorderLayout.WEST);
        header.add(panelBusqueda, BorderLayout.EAST);

        return header;
    }

    private JPanel crearPanelCentral() {
        JPanel central = new JPanel(new BorderLayout(0, 10));
        central.setBackground(COLOR_FONDO);
        central.setBorder(new EmptyBorder(15, 20, 10, 20));

        // Barra de acciones CRUD
        central.add(crearBarraAcciones(), BorderLayout.NORTH);
        central.add(crearPanelTabla(), BorderLayout.CENTER);

        return central;
    }

    private JPanel crearBarraAcciones() {
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        barra.setBackground(COLOR_FONDO);

        JButton btnNuevo = crearBoton("➕ Nuevo Funcionario", COLOR_EXITO);
        JButton btnEditar = crearBoton("✏ Editar", COLOR_PRIMARIO);
        JButton btnEliminar = crearBoton("🗑 Eliminar", COLOR_PELIGRO);
        JButton btnActualizar = crearBoton("🔄 Actualizar", new Color(127, 140, 141));

        btnNuevo.addActionListener(e -> abrirFormularioCrear());
        btnEditar.addActionListener(e -> abrirFormularioEditar());
        btnEliminar.addActionListener(e -> eliminarFuncionario());
        btnActualizar.addActionListener(e -> { txtBuscar.setText(""); cargarFuncionarios(); });

        barra.add(btnNuevo);
        barra.add(Box.createRigidArea(new Dimension(5, 0)));
        barra.add(btnEditar);
        barra.add(btnEliminar);
        barra.add(Box.createRigidArea(new Dimension(5, 0)));
        barra.add(btnActualizar);

        return barra;
    }

    private JPanel crearPanelTabla() {
        modeloTabla = new FuncionarioTableModel();
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setRowHeight(32);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setGridColor(new Color(215, 219, 221));
        tabla.setSelectionBackground(new Color(174, 214, 241));
        tabla.setSelectionForeground(COLOR_HEADER);
        tabla.setShowHorizontalLines(true);
        tabla.setShowVerticalLines(false);
        tabla.setIntercellSpacing(new Dimension(0, 1));

        // Header de tabla
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(COLOR_PRIMARIO);
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 38));
        tabla.getTableHeader().setReorderingAllowed(false);

        // Anchos de columnas
        int[] anchos = {40, 110, 140, 140, 150, 120, 130, 80};
        for (int i = 0; i < anchos.length; i++) {
            tabla.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }

        // Centrar columnas ID y Estado
        DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
        centrado.setHorizontalAlignment(SwingConstants.CENTER);
        tabla.getColumnModel().getColumn(0).setCellRenderer(centrado);
        tabla.getColumnModel().getColumn(7).setCellRenderer(new EstadoCellRenderer());

        // Doble clic para editar
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) abrirFormularioEditar();
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(180, 190, 200)));
        scroll.getViewport().setBackground(Color.WHITE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_FONDO);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(44, 62, 80));
        footer.setBorder(new EmptyBorder(8, 20, 8, 20));

        lblTotal = new JLabel("Total: 0 funcionarios");
        lblTotal.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTotal.setForeground(new Color(189, 195, 199));

        JLabel lblInfo = new JLabel("Patrón DAO | Excepciones Java | SQLite  •  © 2026");
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblInfo.setForeground(new Color(127, 140, 141));

        footer.add(lblTotal, BorderLayout.WEST);
        footer.add(lblInfo, BorderLayout.EAST);
        return footer;
    }

    // ============================================================
    // SECCIÓN: Operaciones CRUD
    // ============================================================

    private void cargarFuncionarios() {
        try {
            List<Funcionario> lista = funcionarioDao.listar();
            modeloTabla.setFuncionarios(lista);
            actualizarContador(lista.size());
        } catch (DaoException e) {
            mostrarError("Error al cargar los funcionarios:\n" + e.getMessage());
        }
    }

    private void buscar() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            cargarFuncionarios();
            return;
        }
        try {
            List<Funcionario> lista = funcionarioDao.buscar(texto);
            modeloTabla.setFuncionarios(lista);
            actualizarContador(lista.size());
        } catch (DaoException e) {
            mostrarError("Error al buscar funcionarios:\n" + e.getMessage());
        }
    }

    private void abrirFormularioCrear() {
        FuncionarioFormDialog dialogo = new FuncionarioFormDialog(
            this, "➕ Registrar Nuevo Funcionario", null
        );
        dialogo.setVisible(true);

        if (dialogo.isConfirmado()) {
            try {
                boolean ok = funcionarioDao.crear(dialogo.getFuncionario());
                if (ok) {
                    mostrarExito("✅ Funcionario registrado correctamente.");
                    cargarFuncionarios();
                }
            } catch (DaoException e) {
                mostrarError("Error al registrar funcionario:\n" + e.getMessage());
            }
        }
    }

    private void abrirFormularioEditar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this,
                "Por favor seleccione un funcionario de la tabla para editar.",
                "Sin selección", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Funcionario seleccionado = modeloTabla.getFuncionario(fila);
        // Recargar datos completos por ID
        Funcionario completo = funcionarioDao.buscarPorId(seleccionado.getId());

        FuncionarioFormDialog dialogo = new FuncionarioFormDialog(
            this, "✏ Editar Funcionario", completo
        );
        dialogo.setVisible(true);

        if (dialogo.isConfirmado()) {
            try {
                boolean ok = funcionarioDao.actualizar(dialogo.getFuncionario());
                if (ok) {
                    mostrarExito("✅ Funcionario actualizado correctamente.");
                    cargarFuncionarios();
                }
            } catch (DaoException e) {
                mostrarError("Error al actualizar funcionario:\n" + e.getMessage());
            }
        }
    }

    private void eliminarFuncionario() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this,
                "Por favor seleccione un funcionario de la tabla para eliminar.",
                "Sin selección", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Funcionario seleccionado = modeloTabla.getFuncionario(fila);
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de que desea eliminar al funcionario?\n\n" +
            "  Cédula:  " + seleccionado.getCedula() + "\n" +
            "  Nombre:  " + seleccionado.getNombreCompleto() + "\n\n" +
            "Esta acción no se puede deshacer.",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                boolean ok = funcionarioDao.eliminar(seleccionado.getId());
                if (ok) {
                    mostrarExito("✅ Funcionario eliminado correctamente.");
                    cargarFuncionarios();
                }
            } catch (DaoException e) {
                mostrarError("Error al eliminar funcionario:\n" + e.getMessage());
            }
        }
    }

    private void salir() {
        int opcion = JOptionPane.showConfirmDialog(this,
            "¿Desea cerrar la aplicación?",
            "Salir",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        if (opcion == JOptionPane.YES_OPTION) {
            DatabaseConnection.closeConnection();
            System.exit(0);
        }
    }

    // ============================================================
    // SECCIÓN: Utilidades de UI
    // ============================================================

    private void actualizarContador(int total) {
        lblTotal.setText("Total: " + total + " funcionario(s)");
    }

    private void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Operación exitosa", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(185, 36));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            final Color colorBase = color;
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(colorBase.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(colorBase);
            }
        });
        return btn;
    }

    private JButton crearBotonIcono(String icono, String tooltip, Color color) {
        JButton btn = new JButton(icono);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(32, 32));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setToolTipText(tooltip);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /**
     * Renderer personalizado para la columna Estado (Activo/Inactivo).
     */
    private static class EstadoCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setHorizontalAlignment(SwingConstants.CENTER);
            String estado = value != null ? value.toString() : "";
            if ("Activo".equals(estado)) {
                setForeground(isSelected ? Color.WHITE : new Color(39, 174, 96));
                setFont(getFont().deriveFont(Font.BOLD));
            } else {
                setForeground(isSelected ? Color.WHITE : new Color(192, 57, 43));
                setFont(getFont().deriveFont(Font.PLAIN));
            }
            return this;
        }
    }
}
