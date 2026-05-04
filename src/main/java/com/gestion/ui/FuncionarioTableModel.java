package com.gestion.ui;

import com.gestion.model.Funcionario;

import javax.swing.table.AbstractTableModel;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Modelo de tabla personalizado para mostrar los funcionarios en un JTable.
 */
public class FuncionarioTableModel extends AbstractTableModel {

    private final String[] columnas = {
        "ID", "Cédula", "Nombres", "Apellidos", "Departamento", "Cargo", "Salario", "Estado"
    };

    private List<Funcionario> funcionarios;

    public FuncionarioTableModel() {
        this.funcionarios = new ArrayList<>();
    }

    public void setFuncionarios(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
        fireTableDataChanged();
    }

    public Funcionario getFuncionario(int fila) {
        return funcionarios.get(fila);
    }

    @Override
    public int getRowCount() {
        return funcionarios.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int col) {
        return columnas[col];
    }

    @Override
    public Object getValueAt(int fila, int col) {
        Funcionario f = funcionarios.get(fila);
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        switch (col) {
            case 0:
                return f.getId();
            case 1:
                return f.getCedula();
            case 2:
                return f.getNombres();
            case 3:
                return f.getApellidos();
            case 4:
                return f.getDepartamento() != null ? f.getDepartamento().getNombre() : "";
            case 5:
                return f.getCargo() != null ? f.getCargo().getNombre() : "";
            case 6:
                return nf.format(f.getSalario());
            case 7:
                return f.isActivo() ? "Activo" : "Inactivo";
            default:
                return "";
        }
    }

    @Override
    public Class<?> getColumnClass(int col) {
        return col == 0 ? Integer.class : String.class;
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }
}
