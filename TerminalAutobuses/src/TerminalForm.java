import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class TerminalForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TerminalForm.class.getName());

    


    private Autobus bus = new Autobus();
    private JButton[] botones = new JButton[Autobus.TOTAL_ASIENTOS + 1];
    private int asientoSeleccionado = -1;

    public TerminalForm() {
        initComponents();
        setLocationRelativeTo(null);
        btnReporte.setEnabled(false);
        construirAsientos();
        cargarDestinos();
        actualizarVista();
        txtSalida.append("Autobús listo para salir de " + bus.getNombreTerminalActual() + "\n");
    }
    
     private void construirAsientos() {
         panelAsientos.removeAll();
    panelAsientos.setLayout(new GridLayout(5, 5, 5, 5));
    int numero = 1;
    for (int fila = 0; fila < 5; fila++) {
        for (int col = 0; col < 5; col++) {
            if (col == 2) {
                panelAsientos.add(new JLabel(""));   // pasillo
            } else {
                final int n = numero++;
                JButton b = new JButton(String.valueOf(n));
                b.setOpaque(true);
                b.setBorderPainted(false);
                b.addActionListener(e -> seleccionarAsiento(n));
                botones[n] = b;
                panelAsientos.add(b);
            }
        }
    }
    panelAsientos.revalidate();
    panelAsientos.repaint();
     }
    private void seleccionarAsiento(int numero) {

     if (!bus.asientoDisponible(numero)) {
        JOptionPane.showMessageDialog(this, "El asiento " + numero + " está ocupado.");
        return;
    }
    asientoSeleccionado = numero;
    lblAsiento.setText("Asiento: " + numero);
    actualizarVista();
     
}
    private void cargarDestinos() {
    cmbDestino.removeAllItems();
    for (int i = bus.getTerminalActual() + 1; i < Autobus.TERMINALES.length; i++) {
        cmbDestino.addItem(Autobus.TERMINALES[i]);
    }
    }
    private void actualizarVista() {
    
        for (int i = 1; i <= Autobus.TOTAL_ASIENTOS; i++) {
        if (!bus.asientoDisponible(i)) {
            botones[i].setBackground(Color.RED);
            botones[i].setForeground(Color.WHITE);
        } else if (i == asientoSeleccionado) {
            botones[i].setBackground(Color.BLUE);
            botones[i].setForeground(Color.WHITE);
        } else {
            botones[i].setBackground(Color.GREEN);
            botones[i].setForeground(Color.BLACK);
        }
    }
    lblTerminal.setText("Terminal actual: " + bus.getNombreTerminalActual());
    lblDisponibles.setText("Asientos disponibles: " + bus.contarDisponibles());
    lblAsiento.setText(asientoSeleccionado == -1 ? "Asiento: ninguno" : "Asiento: " + asientoSeleccionado);

        
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelAsientos = new javax.swing.JPanel();
        lblTerminal = new javax.swing.JLabel();
        lblDisponibles = new javax.swing.JLabel();
        lblPasajero = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblDestino = new javax.swing.JLabel();
        cmbDestino = new javax.swing.JComboBox<>();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        JScrollSalida = new javax.swing.JScrollPane();
        txtSalida = new javax.swing.JTextArea();
        btnVender = new javax.swing.JButton();
        btnAvanzar = new javax.swing.JButton();
        btnReporte = new javax.swing.JButton();
        lblAsiento = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelAsientos.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        panelAsientos.setForeground(new java.awt.Color(153, 153, 153));
        panelAsientos.setPreferredSize(new java.awt.Dimension(300, 300));

        javax.swing.GroupLayout panelAsientosLayout = new javax.swing.GroupLayout(panelAsientos);
        panelAsientos.setLayout(panelAsientosLayout);
        panelAsientosLayout.setHorizontalGroup(
            panelAsientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 296, Short.MAX_VALUE)
        );
        panelAsientosLayout.setVerticalGroup(
            panelAsientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 296, Short.MAX_VALUE)
        );

        lblTerminal.setText("Terminal Disponible: ");

        lblDisponibles.setText("Asientos Disponibles: ");

        lblPasajero.setText("Nombre de pasajero:");

        txtNombre.addActionListener(this::txtNombreActionPerformed);

        lblDestino.setText("Destino:");

        lblPrecio.setText("Precio:");

        txtPrecio.addActionListener(this::txtPrecioActionPerformed);

        txtSalida.setEditable(false);
        txtSalida.setColumns(20);
        txtSalida.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        txtSalida.setRows(5);
        txtSalida.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        JScrollSalida.setViewportView(txtSalida);

        btnVender.setText("Vender Boleto");
        btnVender.addActionListener(this::btnVenderActionPerformed);

        btnAvanzar.setText("Avanzar Sig. Terminal");
        btnAvanzar.addActionListener(this::btnAvanzarActionPerformed);

        btnReporte.setText("Mostrar Reporte Final");
        btnReporte.addActionListener(this::btnReporteActionPerformed);

        lblAsiento.setText("Asiento ninguno");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelAsientos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(82, 82, 82)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(lblTerminal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblDisponibles, javax.swing.GroupLayout.DEFAULT_SIZE, 123, Short.MAX_VALUE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(lblDestino, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(lblPasajero, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE))
                                            .addComponent(lblPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cmbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(JScrollSalida, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(53, 53, 53)
                                .addComponent(lblAsiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnVender)
                        .addGap(18, 18, 18)
                        .addComponent(btnAvanzar)
                        .addGap(18, 18, 18)
                        .addComponent(btnReporte)))
                .addGap(78, 78, 78))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTerminal)
                        .addGap(18, 18, 18)
                        .addComponent(lblDisponibles)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPasajero)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDestino)
                            .addComponent(cmbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPrecio)
                            .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JScrollSalida, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(lblAsiento)
                                .addGap(96, 96, 96))))
                    .addComponent(panelAsientos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVender)
                    .addComponent(btnAvanzar)
                    .addComponent(btnReporte))
                .addContainerGap(61, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void txtPrecioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecioActionPerformed

    private void btnVenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVenderActionPerformed
String nombre = txtNombre.getText().trim();
if (nombre.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Escribe el nombre del pasajero.");
    return;
}
if (cmbDestino.getSelectedIndex() < 0) {
    JOptionPane.showMessageDialog(this, "No hay destinos disponibles.");
    return;
}
double precio;
try {
    precio = Double.parseDouble(txtPrecio.getText().trim());
    if (precio <= 0) throw new NumberFormatException();
} catch (NumberFormatException ex) {
    JOptionPane.showMessageDialog(this, "Escribe un precio válido (mayor a 0).");
    return;
}
if (asientoSeleccionado == -1) {
    JOptionPane.showMessageDialog(this, "Selecciona un asiento disponible.");
    return;
}

int destinoIdx = bus.getTerminalActual() + 1 + cmbDestino.getSelectedIndex();
try {
    bus.venderBoleto(nombre, destinoIdx, precio, asientoSeleccionado);
    txtSalida.append("Boleto vendido: " + nombre + " | " + bus.getNombreTerminalActual()
            + " -> " + Autobus.TERMINALES[destinoIdx]
            + " | $" + precio + " | Asiento " + asientoSeleccionado + "\n");
    txtNombre.setText("");
    txtPrecio.setText("");
    asientoSeleccionado = -1;
    actualizarVista();
} catch (Exception ex) {
    JOptionPane.showMessageDialog(this, ex.getMessage());
}    }//GEN-LAST:event_btnVenderActionPerformed

    private void btnAvanzarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAvanzarActionPerformed
