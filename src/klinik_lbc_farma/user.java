/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package klinik_lbc_farma;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author rivai
 */
public class user extends javax.swing.JFrame {
    String header [] ={"Id user","Nama ","Password","Jabatan",};
Connection con;
Statement st;
koneksi kon=new koneksi();
private DefaultTableModel tabMode;
String query;

    /**
     * Creates new form user
     */
    public user() {
        initComponents();
        tampilDataTabel();
        
        
    }
    
    public void removeTable(){
    try {
        for (int t=tabMode.getRowCount();t>0;t--)
        {tabMode.removeRow(0);}
    } catch (Exception ex) {
    System.out.println(ex);
    }
}
    
    
    
    public void tampilDataTabel(){
removeTable();
            try {
                con=kon.open();
                st=con.createStatement();
                query="SELECT*from user";
                ResultSet rs= st.executeQuery(query);
                while(rs.next()){
                String a=rs.getString("id_user");
                String b =rs.getString("user_name");
                String c=rs.getString("password");
                String d=rs.getString("rules");         
                String data[]={a,b,c,d};
                tabMode.addRow(data);
               
                }
            } catch (SQLException sqle) {
                JOptionPane.showMessageDialog(null, " Data gagal masuk tabel "+sqle);
            }
}
    
    void input(){
    
    try {
kon.QUERY("insert into user (id_user,user_name,password,rules) values ('"+txtiduser.getText()+"','"+
                                                                        txtnama.getText()+"','"+
                                                                        txtpass.getText()+"','"+
                                                                        cborules.getSelectedItem()+" ')","simpan");

tampilDataTabel();      
    } catch (Exception sqle) {
        JOptionPane.showMessageDialog(rootPane, " Data Gagal di Simpan "+sqle.getMessage());
    }
}
    
    private void ShowDataTabelKeText(){
    txtiduser.setText(String.valueOf(jTable1.getValueAt(jTable1.getSelectedRow(), 0)));
    txtnama.setText(String.valueOf(jTable1.getValueAt(jTable1.getSelectedRow(),1)));
txtpass.setText(String.valueOf(jTable1.getValueAt(jTable1.getSelectedRow(),2)));
cborules.setSelectedItem(String.valueOf(jTable1.getValueAt(jTable1.getSelectedRow(),3)));

    
        txtiduser.setEditable(true);
        txtnama.setEditable(true);
        txtpass.setEditable(true);
        cborules.setEditable(true);
      
        }    
    
    private void update(){
    
    try {
         kon.QUERY("update user set id_user='"+txtiduser.getText()+"',user_name='"+
                                            txtnama.getText()+"',password='"+
                                           txtpass.getText()+"',rules='"+
                 cborules.getSelectedItem()+"'where id_user='"+
                                           txtiduser.getText()+"' "," Ubah");
        tampilDataTabel();
        
        
    } catch (Exception sqle) {
        JOptionPane.showMessageDialog(rootPane,  "data gagal diubah "+sqle.getMessage());
    }
}
    
    void Delete(){
if (JOptionPane.showConfirmDialog
        (this,"Apakah Anda Yakin Akan Menghapus Data Ini???","Konfirmasi",
        JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE)==
        JOptionPane.YES_OPTION)
{
  try {
       kon.QUERY("delete from user where id_user='"+txtiduser.getText()+"' ","hapus");
        tampilDataTabel();
        
            } catch (Exception sqle) {
        JOptionPane.showMessageDialog(rootPane," data gagal dihapus "+sqle.getMessage());
    }
}

}
    
    void user(){
    String jabatan = String.valueOf(cborules.getSelectedItem());
    if (jabatan=="admin"){
        String handphone = "";
    try {
        kon.QUERY("insert into admin (id_user,nama_admin,hp) values ('"+txtiduser.getText()+"','"+
                                                                        txtnama.getText()+"','"+
                                                                        
                                                                        handphone+" ')");

      
    } catch (Exception sqle) {
        JOptionPane.showMessageDialog(rootPane, " Data Gagal di Simpan "+sqle.getMessage());
    }
    
    
    }
    else {
    String spesialisasi = "";
    try {
        kon.QUERY("insert into dokter (id_user,nama_dokter,spesialisasi) values ('"+txtiduser.getText()+"','"+
                                                                        txtnama.getText()+"','"+
                                                                        
                                                                        spesialisasi+" ')");

      
    } catch (Exception sqle) {
        JOptionPane.showMessageDialog(rootPane, " Data Gagal di Simpan "+sqle.getMessage());
    }
    }
    }

    
    
    
    
    
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtjabatan = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtiduser = new javax.swing.JTextField();
        txtnama = new javax.swing.JTextField();
        txtpass = new javax.swing.JTextField();
        btninput = new javax.swing.JButton();
        btnedit = new javax.swing.JButton();
        btndelete = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        cborules = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Data Karyawan");

        jLabel2.setText("Id user");

        jLabel3.setText("Nama");

        jLabel4.setText("password");

        jLabel5.setText("Jabatan");

        btninput.setText("Input");
        btninput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btninputActionPerformed(evt);
            }
        });

        btnedit.setText("Edit");
        btnedit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneditActionPerformed(evt);
            }
        });

        btndelete.setText("Delete");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });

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
        tabMode=new DefaultTableModel(null,header);
        jTable1.setModel(tabMode);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        cborules.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "admin", "dokter", " " }));

        jButton1.setText("Close");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(408, 408, 408)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(96, 96, 96)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(67, 67, 67)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cborules, 0, 248, Short.MAX_VALUE)
                            .addComponent(txtpass)
                            .addComponent(txtnama)
                            .addComponent(txtiduser)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(153, 153, 153)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btninput)
                                .addGap(60, 60, 60)
                                .addComponent(btnedit)
                                .addGap(53, 53, 53)
                                .addComponent(btndelete)))))
                .addGap(276, 276, 276))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jButton1)
                .addGap(106, 106, 106))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtiduser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtnama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(txtpass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(55, 55, 55)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btninput)
                            .addComponent(btnedit)
                            .addComponent(btndelete))
                        .addGap(65, 65, 65)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(cborules, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addComponent(jButton1)
                .addGap(0, 58, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btninputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btninputActionPerformed
input();  
user();// TODO add your handling code here:
    }//GEN-LAST:event_btninputActionPerformed

    private void btneditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneditActionPerformed
update();        // TODO add your handling code here:
    }//GEN-LAST:event_btneditActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
ShowDataTabelKeText();        // TODO add your handling code here:
    }//GEN-LAST:event_jTable1MouseClicked

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
Delete();        // TODO add your handling code here:
    }//GEN-LAST:event_btndeleteActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
dispose();
admin x = new admin();
        
x.setLocationRelativeTo(null);
x.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(user.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(user.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(user.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(user.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new user().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnedit;
    private javax.swing.JButton btninput;
    private javax.swing.JComboBox<String> cborules;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtiduser;
    private javax.swing.JTextField txtjabatan;
    private javax.swing.JTextField txtnama;
    private javax.swing.JTextField txtpass;
    // End of variables declaration//GEN-END:variables
}
