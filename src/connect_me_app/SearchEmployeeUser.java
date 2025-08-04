package connect_me_app;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

// 🟢 Inherits from BaseFrame (Inheritance)
public class SearchEmployeeUser extends BaseFrame {

    
    List<DepartmentModel> departmentList = new ArrayList<>();
    List<DesignationModel> designationsList = new ArrayList<>();

    public SearchEmployeeUser(String userType) {
        super(userType); // 🟢 Inherit from BaseFrame
        initComponents();
        LoadDepartmentDropdownVale();
        LoadDesignationsDropdownVale();
        loadData();       // 🟢 Polymorphic call
        
        // Role-based UI control
        if (userType.equalsIgnoreCase("HR Assistant")) {
            jButtonDepartment2.setVisible(false);
            jButtonDesignation2.setVisible(false);
            jButtonHRUser2.setVisible(false);
            jButtonEmployee2.setVisible(false);
            jButtonSearch.setVisible(true);
            jLabel7.setVisible(false);
            jComboBoxDesignation.setVisible(false);
        } else if (userType.equalsIgnoreCase("HR Manager")) {
            jButtonDepartment2.setVisible(true);
            jButtonDesignation2.setVisible(true);
            jButtonHRUser2.setVisible(true);
            jButtonEmployee2.setVisible(true);
            jButtonSearch.setVisible(true);
        } else {
            jButtonDepartment2.setVisible(false);
            jButtonDesignation2.setVisible(false);
            jButtonHRUser2.setVisible(false);
            jButtonEmployee2.setVisible(false);
            jButtonSearch.setVisible(false);
        }
    }

    public void LoadDepartmentDropdownVale() {
        
        try {
            departmentList.clear(); // Clear list before adding again
            jComboBoxDepartment.removeAllItems(); // Remove all dropdown items

            Statement st = DbConn.getConnection().createStatement();
            ResultSet rs = st.executeQuery("SELECT id, name FROM departments");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");

                // Add department to local list
                // Add a department - Abstraction
                departmentList.add(new DepartmentModel(id, name));
                for (DepartmentModel dept : departmentList) {
                    System.out.println("Department ID: " + dept.getId() + ", Name: " + dept.getName());
                }
                
                // Add only the name to the combo box
                jComboBoxDepartment.addItem(name);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading departments: " + e.getMessage());
        }
    }
    
    public void LoadDesignationsDropdownVale() {
        try {
            designationsList.clear(); // Clear list before adding again
            jComboBoxDesignation.removeAllItems(); // Remove all dropdown items

            Statement st = DbConn.getConnection().createStatement();
            ResultSet rs = st.executeQuery("SELECT id, name FROM designations");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");

                // Add designations to local list
                // Add a designation - Abstraction
                designationsList.add(new DesignationModel( id, name));
                for (DesignationModel des : designationsList) {
                    System.out.println("Designation ID: " + des.getId() + ", Name: " + des.getName());
                }

                // Add only the name to the combo box
                jComboBoxDesignation.addItem(name);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading designations: " + e.getMessage());
        }
    }

