package com.gestion;

import com.gestion.config.DatabaseInitializer;
import com.gestion.ui.VentanaPrincipal;

import javax.swing.*;

/**
 * Clase principal de la aplicación de Gestión de Funcionarios.
 * 
 * Arquitectura:
 *   - Patrón DAO: separa acceso a datos de la lógica de negocio
 *   - Excepciones personalizadas: DaoException, ValidacionException
 *   - Base de datos: SQLite (embebida, sin servidor)
 *   - Interfaz gráfica: Java Swing
 */
public class Main {

    public static void main(String[] args) {
        // Configurar Look and Feel del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Si falla, usar el look and feel por defecto
            System.err.println("No se pudo configurar el Look&Feel: " + e.getMessage());
        }

        // Inicializar base de datos (crear tablas y datos iniciales)
        System.out.println("=== Iniciando Sistema de Gestión de Funcionarios ===");
        DatabaseInitializer.initialize();

        // Lanzar la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
