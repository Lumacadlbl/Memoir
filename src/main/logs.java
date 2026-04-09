/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import config.SessionGuard;
import config.config;
import config.session;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
/**
 *
 * @author 63936
 */
public class logs extends javax.swing.JFrame {

    
    int userId;
String userName;
String userStatus;
String userEmail;
String userContact;


private javax.swing.JTable logTable;
private javax.swing.table.DefaultTableModel logModel;

    public logs() {
    initComponents();

    
    session sess = session.getInstance();
    userId = sess.getUserId();
    userName = sess.getUserName();
    userStatus = sess.getUserStatus();
    userEmail = sess.getUserEmail();
    userContact = sess.getUserContact();

    lblID.setText("ID: " + userId);
    lblName.setText("Name: " + userName);
    lblStatus.setText("Status: " + userStatus);
    lblcontact.setText("Contact: " + userContact);
    
      if (!SessionGuard.checkAccess(this)) {
        return;
    }
 String[] columns = {"Username", "Login Time"};
logModel = new javax.swing.table.DefaultTableModel(columns, 0);
logTable = new JTable(logModel) {
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
};

// Font, row height, grid
logTable.setFont(new java.awt.Font("Tahoma", java.awt.Font.PLAIN, 12));
logTable.setRowHeight(25);
logTable.setGridColor(Color.LIGHT_GRAY);

// Table header styling
logTable.getTableHeader().setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 12));
logTable.getTableHeader().setBackground(new Color(49, 182, 230));
logTable.getTableHeader().setForeground(Color.BLACK);

// Cell renderer for colors
logTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
    @Override
    public java.awt.Component getTableCellRendererComponent(JTable table, Object value,
            boolean isSelected, boolean hasFocus, int row, int column) {
        java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (isSelected) {
            c.setBackground(new Color(200, 200, 255));
            c.setForeground(Color.BLACK);
        } else {
            c.setBackground(new Color(49, 182, 230));
            c.setForeground(Color.WHITE);
        }
        return c;
    }
});

// --- Panel layout ---
jPanel2.removeAll();
jPanel2.setLayout(new BorderLayout(10, 10)); // padding around

// Scroll pane for the table
JScrollPane scroll = new JScrollPane(logTable);
scroll.setPreferredSize(new java.awt.Dimension(580, 280)); // adjust height
jPanel2.add(scroll, BorderLayout.CENTER);

// Panel for buttons (Refresh + Home)
JPanel btnPanel = new JPanel();
btnPanel.setBackground(new Color(120, 118, 240)); // match panel bg
btnPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 5)); // 15px gap between buttons

// Refresh button
JButton refreshBtn = new JButton("Refresh Logs");
refreshBtn.setBackground(new Color(49, 118, 198));
refreshBtn.setForeground(Color.WHITE);
refreshBtn.setPreferredSize(new java.awt.Dimension(130, 30));
refreshBtn.setFont(new java.awt.Font("Tahoma", Font.BOLD, 12));
refreshBtn.addActionListener(e -> loadLoginLogs());
btnPanel.add(refreshBtn);

// Home button
JButton homeBtn = new JButton("Home");
homeBtn.setBackground(new Color(49, 118, 198));
homeBtn.setForeground(Color.WHITE);
homeBtn.setPreferredSize(new java.awt.Dimension(100, 30));
homeBtn.setFont(new java.awt.Font("Tahoma", Font.BOLD, 12));
homeBtn.addActionListener(e -> {
    admindashboard dash = new admindashboard();
    dash.setVisible(true);
    this.dispose();
});
btnPanel.add(homeBtn);

jPanel2.add(btnPanel, BorderLayout.SOUTH);

// Load logs initially
loadLoginLogs();
    }
    
    private void loadLoginLogs() {
    logModel.setRowCount(0); // clear previous rows

    config con = new config(); // your DB connection class
    String sql = "SELECT username, login_time FROM login_logs ORDER BY login_time DESC";

    try (Connection conn = con.connectDB();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            String user = rs.getString("username");
            String time = rs.getString("login_time");
            logModel.addRow(new Object[]{user, time});
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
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
        jButton1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        lblID = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        lblcontact = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(49, 182, 230));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dashboard.setBackground(new java.awt.Color(120, 118, 240));
        dashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashboardMouseEntered(evt);
            }
        });
        dashboard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Dashboard");
        dashboard.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 13, 120, 24));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/dashboard-removebg-preview.png"))); // NOI18N
        dashboard.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 0, 50, 50));

        jPanel1.add(dashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 190, 50));

        employee.setBackground(new java.awt.Color(49, 118, 198));
        employee.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                employeeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                employeeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                employeeMouseExited(evt);
            }
        });
        employee.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Management");
        employee.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(58, 13, 110, 24));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/prof-removebg-preview.png"))); // NOI18N
        employee.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 5, -1, 40));

        jPanel1.add(employee, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 180, 50));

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
        assign.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, -1, 24));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/assign-removebg-preview.png"))); // NOI18N
        assign.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 5, 40, 40));

        jPanel1.add(assign, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 180, 50));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 200, 390));

        jPanel2.setBackground(new java.awt.Color(120, 118, 240));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setBackground(new java.awt.Color(49, 118, 198));
        jButton1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Home");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 345, 110, 30));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 160, 610, 390));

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

        jLabel2.setFont(new java.awt.Font("Bauhaus 93", 0, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(49, 46, 129));
        jLabel2.setText("Control Center");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, 690, 60));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Blue and White Simple Modern Blank Page Border A4 Landscape.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_dashboardMouseEntered

    private void employeeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_employeeMouseClicked
        emptbl emp = new emptbl();
        emp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_employeeMouseClicked

    private void employeeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_employeeMouseEntered
        employee.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_employeeMouseEntered

    private void employeeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_employeeMouseExited
        employee.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_employeeMouseExited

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

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
      admindashboard dash = new admindashboard();
      dash.setVisible(true);
      this.dispose();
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
            java.util.logging.Logger.getLogger(logs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(logs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(logs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(logs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    logs admin = new logs();
    admin.setVisible(true);
}
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel assign;
    private javax.swing.JPanel dashboard;
    private javax.swing.JPanel employee;
    private javax.swing.JButton jButton1;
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
    private javax.swing.JLabel lblID;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblcontact;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel reports;
    // End of variables declaration//GEN-END:variables
}
