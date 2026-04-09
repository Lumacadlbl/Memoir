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





public class mytask extends javax.swing.JFrame {

    int userId;
String userName;
String userStatus;
String userEmail;
String userContact;
String userPhoto;    
String userAge;

int selectedTaskId = -1;

private void updateTaskStatus(String status, String reason){
    try{
        config conf = new config();

        String sql = "UPDATE task_tbl SET status=?, decline_reason=?, seen_by_employee=1, response_date=CURRENT_TIMESTAMP WHERE task_id=?";
        java.sql.PreparedStatement pst = conf.getConnection().prepareStatement(sql);

        pst.setString(1, status);
        pst.setString(2, reason);
        pst.setInt(3, selectedTaskId);

        pst.executeUpdate();

    }catch(Exception e){
        javax.swing.JOptionPane.showMessageDialog(this, e.getMessage());
    }
}

public mytask(){
initComponents();
      session sess = session.getInstance();
    userId = sess.getUserId();
    userName = sess.getUserName();
    userStatus = sess.getUserStatus();
    userEmail = sess.getUserEmail();
    userContact = sess.getUserContact();
    userPhoto = sess.getUserPhoto();  // <--- now it's set
    userAge = sess.getUserAge();
    
    lblName.setText("Welcome! " + userName);

    if (!SessionGuard.checkAccess(this)) {
        return;
    }
     
}
    public mytask(int id, String name, String status, String email, String contact) {
        initComponents();
    


    userId = id;
    userName = name;
    userStatus = status;
    userEmail = email;
    userContact = contact;
  
    lblName.setText("Welcome! " + name);
    displayeEmp();
    
    
    }
    
    
    void displayeEmp(){
     int employeeId = session.getInstance().getUserId();
        config conf = new config();
       
       String seenSql = "UPDATE task_tbl SET seen_by_employee = 1 WHERE assigned_user = " + userId + " AND seen_by_employee = 0";
        conf.updateRecord(seenSql);
     String sql = "SELECT task_id, title, description, due_date, status, decline_reason " +
             "FROM task_tbl " +
             "WHERE assigned_user = " + userId + 
             " AND status IN ('Pending', 'Accepted')";
        conf.displayData(sql, task_tbl);

    }
    
