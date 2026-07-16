
package Ventanas;
import com.mysql.cj.jdbc.JdbcPreparedStatement;
import javax.swing.JOptionPane;
import conexiones.Conexiones;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VentanaVentas extends javax.swing.JFrame {

    public VentanaVentas() {
    initComponents();
    setLocationRelativeTo(null);
    setResizable(false);
    mostrar();
}
    
public void mostrar() {
    String sql = "SELECT dv.id_detalle_venta, cli.nombre AS nombre_cliente, dv.cantidad, p.nombre, " +
                 "dv.precio_unitario, v.total_venta, v.fecha_venta " +
                 "FROM ventas v " +
                 "JOIN clientes cli ON v.id_cliente = cli.id_cliente " +
                 "JOIN detalle_venta dv ON v.id_venta = dv.id_venta " +
                 "JOIN productos p ON dv.id_producto = p.id_producto";

    Conexiones conexion = new Conexiones();
    Connection con = conexion.conectar(); // Se unifica el nombre de la variable de conexión a 'con'
    System.out.println(sql);

    // CORRECCIÓN: Agregada la columna "Fecha Venta" para completar las 7 columnas que exige el array
    DefaultTableModel modelo = new DefaultTableModel(
            new Object[][]{},
            new String[]{"FACTURA", "Nombre Cliente", "Cantidad", "Nombre Producto", "Precio Unitario", "Total Venta", "Fecha Venta"}
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tabla1.setModel(modelo);

    // CORRECCIÓN: Todo este bloque se mete ADENTRO del método mostrar()
    String[] datos = new String[7];

    try {
        Statement consulta = con.createStatement();
        ResultSet resultado = consulta.executeQuery(sql);

        while (resultado.next()) {
            datos[0] = resultado.getString("id_detalle_venta");
            datos[1] = resultado.getString("nombre_cliente");
            datos[2] = resultado.getString("cantidad");
            datos[3] = resultado.getString("nombre");
            datos[4] = resultado.getString("precio_unitario");
            datos[5] = resultado.getString("total_venta");
            datos[6] = resultado.getString("fecha_venta");
            modelo.addRow(datos);
        }

        centrarTexto(tabla1); 

    } catch (SQLException e) {
        System.out.println("Error: " + e);
    }
} // AQUÍ cierra correctamente el método mostrar()

// Tu método para centrar queda intacto abajo
public void centrarTexto(JTable tabla) {
    DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
    centrado.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);
    for (int i = 0; i < tabla.getColumnCount(); i++) {
        tabla.getColumnModel().getColumn(i).setCellRenderer(centrado);
    }
}

public void buscarPorFactura(String idFactura) {
    // 1. Validar que el parámetro no venga vacío
    if (idFactura.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Por favor, ingrese un número de factura para buscar.", "Alerta", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 2. Consulta SQL usando un PreparedStatement para evitar inyección SQL
    String sql = "SELECT dv.id_detalle_venta, cli.nombre AS nombre_cliente, dv.cantidad, p.nombre, " +
                 "dv.precio_unitario, v.total_venta, v.fecha_venta " +
                 "FROM ventas v " +
                 "JOIN clientes cli ON v.id_cliente = cli.id_cliente " +
                 "JOIN detalle_venta dv ON v.id_venta = dv.id_venta " +
                 "JOIN productos p ON dv.id_producto = p.id_producto " +
                 "WHERE dv.id_detalle_venta = ?"; // Buscamos por el ID de la factura

    Conexiones conexion = new Conexiones();
    Connection con = conexion.conectar();

    // 3. Estructurar las mismas 7 columnas del modelo de tu tabla
    DefaultTableModel modelo = new DefaultTableModel(
            new Object[][]{},
            new String[]{"FACTURA", "Nombre Cliente", "Cantidad", "Nombre Producto", "Precio Unitario", "Total Venta", "Fecha Venta"}
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tabla1.setModel(modelo);
    String[] datos = new String[7];

    try {
        PreparedStatement consulta = con.prepareStatement(sql);
        // Convertimos el texto a número entero para el WHERE
        consulta.setInt(1, Integer.parseInt(idFactura.trim()));
        
        ResultSet resultado = consulta.executeQuery();

        boolean encontro = false;
        while (resultado.next()) {
            encontro = true;
            datos[0] = resultado.getString("id_detalle_venta");
            datos[1] = resultado.getString("nombre_cliente");
            datos[2] = resultado.getString("cantidad");
            datos[3] = resultado.getString("nombre");
            datos[4] = resultado.getString("precio_unitario");
            datos[5] = resultado.getString("total_venta");
            datos[6] = resultado.getString("fecha_venta");
            modelo.addRow(datos);
        }

        if (!encontro) {
            JOptionPane.showMessageDialog(null, "No se encontró ninguna factura con el número: " + idFactura, "Resultado", JOptionPane.INFORMATION_MESSAGE);
            // Opcional: Si no encuentra nada, puedes volver a listar todo llamando a mostrar()
            mostrar(); 
        } else {
            centrarTexto(tabla1); 
        }

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "El número de factura debe contener únicamente dígitos numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (SQLException e) {
        System.out.println("Error al buscar factura: " + e);
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        l_logo = new javax.swing.JLabel();
        t_numFactura = new javax.swing.JTextField();
        l_nombreCliente = new javax.swing.JLabel();
        b_buscar = new javax.swing.JButton();
        jscrollpane = new javax.swing.JScrollPane();
        tabla1 = new javax.swing.JTable();
        b_volver = new javax.swing.JButton();
        b_salir = new javax.swing.JButton();
        l_modulo = new javax.swing.JLabel();
        l_fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Modulo Ventas");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        l_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/ferreteria_200x200.png"))); // NOI18N
        getContentPane().add(l_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 10, 190, 180));

        t_numFactura.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        t_numFactura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                t_numFacturaActionPerformed(evt);
            }
        });
        getContentPane().add(t_numFactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 170, 130, 30));

        l_nombreCliente.setFont(new java.awt.Font("Segoe UI Semibold", 0, 16)); // NOI18N
        l_nombreCliente.setForeground(new java.awt.Color(242, 242, 242));
        l_nombreCliente.setText("No factura");
        getContentPane().add(l_nombreCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 170, -1, -1));

        b_buscar.setBackground(new java.awt.Color(204, 255, 255));
        b_buscar.setFont(new java.awt.Font("Comic Sans MS", 0, 18)); // NOI18N
        b_buscar.setText("Buscar");
        b_buscar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_buscarActionPerformed(evt);
            }
        });
        getContentPane().add(b_buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 140, 120, 90));

        tabla1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        tabla1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "factura", "cliente", "cantidad", "articulo", "precio unidad", "total", "fecha"
            }
        ));
        jscrollpane.setViewportView(tabla1);

        getContentPane().add(jscrollpane, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 260, 790, 280));

        b_volver.setBackground(new java.awt.Color(102, 255, 255));
        b_volver.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        b_volver.setText("Volver");
        b_volver.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_volver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_volverActionPerformed(evt);
            }
        });
        getContentPane().add(b_volver, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 560, 120, 40));

        b_salir.setBackground(new java.awt.Color(102, 255, 255));
        b_salir.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        b_salir.setText("Salir");
        b_salir.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        b_salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b_salirActionPerformed(evt);
            }
        });
        getContentPane().add(b_salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 560, 120, 40));

        l_modulo.setFont(new java.awt.Font("Trebuchet MS", 0, 28)); // NOI18N
        l_modulo.setForeground(new java.awt.Color(242, 242, 242));
        l_modulo.setText("Módulo de Ventas");
        getContentPane().add(l_modulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 40, 290, 30));

        l_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Gemini_Generated_Image_jvod7ujvod7ujvod.png"))); // NOI18N
        l_fondo.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        getContentPane().add(l_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 620));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void t_numFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_t_numFacturaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_t_numFacturaActionPerformed

    private void b_volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_volverActionPerformed
        VentanaPrincipal menu = new VentanaPrincipal(); 
        menu.setVisible(true);                    
        this.dispose();
    }//GEN-LAST:event_b_volverActionPerformed

    private void b_salirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_salirActionPerformed
        VentanaLogin menu = new VentanaLogin(); 
        menu.setVisible(true);                    
        this.dispose();
    }//GEN-LAST:event_b_salirActionPerformed

    private void b_buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b_buscarActionPerformed
        buscarPorFactura(t_numFactura.getText());
    }//GEN-LAST:event_b_buscarActionPerformed


    public static void main(String args[]) {
 
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VentanaVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
      

        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaVentas().setVisible(true);
            }
        });
    }
    

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton b_buscar;
    private javax.swing.JButton b_salir;
    private javax.swing.JButton b_volver;
    private javax.swing.JScrollPane jscrollpane;
    private javax.swing.JLabel l_fondo;
    private javax.swing.JLabel l_logo;
    private javax.swing.JLabel l_modulo;
    private javax.swing.JLabel l_nombreCliente;
    private javax.swing.JTextField t_numFactura;
    private javax.swing.JTable tabla1;
    // End of variables declaration//GEN-END:variables
}