      // 🟢 Polymorphism: This method overrides the abstract one from BaseFrame
    @Override
    protected void loadData(){

        try{
            DefaultTableModel dt = (DefaultTableModel)jTableEmpUser.getModel();          
            dt.setRowCount(0);        
            Statement s = DbConn.getConnection().createStatement();           
            ResultSet rs = s.executeQuery("SELECT * FROM employeeusers");

            while (rs.next()){
                Vector v = new Vector ();
                v.add(rs.getString(1));
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(4));
                v.add(rs.getString(5));
                v.add(rs.getString(6));
                // Get Department ID and find the name
                int deptId = rs.getInt(7);
                String deptName = getDepartmentNameById(deptId);
                v.add(deptName);

                // Get Designation ID and find the name
                int desigId = rs.getInt(8);
                String desigName = getDesignationNameById(desigId);
                v.add(desigName);
                v.add(rs.getString(8));//songs

                dt.addRow(v);          
            }            
        }
        catch(SQLException e){

        }
    }

    private String getDepartmentNameById(int id) {
        for (DepartmentModel d : departmentList) {
            if (d.getId() == id) {
                return d.getName();
            }
        }
        return "Unknown";
    }

    private String getDesignationNameById(int id) {
        for (DesignationModel d : designationsList) {
            if (d.getId() == id) {
                return d.getName();
            }
        }
        return "Unknown";
    }

    // 🟢 Navigation methods using inheritance
    private void openDepartment() {
        navigateTo(new Department(userType));
    }

    private void openEmployeeUser() {
        navigateTo(new EmployeeUser(userType));
    }

    private void openHRUser() {
        navigateTo(new HrUser(userType));
    }

    private void openSearchEmployee() {
        navigateTo(new SearchEmployeeUser(userType));
    }
    
    private void openLogOut() {
        navigateTo(new Login());
    }
    
    private void openDesignation() {
        navigateTo(new Designation(userType));
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTableEmpUser = new javax.swing.JTable();
        jTextFieldFirstName = new javax.swing.JTextField();
        jButtonSearch = new javax.swing.JButton();
        jButtonResetTable = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jButtonDepartment2 = new javax.swing.JButton();
        jButtonHRUser2 = new javax.swing.JButton();
        jButtonEmployee2 = new javax.swing.JButton();
        jButtonSearchEmployee2 = new javax.swing.JButton();
        jButtonDesignation2 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jComboBoxDesignation = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jComboBoxDepartment = new javax.swing.JComboBox<>();
        jButtonLogOut = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTableEmpUser.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Id", "First Name", "Last Name", "Address", "Contact Number", "Email", "Department", "Designation"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, true, true, true, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableEmpUser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableEmpUserMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTableEmpUser);

        jButtonSearch.setText("Search");
        jButtonSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSearchActionPerformed(evt);
            }
        });

        jButtonResetTable.setText("Reset Table");
        jButtonResetTable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonResetTableActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(102, 255, 255));

        jButtonDepartment2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonDepartment2.setText("Department");
        jButtonDepartment2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDepartment2ActionPerformed(evt);
            }
        });

        jButtonHRUser2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonHRUser2.setText("HR User");
        jButtonHRUser2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonHRUser2ActionPerformed(evt);
            }
        });

        jButtonEmployee2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonEmployee2.setText("Employee");
        jButtonEmployee2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEmployee2ActionPerformed(evt);
            }
        });

        jButtonSearchEmployee2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonSearchEmployee2.setText("Search Employee");
        jButtonSearchEmployee2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSearchEmployee2ActionPerformed(evt);
            }
        });

        jButtonDesignation2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonDesignation2.setText("Designation");
        jButtonDesignation2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDesignation2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButtonDepartment2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonHRUser2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonEmployee2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonSearchEmployee2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonDesignation2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jButtonDepartment2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButtonDesignation2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addComponent(jButtonHRUser2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonEmployee2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButtonSearchEmployee2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel3.setText("Search Employee ");

        jLabel1.setText("First Name");

        jLabel7.setText("Designation");

        jLabel4.setText("Department");

        jButtonLogOut.setText("LogOut");
        jButtonLogOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLogOutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(120, 120, 120)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButtonLogOut))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(200, 200, 200)
                                .addComponent(jButtonSearch)
                                .addGap(34, 34, 34)
                                .addComponent(jButtonResetTable)))
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 624, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(22, 22, 22)
                                .addComponent(jTextFieldFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jComboBoxDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jComboBoxDesignation, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButtonLogOut)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4)
                        .addComponent(jComboBoxDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7)
                        .addComponent(jComboBoxDesignation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextFieldFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel1)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonSearch)
                    .addComponent(jButtonResetTable))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTableEmpUserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableEmpUserMouseClicked
        
    }//GEN-LAST:event_jTableEmpUserMouseClicked

    private void jButtonSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSearchActionPerformed
        // TODO add your handling code here:
        try {
            Statement s = (Statement) DbConn.getConnection().createStatement();
            String name = jTextFieldFirstName.getText().trim(); // Get and trim ID
            String designation = "";
            String department = "";
            String sql = "";
            int departmentId = 0;
            int designationsId = 0;
            
            try {
                designation = jComboBoxDesignation.getSelectedItem().toString();
                department = jComboBoxDepartment.getSelectedItem().toString();
            } catch (Exception e) {
                // Handle if dropdowns are empty
                designation = "";
                department = "";
            }
            int selectedDepartmentIndex = jComboBoxDesignation.getSelectedIndex();
            int selectedDesignationIndex = jComboBoxDepartment.getSelectedIndex();
            
            if(selectedDepartmentIndex != -1 && selectedDesignationIndex!= -1 && name !=""  ){
                DepartmentModel selectedDept = departmentList.get(selectedDepartmentIndex);
                DesignationModel selecteddesc = designationsList.get(selectedDesignationIndex);
                
                departmentId = selectedDept.getId();
                designationsId = selecteddesc.getId();
                
                sql = "SELECT * FROM employeeusers WHERE DepartmentId = '" + departmentId +
                         "' AND DesignationId = '" + designationsId +
                         "' AND FirstName Like '%" + name + "%'";
                
            }else if(selectedDepartmentIndex != -1 && name !="" ){
                DepartmentModel selectedDept = departmentList.get(selectedDepartmentIndex);
                departmentId = selectedDept.getId();
                sql = "SELECT * FROM employeeusers WHERE DepartmentId = '" + departmentId +
                         "' AND FirstName Like '%" + name + "%'";
            }else{
                JOptionPane.showMessageDialog(null, "Please enter a All search Parameters.");
                return;
            }
            
            DefaultTableModel dt = (DefaultTableModel)jTableEmpUser.getModel();
            dt.setRowCount(0); // Clear table
            
            System.out.println("Query : " + sql );
             
            ResultSet rs = s.executeQuery(sql);
            boolean found = false;

            while (rs.next()) {
                Vector v = new Vector();
                v.add(rs.getString(1));
                v.add(rs.getString(2));
                v.add(rs.getString(3));
                v.add(rs.getString(4));
                v.add(rs.getString(5));
                v.add(rs.getString(6));

                // Get Department ID and find the name
                int deptId = rs.getInt(7);
                String deptName = getDepartmentNameById(deptId);
                v.add(deptName);
                // Get Designation ID and find the name
                int desigId = rs.getInt(8);

                String desigName = getDesignationNameById(desigId);
                v.add(desigName);
                v.add(rs.getString(8));//Designation

                dt.addRow(v);
                found = true;
            }

            if (!found) {
                JOptionPane.showMessageDialog(null, "User with ID " + name + " not found.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
    }//GEN-LAST:event_jButtonSearchActionPerformed

    private void jButtonResetTableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonResetTableActionPerformed
        // TODO add your handling code here:
        loadData();
    }//GEN-LAST:event_jButtonResetTableActionPerformed

    private void jButtonDepartment2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDepartment2ActionPerformed
        // TODO add your handling code here:
        openDepartment();
    }//GEN-LAST:event_jButtonDepartment2ActionPerformed

    private void jButtonHRUser2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonHRUser2ActionPerformed
        // TODO add your handling code here:
        openHRUser();
    }//GEN-LAST:event_jButtonHRUser2ActionPerformed

    private void jButtonEmployee2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEmployee2ActionPerformed
        // TODO add your handling code here:
        openEmployeeUser();
    }//GEN-LAST:event_jButtonEmployee2ActionPerformed

    private void jButtonDesignation2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDesignation2ActionPerformed
        // TODO add your handling code here:
        openDesignation();
    }//GEN-LAST:event_jButtonDesignation2ActionPerformed

    private void jButtonSearchEmployee2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSearchEmployee2ActionPerformed
        // TODO add your handling code here:
        openSearchEmployee();
    }//GEN-LAST:event_jButtonSearchEmployee2ActionPerformed

    private void jButtonLogOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonLogOutActionPerformed
        // TODO add your handling code here:
        openLogOut();
    }//GEN-LAST:event_jButtonLogOutActionPerformed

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
            //logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonDepartment2;
    private javax.swing.JButton jButtonDesignation2;
    private javax.swing.JButton jButtonEmployee2;
    private javax.swing.JButton jButtonHRUser2;
    private javax.swing.JButton jButtonLogOut;
    private javax.swing.JButton jButtonResetTable;
    private javax.swing.JButton jButtonSearch;
    private javax.swing.JButton jButtonSearchEmployee2;
    private javax.swing.JComboBox<String> jComboBoxDepartment;
    private javax.swing.JComboBox<String> jComboBoxDesignation;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableEmpUser;
    private javax.swing.JTextField jTextFieldFirstName;
    // End of variables declaration//GEN-END:variables
}