    private void getSelectedTask(){
    int row = task_tbl.getSelectedRow();

    if(row == -1){
        javax.swing.JOptionPane.showMessageDialog(this, "Select a task first.");
        return;
    }

    selectedTaskId = Integer.parseInt(task_tbl.getValueAt(row, 0).toString());
}
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        lblName = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        task_tbl = new javax.swing.JTable();
        btnDecline = new javax.swing.JButton();
        btnAccept = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        dashboard = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        employee = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        logout = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        reports = new javax.swing.JPanel();
        profile = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        prof = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        mytask = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(49, 182, 230));
        jPanel4.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblName.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jPanel4.add(lblName, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 50, 540, 40));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/ppt2-removebg-preview.png"))); // NOI18N
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 210, 120));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 870, 140));

        jPanel3.setBackground(new java.awt.Color(120, 118, 240));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("My Tasks");
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 13, -1, -1));

        task_tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(task_tbl);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 629, 340));

        btnDecline.setBackground(new java.awt.Color(49, 118, 198));
        btnDecline.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnDecline.setForeground(new java.awt.Color(255, 255, 255));
        btnDecline.setText("Decline");
        btnDecline.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeclineActionPerformed(evt);
            }
        });
        jPanel3.add(btnDecline, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 400, 140, 30));

        btnAccept.setBackground(new java.awt.Color(49, 118, 198));
        btnAccept.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnAccept.setForeground(new java.awt.Color(255, 255, 255));
        btnAccept.setText("Accept");
        btnAccept.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAcceptActionPerformed(evt);
            }
        });
        jPanel3.add(btnAccept, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 400, 140, 30));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 180, 670, 440));

        jPanel2.setBackground(new java.awt.Color(49, 182, 230));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Dashboard");
        dashboard.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 90, 30));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/dashboard-removebg-preview.png"))); // NOI18N
        dashboard.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 0, 50, 50));

        jPanel2.add(dashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 180, 50));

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

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Create Report");
        employee.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 120, 30));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/createrep-removebg-preview.png"))); // NOI18N
        employee.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 5, -1, 40));

        jPanel2.add(employee, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 180, 50));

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

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Sign out");
        logout.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 60, 30));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/logut-removebg-preview.png"))); // NOI18N
        logout.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 5, -1, 40));

        jPanel2.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 180, 50));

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

        profile.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        profile.setText("Reports");
        reports.add(profile, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, -1, 30));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/reports-removebg-preview.png"))); // NOI18N
        reports.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 60, 50));

        jPanel2.add(reports, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, 180, 50));

        prof.setBackground(new java.awt.Color(49, 118, 198));
        prof.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                profMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                profMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                profMouseExited(evt);
            }
        });
        prof.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Profile");
        prof.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(66, 13, 47, 24));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/prof-removebg-preview.png"))); // NOI18N
        prof.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 60, 50));

        jPanel2.add(prof, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 180, 50));

        mytask.setBackground(new java.awt.Color(120, 118, 240));
        mytask.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mytaskMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                mytaskMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                mytaskMouseExited(evt);
            }
        });
        mytask.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("My Tasks");
        mytask.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 16, 120, 20));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/assign-removebg-preview.png"))); // NOI18N
        mytask.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel2.add(mytask, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 190, 50));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 200, 440));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Blue and White Simple Modern Blank Page Border A4 Landscape.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseClicked
        Employedashboard emp = new Employedashboard();
        emp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_dashboardMouseClicked

    private void dashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseEntered
        dashboard.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_dashboardMouseEntered

    private void dashboardMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseExited
        dashboard.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_dashboardMouseExited

    private void employeeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_employeeMouseClicked
 createreps create = new createreps(userId, userName, userStatus, userEmail, userContact);
      create.setVisible(true);
      this.dispose(); 
    }//GEN-LAST:event_employeeMouseClicked

    private void employeeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_employeeMouseEntered
 employee.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_employeeMouseEntered

    private void employeeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_employeeMouseExited
 employee.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_employeeMouseExited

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

    private void reportsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportsMouseClicked
        empreports rep = new empreports(userId, userName, userStatus, userEmail, userContact);
        rep.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_reportsMouseClicked

    private void reportsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportsMouseEntered
        reports.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_reportsMouseEntered

    private void reportsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportsMouseExited
        reports.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_reportsMouseExited

    private void profMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_profMouseClicked
        profile profi = new profile(userId, userName, userStatus, userEmail, userContact, userPhoto, userAge);
        profi.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_profMouseClicked

    private void profMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_profMouseEntered
        prof.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_profMouseEntered

    private void profMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_profMouseExited
        prof.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_profMouseExited

    private void mytaskMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mytaskMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_mytaskMouseClicked

    private void mytaskMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mytaskMouseEntered
       
    }//GEN-LAST:event_mytaskMouseEntered

    private void mytaskMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mytaskMouseExited
       
    }//GEN-LAST:event_mytaskMouseExited

    private void btnDeclineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeclineActionPerformed
        getSelectedTask();
if(selectedTaskId == -1) return;

String reason = javax.swing.JOptionPane.showInputDialog(this, "Enter reason for declining:");

if(reason == null || reason.trim().isEmpty()){
    javax.swing.JOptionPane.showMessageDialog(this, "Decline cancelled.");
    return;
}

updateTaskStatus("Declined", reason);
displayeEmp();
javax.swing.JOptionPane.showMessageDialog(this, "Task declined.");
    }//GEN-LAST:event_btnDeclineActionPerformed

    private void btnAcceptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAcceptActionPerformed
        getSelectedTask();
if(selectedTaskId == -1) return;

updateTaskStatus("Accepted", null);
displayeEmp();
javax.swing.JOptionPane.showMessageDialog(this, "Task accepted.");
    }//GEN-LAST:event_btnAcceptActionPerformed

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
            java.util.logging.Logger.getLogger(mytask.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(mytask.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(mytask.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(mytask.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    mytask admin = new mytask();
    admin.setVisible(true);
}
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAccept;
    private javax.swing.JButton btnDecline;
    private javax.swing.JPanel dashboard;
    private javax.swing.JPanel employee;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblName;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel mytask;
    private javax.swing.JPanel prof;
    private javax.swing.JLabel profile;
    private javax.swing.JPanel reports;
    private javax.swing.JTable task_tbl;
    // End of variables declaration//GEN-END:variables
}
