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
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import javax.swing.JOptionPane;

/**
 *
 * @author 63936
 */
public class profile extends javax.swing.JFrame {

     
int userId;
String userName;
String userStatus;
String userEmail;
String userContact;
String userPhoto;
String userAge;

    public profile() {
        initComponents();
      session sess = session.getInstance();
    userId = sess.getUserId();
    userName = sess.getUserName();
    userStatus = sess.getUserStatus();
    userEmail = sess.getUserEmail();
    userContact = sess.getUserContact(); 
    userAge = sess.getUserAge();
     userPhoto = sess.getUserPhoto(); 
     
    
    lblName.setText("Name:  " + userName);
    lblId.setText("ID: " + userId);
    lblEmail.setText("Email: " + userEmail);
    lblStatus.setText("Status: " + userStatus);
    lblcontact.setText("Contact: " + userContact);
    lblAge.setText("Age: " + userAge);
    if (!SessionGuard.checkAccess(this)) {
        return;
    }
    
     loadProfileImage(userPhoto);
     
    }
    

       public profile (int id, String name, String status,
                String email, String contact, String photoPath, String age) {
    initComponents();

    session sess = session.getInstance();
    userId = sess.getUserId();
    userName = sess.getUserName();
    userStatus = sess.getUserStatus();
    userEmail = sess.getUserEmail();
    userContact = sess.getUserContact(); 
    userAge = sess.getUserAge();
    userPhoto = sess.getUserPhoto(); // path from DB

    lblName.setText("Name:  " + userName);
    lblId.setText("ID: " + userId);
    lblEmail.setText("Email: " + userEmail);
    lblStatus.setText("Status: " + userStatus);
    lblcontact.setText("Contact: " + userContact);
    lblAge.setText("Age: " + userAge);

    if (!SessionGuard.checkAccess(this)) {
        return;
    }

    loadProfileImage(userPhoto); // always load from session
}
private void loadProfileImage(String photoPath) {
    ImageIcon icon = null;

    if (photoPath != null && !photoPath.isEmpty()) {
        File file = new File(photoPath);
        if (file.exists()) {
            icon = new ImageIcon(photoPath);
        }
    }

    if (icon == null) { 
        // fallback to default placeholder in resources
        java.net.URL imgURL = getClass().getResource("/image/profile-removebg-preview.png");
        if (imgURL != null) {
            icon = new ImageIcon(imgURL);
        } else {
            System.out.println("Default placeholder image not found!");
        }
    }

    lblPhoto.setIcon(icon);
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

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
        jPanel1 = new javax.swing.JPanel();
        lblEmail = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblId = new javax.swing.JLabel();
        lblcontact = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        lblAge = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblPhoto = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        employee.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 130, 30));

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

        prof.setBackground(new java.awt.Color(120, 118, 240));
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

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Profile");
        prof.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(66, 13, 70, 24));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/prof-removebg-preview.png"))); // NOI18N
        prof.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 60, 50));

        jPanel2.add(prof, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 190, 50));

        mytask.setBackground(new java.awt.Color(49, 118, 198));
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

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel15.setText("My Tasks");
        mytask.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 16, 90, 20));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/assign-removebg-preview.png"))); // NOI18N
        mytask.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jPanel2.add(mytask, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 180, 50));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 200, 440));

        jPanel1.setBackground(new java.awt.Color(120, 118, 240));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblEmail.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblEmail.setText("Email");
        jPanel1.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 40, -1, 30));

        lblName.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblName.setText("Name");
        jPanel1.add(lblName, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 70, -1, 30));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 640, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 640, 10));

        lblId.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblId.setText("ID");
        jPanel1.add(lblId, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 10, -1, -1));

        lblcontact.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblcontact.setText("Contact");
        jPanel1.add(lblcontact, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 150, -1, 40));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Edit profile");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 240, 110, -1));

        lblStatus.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblStatus.setText("Status");
        jPanel1.add(lblStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 100, -1, 30));

        lblAge.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblAge.setText("Age");
        jPanel1.add(lblAge, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 130, -1, -1));

        jPanel5.setBackground(new java.awt.Color(51, 51, 51));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblPhoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/profile-removebg-preview.png"))); // NOI18N
        lblPhoto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblPhotoMouseClicked(evt);
            }
        });
        jPanel5.add(lblPhoto, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 210, 180));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 250, 220));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 380, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 190, 380, 10));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 180, 670, 440));

        jPanel4.setBackground(new java.awt.Color(49, 182, 230));
        jPanel4.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/ppt2-removebg-preview.png"))); // NOI18N
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 210, 120));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 870, 140));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Blue and White Simple Modern Blank Page Border A4 Landscape.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 940, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseEntered
        dashboard.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_dashboardMouseEntered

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
        
    }//GEN-LAST:event_profMouseClicked

    private void profMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_profMouseEntered
       
    }//GEN-LAST:event_profMouseEntered

    private void profMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_profMouseExited
       
    }//GEN-LAST:event_profMouseExited

    private void dashboardMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseExited
        dashboard.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_dashboardMouseExited

    private void dashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardMouseClicked
        Employedashboard emp = new Employedashboard();
        emp.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_dashboardMouseClicked

    private void mytaskMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mytaskMouseClicked
       mytask my = new mytask(userId, userName, userStatus, userEmail, userContact);
       my.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_mytaskMouseClicked

    private void mytaskMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mytaskMouseEntered
        mytask.setBackground(new Color (120, 118, 240) );
    }//GEN-LAST:event_mytaskMouseEntered

    private void mytaskMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mytaskMouseExited
        mytask.setBackground(new Color (49, 118, 198));
    }//GEN-LAST:event_mytaskMouseExited

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
       updateprof prof = new updateprof();
       prof.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void lblPhotoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPhotoMouseClicked

    }//GEN-LAST:event_lblPhotoMouseClicked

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
            java.util.logging.Logger.getLogger(profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(profile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    profile admin = new profile();
    admin.setVisible(true);
}
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JLabel lblAge;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPhoto;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblcontact;
    private javax.swing.JPanel logout;
    private javax.swing.JPanel mytask;
    private javax.swing.JPanel prof;
    private javax.swing.JLabel profile;
    private javax.swing.JPanel reports;
    // End of variables declaration//GEN-END:variables
}
