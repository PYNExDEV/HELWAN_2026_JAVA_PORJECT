/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.mavenproject;

/**
 *
 * @author IT
 */
public class MainJFrame extends javax.swing.JFrame {
    private final MetroDatabase db = new MetroDatabase();
    private final PermissionChecker auth = new PermissionChecker(db);
    private final ScheduleRuleManager scheduleManager =
            new ScheduleRuleManager(db, auth);
    private final ReportManager reportManager =
            new ReportManager(db, auth);
    private final TicketRuleManager ticketManager =
            new TicketRuleManager(db, auth, 10.0, 2.0);

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainJFrame.class.getName());
    private void login() {
        String username = TxtUserNameLogin.getText();
        String password = new String(jPasswordField1.getPassword());

        for (User user : db.getUsers()) {
            if (user.login(username, password)) {
                db.setCurrentUser(user);
                if (user instanceof Admin) {
                    jButton3.setText("Open Admin Dashboard");
                } else if (user instanceof Staff) {
                    jButton3.setText("Open Staff Dashboard");
                }
                jTextField1.setText(user.getUsername());
                jTextField2.setText("" + user.getId());

                ((java.awt.CardLayout) getContentPane().getLayout())
                        .show(getContentPane(), "card3");
                return;
            }
        }

        javax.swing.JOptionPane.showMessageDialog(this, "Wrong username or password");
    }
    /**
     * Creates new form MainJFrame
     */
    public MainJFrame() {
        initComponents();
        db.loadData();
        setupStaffDashboard();
        btnLogin.addActionListener(e -> login());
        jTextField1.setEditable(false);
        jTextField2.setEditable(false);
        jTextField3.setText("");
        jPasswordField2.setText("");
        jButton4.setText("View trip report");

        jButton4.addActionListener(e -> {
            try {
                java.util.List<Trip> trips =
                        reportManager.getTripReport(null, null, null);

                if (trips.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "No trips found.");
                    return;
                }
                StringBuilder text = new StringBuilder();
                for (Trip trip : trips) {
                    text.append(trip.getTripId())
                            .append(" | ")
                            .append(trip.getDepartureTime())
                            .append(" -> ")
                            .append(trip.getArrivalTime())
                            .append("\n");
                }
                javax.swing.JOptionPane.showMessageDialog(this, text.toString());
            } catch (SecurityException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }

        );
        jButton5.setText("Ticket sales by journey");
        jButton5.addActionListener(e -> {
            try {
                java.util.Map<String, Integer> sales =
                        reportManager.getTicketSalesByJourney();
                if (sales.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "No ticket sales yet.");
                    return;
                }
                StringBuilder text = new StringBuilder();
                for (java.util.Map.Entry<String, Integer> entry : sales.entrySet()) {
                    text.append(entry.getKey())
                            .append(": ")
                            .append(entry.getValue())
                            .append("\n");
                }
                javax.swing.JOptionPane.showMessageDialog(this, text.toString());
            } catch (SecurityException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        jButton6.setText("Total revenue");
        jButton6.addActionListener(e -> {
            try {
                double revenue = reportManager.calculateRevenue(
                        java.time.LocalDateTime.MIN,
                        java.time.LocalDateTime.MAX
                );
                javax.swing.JOptionPane.showMessageDialog(
                        this, "Total revenue: " + revenue
                );
            } catch (SecurityException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        jButton7.setText("Create trip");
        jButton7.addActionListener(e -> createTrip());

        jButton8.setText("Add station");
        jButton8.addActionListener(e -> addStation());
        jButton9.setText("Add train");
        jButton9.addActionListener(e -> addTrain());
        jButton10.setText("Add line");
        jButton10.addActionListener(e -> addLine());
        jButton11.setText("View network data");
        jButton11.addActionListener(e -> showNetworkData());
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        TxtPasswordLogin = new javax.swing.JLabel();
        TxtUserNameLogin = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        btnLogin = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jPasswordField2 = new javax.swing.JPasswordField();
        jLabel8 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(650, 500));
        getContentPane().setLayout(new java.awt.CardLayout());

        jPanel1.setBackground(new java.awt.Color(255, 223, 140));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setPreferredSize(new java.awt.Dimension(650, 500));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("Cairo Metro System - Login");

        TxtPasswordLogin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TxtPasswordLogin.setText("Password");
        TxtPasswordLogin.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        TxtUserNameLogin.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TxtUserNameLogin.addActionListener(this::TxtUserNameLoginActionPerformed);

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("User Name");
        jLabel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jPasswordField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPasswordField1.addActionListener(this::jPasswordField1ActionPerformed);

        btnLogin.setBackground(new java.awt.Color(181, 186, 252));
        btnLogin.setText("Login");
        btnLogin.setAutoscrolls(true);
        btnLogin.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(145, 145, 145)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(121, 121, 121)
                        .addComponent(btnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(TxtPasswordLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPasswordField1))
                            .addComponent(TxtUserNameLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(174, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(137, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TxtUserNameLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(TxtPasswordLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(105, 105, 105))
        );

        getContentPane().add(jPanel1, "card2");

        jPanel2.setBackground(new java.awt.Color(255, 223, 140));

        jButton1.setText("Log out");
        jButton1.setToolTipText("");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setText("User dashboard");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel4.setText("Username:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel5.setText("User-ID:");

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jTextField1.setText("name");
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jTextField2.setText("ID");
        jTextField2.addActionListener(this::jTextField2ActionPerformed);

        jButton2.setText("Update user-data");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setText("Username:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel7.setText("Password:");

        jTextField3.setText("name");

        jPasswordField2.setText("Password");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel8.setText("Change user-data");

        jButton3.setText("Menu");
        jButton3.setToolTipText("");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 98, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addGap(162, 162, 162)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(167, 167, 167)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel6)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                    .addGap(78, 78, 78)
                                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(40, 40, 40))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel7)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jPasswordField2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel4)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addGap(33, 33, 33)
                                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(198, 198, 198)
                .addComponent(jLabel8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(jLabel2)))
                .addGap(38, 38, 38)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 96, Short.MAX_VALUE)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPasswordField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(58, 58, 58)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
        );

        getContentPane().add(jPanel2, "card3");

        jPanel3.setBackground(new java.awt.Color(255, 223, 140));

        jButton4.setText("jButton4");

        jButton5.setText("jButton4");

        jButton6.setText("jButton4");

        jButton7.setText("jButton4");

        jButton8.setText("jButton4");

        jButton9.setText("jButton4");

        jButton10.setText("jButton4");

        jButton11.setText("jButton4");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(161, 161, 161)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton4)
                        .addGap(103, 103, 103)
                        .addComponent(jButton8))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton5)
                            .addComponent(jButton6)
                            .addComponent(jButton7))
                        .addGap(103, 103, 103)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton9)
                            .addComponent(jButton10)
                            .addComponent(jButton11))))
                .addContainerGap(242, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton4)
                    .addComponent(jButton8))
                .addGap(92, 92, 92)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton9)
                        .addGap(92, 92, 92)
                        .addComponent(jButton10)
                        .addGap(92, 92, 92)
                        .addComponent(jButton11))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton5)
                        .addGap(92, 92, 92)
                        .addComponent(jButton6)
                        .addGap(92, 92, 92)
                        .addComponent(jButton7)))
                .addContainerGap(108, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel3, "card4");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 656, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 568, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel4, "card5");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TxtUserNameLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtUserNameLoginActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtUserNameLoginActionPerformed

    private void jPasswordField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jPasswordField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jPasswordField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        db.getCurrentUser().logout();
        db.setCurrentUser(null);
        ((java.awt.CardLayout) getContentPane().getLayout())
                .show(getContentPane(), "card2");
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        User current = db.getCurrentUser();

        if (current == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please log in first.");
            return;
        }

        String newUsername = jTextField3.getText().trim();
        String newPassword = new String(jPasswordField2.getPassword());

        if (newUsername.isEmpty() && newPassword.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Enter a new username or password.");
            return;
        }

        current.updateProfile("", newUsername, newPassword);
        jTextField1.setText(current.getUsername());
        db.saveData();

        jTextField3.setText("");
        jPasswordField2.setText("");
        javax.swing.JOptionPane.showMessageDialog(this, "Account updated.");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        User current = db.getCurrentUser();
        java.awt.CardLayout cards =
                (java.awt.CardLayout) getContentPane().getLayout();

        if (current instanceof Admin) {
            cards.show(getContentPane(), "card4");
        } else if (current instanceof Staff) {
            cards.show(getContentPane(), "card5");
        }

    }//GEN-LAST:event_jButton3ActionPerformed
    private void createTrip() {
        if (db.getTrains().isEmpty() || db.getLines().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "No train or line found.");
            return;
        }

        String depText = javax.swing.JOptionPane.showInputDialog(
                this, "Departure (example: 2026-12-17T10:00):");
        if (depText == null) return;

        String arrText = javax.swing.JOptionPane.showInputDialog(
                this, "Arrival (example: 2026-12-17T11:00):");
        if (arrText == null) return;

        try {
            java.time.LocalDateTime dep = java.time.LocalDateTime.parse(depText);
            java.time.LocalDateTime arr = java.time.LocalDateTime.parse(arrText);

            Trip trip = scheduleManager.createTrip(
                    db.getTrains().get(0), db.getLines().get(0), dep, arr);
            db.saveData();

            javax.swing.JOptionPane.showMessageDialog(
                    this, "Trip created: " + trip.getTripId());
        } catch (java.time.format.DateTimeParseException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Use the date/time format shown in the prompts.");
        } catch (SecurityException | IllegalArgumentException | IllegalStateException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
    private void addStation() {
        try {
            auth.requireAdmin();

            String id = javax.swing.JOptionPane.showInputDialog(this, "Station ID:");
            if (id == null) return;

            String name = javax.swing.JOptionPane.showInputDialog(this, "Station name:");
            if (name == null) return;

            String code = javax.swing.JOptionPane.showInputDialog(this, "Station code:");
            if (code == null) return;

            id = id.trim();
            name = name.trim();
            code = code.trim();

            if (id.isEmpty() || name.isEmpty() || code.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Fill in all three fields.");
                return;
            }

            for (Station station : db.getStations()) {
                if (station.getStationId().equals(id)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "That station ID already exists.");
                    return;
                }
            }

            db.getStations().add(new Station(id, name, code));
            db.saveData();
            javax.swing.JOptionPane.showMessageDialog(this, "Station added.");

        } catch (SecurityException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
    private void addTrain() {
        try {
            auth.requireAdmin();

            String id = javax.swing.JOptionPane.showInputDialog(this, "Train ID:");
            if (id == null) return;
            id = id.trim();

            String capacityText =
                    javax.swing.JOptionPane.showInputDialog(this, "Train capacity:");
            if (capacityText == null) return;

            int capacity;
            try {
                capacity = Integer.parseInt(capacityText.trim());
            } catch (NumberFormatException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, "Capacity must be a number.");
                return;
            }

            if (id.isEmpty() || capacity <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Enter an ID and a positive capacity.");
                return;
            }

            for (Train train : db.getTrains()) {
                if (train.getTrainId().equals(id)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "That train ID already exists.");
                    return;
                }
            }

            db.getTrains().add(new Train(id, capacity, ServiceStatus.SCHEDULED));
            db.saveData();
            javax.swing.JOptionPane.showMessageDialog(this, "Train added.");

        } catch (SecurityException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
    private void addLine() {
        try {
            auth.requireAdmin();

            String id = javax.swing.JOptionPane.showInputDialog(this, "Line ID:");
            if (id == null) return;

            String name = javax.swing.JOptionPane.showInputDialog(this, "Line name:");
            if (name == null) return;

            String stationText = javax.swing.JOptionPane.showInputDialog(
                    this, "Station IDs in route order, separated by commas (e.g. S1,S2):");
            if (stationText == null) return;

            id = id.trim();
            name = name.trim();
            String[] stationIds = stationText.split(",");

            if (id.isEmpty() || name.isEmpty() || stationIds.length < 2) {
                javax.swing.JOptionPane.showMessageDialog(
                        this, "Enter a line ID, name, and at least two station IDs.");
                return;
            }

            for (MetroLine existing : db.getLines()) {
                if (existing.getLineId().equals(id)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "That line ID already exists.");
                    return;
                }
            }

            java.util.ArrayList<Station> route = new java.util.ArrayList<>();
            for (String stationId : stationIds) {
                Station found = null;
                for (Station station : db.getStations()) {
                    if (station.getStationId().equals(stationId.trim())) {
                        found = station;
                        break;
                    }
                }

                if (found == null) {
                    javax.swing.JOptionPane.showMessageDialog(
                            this, "Station not found: " + stationId.trim());
                    return;
                }
                route.add(found);
            }

            MetroLine line = new MetroLine(id, name, route.get(0));
            for (int i = 1; i < route.size(); i++) {
                line.addStations(route.get(i));
            }

            db.getLines().add(line);
            db.saveData();
            javax.swing.JOptionPane.showMessageDialog(this, "Line added.");

        } catch (SecurityException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void showNetworkData() {
        try {
            auth.requireAdmin();

            StringBuilder text = new StringBuilder("Stations:\n");
            if (db.getStations().isEmpty()) {
                text.append("  None\n");
            } else {
                for (Station station : db.getStations()) {
                    text.append("  ").append(station.getStationId())
                            .append(" - ").append(station.getName())
                            .append(" (").append(station.getCode()).append(")\n");
                }
            }

            text.append("\nLines:\n");
            if (db.getLines().isEmpty()) {
                text.append("  None\n");
            } else {
                for (MetroLine line : db.getLines()) {
                    text.append("  ").append(line.getLineId())
                            .append(" - ").append(line.getName()).append("\n");
                }
            }

            text.append("\nTrains:\n");
            if (db.getTrains().isEmpty()) {
                text.append("  None\n");
            } else {
                for (Train train : db.getTrains()) {
                    text.append("  ").append(train.getTrainId())
                            .append(" | capacity: ").append(train.getCapacity())
                            .append(" | status: ").append(train.getServiceStatus())
                            .append("\n");
                }
            }

            javax.swing.JOptionPane.showMessageDialog(this, text.toString());
        } catch (SecurityException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void setupStaffDashboard() {
        jPanel4.removeAll();
        jPanel4.setBackground(new java.awt.Color(255, 223, 140));
        jPanel4.setBorder(javax.swing.BorderFactory.createEmptyBorder(60, 120, 60, 120));
        jPanel4.setLayout(new java.awt.BorderLayout(20, 30));

        javax.swing.JLabel title = new javax.swing.JLabel("Staff Ticket Desk",
                javax.swing.SwingConstants.CENTER);
        title.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 24));

        javax.swing.JPanel buttons = new javax.swing.JPanel(
                new java.awt.GridLayout(2, 2, 20, 20));
        buttons.setOpaque(false);
        javax.swing.JButton sellButton = new javax.swing.JButton("Sell ticket");
        javax.swing.JButton validateButton = new javax.swing.JButton("Validate ticket");
        javax.swing.JButton cancelButton = new javax.swing.JButton("Cancel ticket");
        javax.swing.JButton backButton = new javax.swing.JButton("Back to account");

        sellButton.addActionListener(e -> sellTicket());
        validateButton.addActionListener(e -> validateTicket());
        cancelButton.addActionListener(e -> cancelTicket());
        backButton.addActionListener(e ->
                ((java.awt.CardLayout) getContentPane().getLayout())
                        .show(getContentPane(), "card3"));

        buttons.add(sellButton);
        buttons.add(validateButton);
        buttons.add(cancelButton);
        buttons.add(backButton);
        jPanel4.add(title, java.awt.BorderLayout.NORTH);
        jPanel4.add(buttons, java.awt.BorderLayout.CENTER);
        jPanel4.revalidate();
        jPanel4.repaint();
    }

    private void sellTicket() {
        try {
            auth.requireStaff();

            String tripId = javax.swing.JOptionPane.showInputDialog(this, "Trip ID:");
            if (tripId == null) return;
            Trip selectedTrip = null;
            for (Trip trip : db.getTrips()) {
                if (trip.getTripId().equals(tripId.trim())) {
                    selectedTrip = trip;
                    break;
                }
            }
            if (selectedTrip == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Trip not found.");
                return;
            }

            String originId = javax.swing.JOptionPane.showInputDialog(this, "Origin station ID:");
            if (originId == null) return;
            String destinationId =
                    javax.swing.JOptionPane.showInputDialog(this, "Destination station ID:");
            if (destinationId == null) return;

            Station origin = findStation(originId.trim());
            Station destination = findStation(destinationId.trim());
            if (origin == null || destination == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Station not found.");
                return;
            }

            Ticket ticket = ticketManager.sellTicket(selectedTrip, origin, destination);
            db.saveData();
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Ticket " + ticket.getTicketId() + " sold. Fare: " + ticket.getFare());
        } catch (SecurityException | IllegalArgumentException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void validateTicket() {
        try {
            auth.requireStaff();
            String ticketId = javax.swing.JOptionPane.showInputDialog(this, "Ticket ID:");
            if (ticketId == null) return;

            Ticket ticket = findTicket(ticketId.trim());
            if (ticket == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Ticket not found.");
                return;
            }
            if (ticket.getStatus() != TicketStatus.ACTIVE) {
                javax.swing.JOptionPane.showMessageDialog(this, "Ticket is not active.");
                return;
            }

            ticketManager.validateTicket(ticketId.trim());
            db.saveData();
            javax.swing.JOptionPane.showMessageDialog(this, "Ticket validated.");
        } catch (SecurityException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void cancelTicket() {
        try {
            auth.requireStaff();
            String ticketId = javax.swing.JOptionPane.showInputDialog(this, "Ticket ID:");
            if (ticketId == null) return;

            Ticket ticket = findTicket(ticketId.trim());
            if (ticket == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Ticket not found.");
                return;
            }
            if (ticket.getStatus() != TicketStatus.ACTIVE) {
                javax.swing.JOptionPane.showMessageDialog(this, "Only active tickets can be cancelled.");
                return;
            }

            ticketManager.cancelTicket(ticketId.trim());
            db.saveData();
            javax.swing.JOptionPane.showMessageDialog(this, "Ticket cancelled.");
        } catch (SecurityException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private Station findStation(String stationId) {
        for (Station station : db.getStations()) {
            if (station.getStationId().equals(stationId)) return station;
        }
        return null;
    }

    private Ticket findTicket(String ticketId) {
        for (Ticket ticket : db.getTickets()) {
            if (ticket.getTicketId().equals(ticketId)) return ticket;
        }
        return null;
    }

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
        java.awt.EventQueue.invokeLater(() -> new MainJFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel TxtPasswordLogin;
    private javax.swing.JTextField TxtUserNameLogin;
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration//GEN-END:variables
}
