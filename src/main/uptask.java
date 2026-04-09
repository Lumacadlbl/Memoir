/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import config.SessionGuard;
import config.config;
import config.session;
import javax.swing.JOptionPane;

/**
 *
 * @author 63936
 */
public class uptask extends javax.swing.JFrame {
 private tasktbl parent;
 private String selectedUserId = null;
 private String userId;

    public uptask() {
        initComponents();
          if (!SessionGuard.checkAccess(this)) {
        return;
        
        
    }
    }
    
    public uptask(String taskId, String taskTitle, String taskDescription, String dueDate, String status) {
    initComponents();
    
    
    this.taskId = taskId; // store task ID for update

    // Populate fields
    title.setText(taskTitle);
    des.setText(taskDescription);
    due.setText(dueDate);
    stats.setSelectedItem(status);
    
    displayeEmp();
    
    reassign.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        int row = reassign.getSelectedRow();
        
        if(row >= 0){
            selectedUserId = reassign.getValueAt(row, 0).toString(); // column 0 = id
        }
    }
});
}
    
     void displayeEmp(){
    
        config conf = new config();
        String sql = "SELECT id, name, email FROM user_tbl";
        conf.displayData(sql, reassign);
     }


      private String taskId;
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        title = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        des = new javax.swing.JTextArea();
        due = new javax.swing.JTextField();
        stats = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        reassign = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(title, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 110, 220, 40));

        des.setColumns(20);
        des.setRows(5);
        jScrollPane1.setViewportView(des);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 180, 220, 100));

        due.setText("mm/dd/yyyy");
        getContentPane().add(due, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 370, 220, 40));

        stats.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Done", "Pending", "Approved", "Assigned" }));
        getContentPane().add(stats, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 420, 220, 40));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setText("Title:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, -1, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Description:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, -1, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Due Date:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, 40));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Status:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 420, -1, 40));

        jPanel1.setBackground(new java.awt.Color(64, 163, 215));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Update Task Assignment");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 440, 80));

        jButton1.setBackground(new java.awt.Color(64, 163, 215));
        jButton1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Update Task");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 480, 200, 40));

        reassign.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(reassign);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 290, 220, 60));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Re-Assign To: ");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, 110, 60));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/up.jpg"))); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 440, 540));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
                                      
    String taskTitle = title.getText();
    String taskDescription = des.getText();
    String dueDate = due.getText();
    String status = stats.getSelectedItem().toString();

    if(taskTitle.isEmpty() || taskDescription.isEmpty() || dueDate.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please fill all fields.", "Warning", javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }

    config conf = new config();

    String sql;

    // If user selected → update assigned_user + clear decline_reason
    if(selectedUserId != null){
        sql = "UPDATE task_tbl SET title = ?, description = ?, due_date = ?, status = ?, assigned_user = ?, decline_reason = NULL WHERE task_id = ?";
        conf.updateRecord(sql, taskTitle, taskDescription, dueDate, status, selectedUserId, taskId);
    } else {
        // No reassignment
        sql = "UPDATE task_tbl SET title = ?, description = ?, due_date = ?, status = ? WHERE task_id = ?";
        conf.updateRecord(sql, taskTitle, taskDescription, dueDate, status, taskId);
    }

    javax.swing.JOptionPane.showMessageDialog(this, "Task updated successfully.");

    tasktbl taskTable = new tasktbl();
    taskTable.setVisible(true);
    this.dispose(); 

    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(uptask.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(uptask.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(uptask.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(uptask.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
               if (session.getInstance().getUserId() == 0) {
   JOptionPane.showMessageDialog(null, "Please log in first!");
    LoginFrame login = new LoginFrame();
    login.setVisible(true);
} else {
    // User logged in → show dashboard
    uptask admin = new uptask();
    admin.setVisible(true);
}
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea des;
    private javax.swing.JTextField due;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable reassign;
    private javax.swing.JComboBox<String> stats;
    private javax.swing.JTextField title;
    // End of variables declaration//GEN-END:variables
}
