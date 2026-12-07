package frame;

import konfigdb.crud;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

  

    public class framekreditcr extends javax.swing.JFrame {

        private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(framekreditcr.class.getName());

        private crud perintah;

        public framekreditcr() {
            initComponents();
            this.setLocationRelativeTo(null);
            perintah = new crud();
            this.tampilDataKreditCR();
        }

        @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jLabel1 = new javax.swing.JLabel();
        txtIdCR = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtIdKredit = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtFile = new javax.swing.JTextField();
        btnsimpan = new javax.swing.JButton();
        btnubah = new javax.swing.JButton();
        btnhapus = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtTanggal = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelkreditcr = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("ID Kredit CR");

        jLabel2.setText("ID Kedit");

        jLabel3.setText("Tanggal");

        txtFile.addActionListener(this::txtFileActionPerformed);

        btnsimpan.setText("simpan");
        btnsimpan.addActionListener(this::btnsimpanActionPerformed);

        btnubah.setText("ubah");
        btnubah.addActionListener(this::btnubahActionPerformed);

        btnhapus.setText("hapus");
        btnhapus.addActionListener(this::btnhapusActionPerformed);

        jLabel4.setText("Total Kredit CR");

        jLabel5.setText("File Kredit CR");

        txtTotal.addActionListener(this::txtTotalActionPerformed);

        tabelkreditcr.setModel(new javax.swing.table.DefaultTableModel(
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
        tabelkreditcr.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelkreditcrMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabelkreditcr);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtIdKredit, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnsimpan)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(41, 41, 41)
                                    .addComponent(txtFile, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addComponent(btnubah)
                                            .addGap(39, 39, 39)
                                            .addComponent(btnhapus))
                                        .addComponent(txtTanggal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtIdCR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtTotal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))))))))
            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 472, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtIdCR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtIdKredit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtFile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(53, 53, 53)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnsimpan)
                    .addComponent(btnubah)
                    .addComponent(btnhapus))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tampilDataKreditCR() {
        try {
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID Kredit CR");
            model.addColumn("ID Kredit");
            model.addColumn("Tanggal");
            model.addColumn("Total Kredit CR");
            model.addColumn("File Kredit CR");

            Statement st = perintah.koneksiDB.createStatement();
            ResultSet rs = st.executeQuery("select * from kredit_cr order by id_kreditcr asc");
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id_kreditcr"),
                    rs.getString("id_kredit"),
                    rs.getString("tgl_kreditcr"),
                    rs.getString("total_kreditcr"),
                    rs.getString("file_kreditcr")
                });
            }
            tabelkreditcr.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private boolean inputKosong() {
        if (txtIdCR.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID kredit CR belum diisi");
            txtIdCR.requestFocus();
            return true;
        }
        if (txtIdKredit.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID kredit belum diisi");
            txtIdKredit.requestFocus();
            return true;
        }
        if (txtTanggal.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "tanggal belum diisi");
            txtTanggal.requestFocus();
            return true;
        }
        if (txtTotal.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "total kredit CR belum diisi");
            txtTotal.requestFocus();
            return true;
        }
        if (txtFile.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "file kredit CR belum diisi");
            txtFile.requestFocus();
            return true;
        }
        return false;
    }

    private void bersihForm() {
        txtIdCR.setText("");
        txtIdKredit.setText("");
        txtTanggal.setText("");
        txtTotal.setText("");
        txtFile.setText("");
        txtIdCR.requestFocus();
    }

    private String sel(int baris, int kolom) {
        Object v = tabelkreditcr.getValueAt(baris, kolom);
        return v == null ? "" : v.toString();
    }

    private void btnsimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsimpanActionPerformed
        if (inputKosong()) {
            return;
        }
        perintah.simpanKreditCR(txtIdCR.getText(), txtIdKredit.getText(), txtTanggal.getText(),
                txtTotal.getText(), txtFile.getText());
        if (perintah.cekcr == true) {
            txtIdKredit.setText(perintah.varidkreditcr);
            txtTanggal.setText(perintah.vartglcr);
            txtTotal.setText(perintah.vartotalkreditcr);
            txtFile.setText(perintah.varfilecr);
        }
        tampilDataKreditCR();
    }//GEN-LAST:event_btnsimpanActionPerformed

    private void btnubahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnubahActionPerformed
        if (inputKosong()) {
            return;
        }
        perintah.ubahKreditCR(txtIdCR.getText(), txtIdKredit.getText(), txtTanggal.getText(),
                txtTotal.getText(), txtFile.getText());
        tampilDataKreditCR();
    }//GEN-LAST:event_btnubahActionPerformed

    private void btnhapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnhapusActionPerformed
        if (txtIdCR.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "pilih data di tabel terlebih dahulu");
            return;
        }
        perintah.hapusKreditCR(txtIdCR.getText());
        tampilDataKreditCR();
        bersihForm();

    }//GEN-LAST:event_btnhapusActionPerformed

    private void txtFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFileActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFileActionPerformed

    private void txtTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalActionPerformed

    private void tabelkreditcrMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelkreditcrMouseClicked
        int i = tabelkreditcr.getSelectedRow();
        if (i < 0) {
            return;
        }
        txtIdCR.setText(sel(i, 0));
        txtIdKredit.setText(sel(i, 1));
        txtTanggal.setText(sel(i, 2));
        txtTotal.setText(sel(i, 3));
        txtFile.setText(sel(i, 4));
        

    }//GEN-LAST:event_tabelkreditcrMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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

        java.awt.EventQueue.invokeLater(() -> new framekreditcr().setVisible(true));
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnhapus;
    private javax.swing.JButton btnsimpan;
    private javax.swing.JButton btnubah;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tabelkreditcr;
    private javax.swing.JTextField txtFile;
    private javax.swing.JTextField txtIdCR;
    private javax.swing.JTextField txtIdKredit;
    private javax.swing.JTextField txtTanggal;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables

    }