int bajan = bus.avanzar();
String mensaje = "Llegada a " + bus.getNombreTerminalActual()
        + ": Se bajan " + bajan + " cantidad de pasajeros";
txtSalida.append(mensaje + "\n");
JOptionPane.showMessageDialog(this, mensaje);

asientoSeleccionado = -1;
cargarDestinos();
actualizarVista();

if (bus.esUltimaTerminal()) {
    btnVender.setEnabled(false);
    btnAvanzar.setEnabled(false);
    cmbDestino.setEnabled(false);
    btnReporte.setEnabled(true);
}    }//GEN-LAST:event_btnAvanzarActionPerformed

    private void btnReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteActionPerformed
StringBuilder sb = new StringBuilder();
sb.append("======= REPORTE FINAL DEL VIAJE =======\n");
sb.append(String.format("%-18s %-11s %-11s %9s %7s%n",
        "Pasajero", "Origen", "Destino", "Precio", "Asiento"));
sb.append("---------------------------------------------------------------\n");
for (Pasajero p : bus.getHistorial()) {
    sb.append(String.format("%-18s %-11s %-11s %9.2f %7d%n",
            p.getNombre(), p.getOrigen(), p.getDestino(), p.getPrecio(), p.getAsiento()));
}
sb.append("---------------------------------------------------------------\n");
sb.append(String.format("TOTAL DE GANANCIA: $%.2f%n", bus.getTotalGanancia()));
txtSalida.setText(sb.toString());    }//GEN-LAST:event_btnReporteActionPerformed

    /**
     * @param args the command line arguments
     */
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
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TerminalForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane JScrollSalida;
    private javax.swing.JButton btnAvanzar;
    private javax.swing.JButton btnReporte;
    private javax.swing.JButton btnVender;
    private javax.swing.JComboBox<String> cmbDestino;
    private javax.swing.JLabel lblAsiento;
    private javax.swing.JLabel lblDestino;
    private javax.swing.JLabel lblDisponibles;
    private javax.swing.JLabel lblPasajero;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblTerminal;
    private javax.swing.JPanel panelAsientos;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextArea txtSalida;
    // End of variables declaration//GEN-END:variables
}
