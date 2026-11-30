/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.view;


import com.data.ProductoDAO;
import com.data.Producto;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class FrameProducto extends javax.swing.JFrame {
    
    
    private final ProductoDAO productoDAO = new ProductoDAO();
    private final DefaultTableModel modeloTabla = new DefaultTableModel();

    /**
     * Creates new form FrameProducto
     */
    public FrameProducto() {
        initComponents();
        configurarTabla();
        cargarProductos();
    }

     private void configurarTabla(){
     modeloTabla.setColumnIdentifiers(new Object[]{"ID", "Nombre", "Precio", "Cantidad"});
     tablaProductos.setModel(modeloTabla);
     }   
    
     private void cargarProductos(){
     modeloTabla.setRowCount(0);
     List<Producto> lista = productoDAO.consultar();
     for (Producto p : lista){
     modeloTabla.addRow(new Object[]{
     p.getIdProducto(),
     p.getNombre(),
     p.getPrecio(),
     p.getCantidad()
     });
     }
     }
    
     private void limpiarCampos(){
     txtId.setText("");
     txtNombre.setText("");
     txtPrecio.setText("");
     txtCantidad.setText("");
     tablaProductos.clearSelection();
     }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtId = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtPrecio = new javax.swing.JTextField();
        txtCantidad = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnConsultar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnActualzar = new javax.swing.JButton();
        btnElminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaProductos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ID");

        jLabel2.setText("Nombre");

        jLabel3.setText("Precio");

        jLabel4.setText("Cantidad");

        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(this::btnConsultarActionPerformed);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnActualzar.setText("Actualizar");
        btnActualzar.addActionListener(this::btnActualzarActionPerformed);

        btnElminar.setText("Elmiinar");
        btnElminar.addActionListener(this::btnElminarActionPerformed);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        tablaProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablaProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaProductosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaProductos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jLabel1)
                        .addGap(193, 193, 193)
                        .addComponent(jLabel2)
                        .addGap(221, 221, 221)
                        .addComponent(jLabel3)
                        .addGap(175, 175, 175)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(63, 63, 63)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnGuardar)
                                        .addGap(84, 84, 84)
                                        .addComponent(btnActualzar))
                                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnConsultar))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(75, 75, 75)
                                .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(111, 111, 111)
                                .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(46, 46, 46)
                                .addComponent(btnElminar)
                                .addGap(80, 80, 80)
                                .addComponent(btnLimpiar))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 718, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(190, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(55, 55, 55)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnConsultar)
                    .addComponent(btnGuardar)
                    .addComponent(btnActualzar)
                    .addComponent(btnElminar)
                    .addComponent(btnLimpiar))
                .addGap(40, 40, 40)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(107, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        cargarProductos();
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try{
        Producto p = new Producto();
        p.setNombre(txtNombre.getText().trim());
        p.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
        p.setCantidad(Integer.parseInt(txtCantidad.getText()));
        
        if(productoDAO.guardar(p)){
        JOptionPane.showMessageDialog(this, "El producto se guardo correctamente.");
        cargarProductos();
        limpiarCampos();
        }else{
        JOptionPane.showMessageDialog(this, "No se guardo el producto.");
        }
        }catch (NumberFormatException ex){
        JOptionPane.showMessageDialog(this, "Verifica que el precio y cantidad sean numeros validos.");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnActualzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualzarActionPerformed
       if(txtId.getText().trim().isEmpty()){
       JOptionPane.showMessageDialog(this, "Selecciona un producto de la tabla para actualizar.");
          return;
    }//GEN-LAST:event_btnActualzarActionPerformed
       
         try {
       Producto p = new Producto();
       p.setIdProducto(Integer.parseInt(txtId.getText().trim()));
       p.setNombre(txtNombre.getText().trim());
       p.setPrecio(Double.parseDouble(txtPrecio.getText().trim()));
       p.setCantidad(Integer.parseInt(txtCantidad.getText().trim()));
       
       if(productoDAO.actualizar(p)){
           JOptionPane.showMessageDialog(this, " Producto actualizado correctamente.");
           cargarProductos();
           limpiarCampos();
       }else{
           JOptionPane.showMessageDialog(this, "No se pudo actualizar el producto.");
       }
       }catch(NumberFormatException ex){
       JOptionPane.showMessageDialog(this, "Verifica los datos antes de actualizar.");
       }
      }
    
    private void btnElminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnElminarActionPerformed
      if(txtId.getText().trim().isEmpty()){
      JOptionPane.showMessageDialog(this, "Selecciona un producto de la tabla para eliminar.");
      return;
      }
      
      int id  = Integer.parseInt(txtId.getText().trim());
      int confirmacion = JOptionPane.showConfirmDialog(this, "Seguro que deseas eliminar este producto?", "Confirmar", JOptionPane.YES_OPTION);
      
      if(confirmacion == JOptionPane.YES_OPTION){
      if(productoDAO.eliminar(id)){
      JOptionPane.showMessageDialog(this, " Producto eliminado correctamente.");
      cargarProductos();
      limpiarCampos();
      }else{
      JOptionPane.showMessageDialog(this, " No se pudo eliminar el producto.");
      }
      }
    }//GEN-LAST:event_btnElminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
       limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tablaProductosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaProductosMouseClicked
      int fila = tablaProductos.getSelectedRow();
      if (fila>0){
            txtId.setText(modeloTabla.getValueAt(fila, 0).toString());
        txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
        txtPrecio.setText(modeloTabla.getValueAt(fila, 2).toString());
        txtCantidad.setText(modeloTabla.getValueAt(fila, 3).toString());
      
      }
    }//GEN-LAST:event_tablaProductosMouseClicked

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
           ex.printStackTrace();
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrameProducto().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualzar;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnElminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaProductos;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
   

