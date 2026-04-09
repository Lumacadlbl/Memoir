/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import config.SessionGuard;
import config.config;
import config.session;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author 63936
 */
public class tasktbl extends javax.swing.JFrame {
int userId;
String userName;
String userStatus;
String userEmail;
String userContact;
    
 
    public tasktbl() {
        initComponents();
           session sess = session.getInstance();

    lblID.setText("ID: " + sess.getUserId());
    lblName.setText("Name: " + sess.getUserName());
    lblStatus.setText("Status: " + sess.getUserStatus());
    lblcontact.setText("Contact: " + sess.getUserContact());
        displayeEmp();
       if (!SessionGuard.checkAccess(this)) {
        return;
    }
    }

      void displayeEmp(){
    
        config conf = new config();
        String sql = "SELECT task_id, title, description, due_date, status, decline_reason FROM task_tbl";
        conf.displayData(sql, tasktbl);
      }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        dashboard = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        employee = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        reports = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        logout = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        assign = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        editbtn = new javax.swing.JButton();
        deletebtn = new javax.swing.JButton();
        search = new javax.swing.JTextField();
        searchbtn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tasktbl = new javax.swing.JTable();
        backtbl = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblID = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        lblcontact = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(49, 182, 230));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dashboard.setBackground(new java.awt.Color(49, 118, 198));
        dashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboardMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashboardMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dashboardMouseExited(evt);
            }
        });
        dashboard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Dashboard");
        dashboard.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 13, 90, 24));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/dashboard-removebg-preview.png"))); // NOI18N
        dashboard.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 0, 50, 50));

        jPanel1.add(dashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 180, 50));

        employee.setBackground(new java.awt.Color(120, 118, 240));
        employee.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Management");
        employee.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(58, 13, 100, 24));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/prof-removebg-preview.png"))); // NOI18N
        employee.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 5, -1, 40));

        jPanel1.add(employee, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 190, 50));

        reports.setBackground(new java.awt.Color(49, 118, 198));
        reports.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reportsMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                reportsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                reportsMouseExited(evt);
            }
        });
        reports.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Reports");
        reports.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(68, 13, -1, 24));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/reports-removebg-preview.png"))); // NOI18N
        reports.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 60, 50));

        jPanel1.add(reports, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 180, 50));

        logout.setBackground(new java.awt.Color(49, 118, 198));
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutMouseExited(evt);
            }
        });
        logout.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Logout");
        logout.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, 60, 24));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/logut-removebg-preview.png"))); // NOI18N
        logout.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 5, -1, 40));

        jPanel1.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, 180, 50));

        assign.setBackground(new java.awt.Color(49, 118, 198));
        assign.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                assignMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                assignMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                assignMouseExited(evt);
            }
        });
        assign.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText("Assign Task");
        assign.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, 50));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/assign-removebg-preview.png"))); // NOI18N
        assign.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 5, 40, 40));

        jPanel1.add(assign, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 180, 50));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 200, 390));

        jPanel2.setBackground(new java.awt.Color(120, 118, 240));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        editbtn.setBackground(new java.awt.Color(49, 118, 198));
        editbtn.setForeground(new java.awt.Color(255, 255, 255));
        editbtn.setText("EDIT");
        editbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editbtnActionPerformed(evt);
            }
        });
        jPanel2.add(editbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 75, -1));

        deletebtn.setBackground(new java.awt.Color(49, 118, 198));
        deletebtn.setForeground(new java.awt.Color(255, 255, 255));
        deletebtn.setText("DELETE");
        deletebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletebtnActionPerformed(evt);
            }
        });
        jPanel2.add(deletebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 10, -1, -1));

        search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                searchKeyTyped(evt);
            }
        });
        jPanel2.add(search, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 10, 226, -1));

        searchbtn.setBackground(new java.awt.Color(49, 118, 198));
        searchbtn.setForeground(new java.awt.Color(255, 255, 255));
        searchbtn.setText("SEARCH");
        searchbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchbtnActionPerformed(evt);
            }
        });
        jPanel2.add(searchbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 10, -1, -1));

        tasktbl.setBackground(new java.awt.Color(49, 118, 198));
        tasktbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tasktbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(tasktbl);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 590, 270));

        backtbl.setBackground(new java.awt.Color(49, 118, 198));
        backtbl.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        backtbl.setForeground(new java.awt.Color(255, 255, 255));
        backtbl.setText("Back to Accounts Table");
        backtbl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backtblActionPerformed(evt);
            }
        });
        jPanel2.add(backtbl, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 330, 240, 50));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 160, 610, 390));

        jLabel2.setFont(new java.awt.Font("Bauhaus 93", 0, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(49, 46, 129));
        jLabel2.setText("Control Center");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, 690, 60));

        jPanel3.setBackground(new java.awt.Color(120, 118, 240));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblID.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblID.setForeground(new java.awt.Color(255, 255, 255));
        lblID.setText("ID: ");
        jPanel3.add(lblID, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 84, 50));

        lblName.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblName.setForeground(new java.awt.Color(255, 255, 255));
        lblName.setText("Name:");
        jPanel3.add(lblName, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 0, 290, 50));

        lblStatus.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblStatus.setForeground(new java.awt.Color(255, 255, 255));
        lblStatus.setText("Status: ");
        jPanel3.add(lblStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 0, 130, 50));

        lblcontact.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        lblcontact.setForeground(new java.awt.Color(255, 255, 255));
        lblcontact.setText("Contact:");
        jPanel3.add(lblcontact, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, 140, 50));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 810, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Blue and White Simple Modern Blank Page Border A4 Landscape.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseClicked

        admindashboard admin = new admindashboard();
        admin.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_dashboardMouseClicked

    private void dashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseEntered
        dashboard.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_dashboardMouseEntered

    private void dashboardMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseExited
        dashboard.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_dashboardMouseExited

    private void reportsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportsMouseClicked
        adreports reps = new adreports();
        reps.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_reportsMouseClicked

    private void reportsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportsMouseEntered
        reports.setBackground(new Color (120, 118, 240) );

    }//GEN-LAST:event_reportsMouseEntered

    private void reportsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportsMouseExited
        reports.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_reportsMouseExited

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
        Landingpage land = new Landingpage();
        land.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_logoutMouseClicked

    private void logoutMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseEntered
        logout.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_logoutMouseEntered

    private void logoutMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseExited
        logout.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_logoutMouseExited

    private void assignMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_assignMouseClicked
        assign ass = new assign();
        ass.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_assignMouseClicked

    private void assignMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_assignMouseEntered
        assign.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_assignMouseEntered

    private void assignMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_assignMouseExited
        assign.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_assignMouseExited

    private void editbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editbtnActionPerformed

        int selectedRow = tasktbl.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a task to update.", "Warning", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Get selected task data from the table
    String taskId = tasktbl.getValueAt(selectedRow, 0).toString();
    String title  = tasktbl.getValueAt(selectedRow, 1).toString();
    String description  = tasktbl.getValueAt(selectedRow, 2).toString();
    String due_date   = tasktbl.getValueAt(selectedRow, 3).toString();
    String status = tasktbl.getValueAt(selectedRow, 4).toString();

    // Open Update frame with constructor
    uptask updateFrame = new uptask(taskId, title, description, due_date, status); // <-- use these variables
    updateFrame.setVisible(true);
    this.setEnabled(false); // optional, disables emptbl while update is open
    }//GEN-LAST:event_editbtnActionPerformed

    private void deletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletebtnActionPerformed

        int selectedRow = tasktbl.getSelectedRow(); // get selected row

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a Task to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Get user ID from the selected row (assuming ID is in column 0)
        int userId = Integer.parseInt(tasktbl.getValueAt(selectedRow, 0).toString());

        // Confirm deletion
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this Task?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // Use your config class to delete
        config conf = new config();
        String sql = "DELETE FROM task_tbl WHERE task_id = ?";
        conf.deleteRecord(sql, userId);

        // Remove row from JTable
        ((DefaultTableModel) tasktbl.getModel()).removeRow(selectedRow);

        JOptionPane.showMessageDialog(this, "Task deleted successfully.");

    }//GEN-LAST:event_deletebtnActionPerformed

    private void searchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchKeyTyped
        String searchtxt = search.getText();
        String sql = "SELECT task_id, title, description, due_date, status FROM task_tbl WHERE task_id LIKE ? OR title LIKE ? OR description LIKE ? OR status LIKE ? OR due_date LIKE ?";
        config conf = new config();
        conf.displayData(sql, tasktbl, "%" + searchtxt + "%", "%" + searchtxt + "%", "%" + searchtxt + "%", "%" + searchtxt +  "%","%" + searchtxt + "%");
    }//GEN-LAST:event_searchKeyTyped

    private void searchbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchbtnActionPerformed
        String searchtxt = search.getText();
        String sql = "SELECT task_id, title, description, due_date, status FROM task_tbl WHERE task_id LIKE ? OR title LIKE ? OR description LIKE ? OR status LIKE ? OR due_date LIKE ?";
        config conf = new config();
        conf.displayData(sql, tasktbl,
            "%" + searchtxt + "%",
            "%" + searchtxt + "%",
            "%" + searchtxt + "%",
            "%" + searchtxt + "%",
            "%" + searchtxt + "%"
        );
    }//GEN-LAST:event_searchbtnActionPerformed

    private void backtblActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backtblActionPerformed
       emptbl emp = new emptbl();
       emp.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_backtblActionPerformed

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
            java.util.logging.Logger.getLogger(tasktbl.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(tasktbl.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(tasktbl.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(tasktbl.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    tasktbl admin = new tasktbl();
    admin.setVisible(true);
}
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel assign;
    private javax.swing.JButton backtbl;
    private javax.swing.JPanel dashboard;
    private javax.swing.JButton deletebtn;
    private javax.swing.JButton editbtn;
    private javax.swing.JPanel employee;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblID;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblcontact;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel reports;
    private javax.swing.JTextField search;
    private javax.swing.JButton searchbtn;
    private javax.swing.JTable tasktbl;
    // End of variables declaration//GEN-END:variables
}
