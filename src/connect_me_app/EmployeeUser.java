/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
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
public class EmployeeUser extends BaseFrame {
    
    List<DepartmentModel> departmentList = new ArrayList<>();
    List<DesignationModel> designationsList = new ArrayList<>();
    /**
     * Creates new form EmployeeUser
     */
    public EmployeeUser(String userType) {
        super(userType); // 🟢 Inherit from BaseFrame
        initComponents();
        LoadDepartmentDropdownVale();
        LoadDesignationsDropdownVale();
        loadData();       // 🟢 Polymorphic call
    }
    
    private void LoadDepartmentDropdownVale() {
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
    
    private void LoadDesignationsDropdownVale() {
        try {
            designationsList.clear(); // Clear list before adding again
            jComboBoxDesignation.removeAllItems(); // Remove all dropdown items

            Statement st = DbConn.getConnection().createStatement();
            ResultSet rs = st.executeQuery("SELECT id, name FROM designations");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");

                // Add designations to local list
                // Add a department - Abstraction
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
            JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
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

    private void ResetForm(){
        try {
        jTextFieldId.setText("");
        jTextFieldFirstName.setText("");
        jTextFieldLastName.setText("");
        jTextFieldAddress.setText("");
        jTextFieldContctNo.setText("");
        jTextFieldEmail.setText("");
        jComboBoxDepartment.setSelectedItem("");
        jComboBoxDepartment.setSelectedItem("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Reset Form Error: " + e.getMessage());
        }

    }
    
    // 🟢 Add EmployeeUser
    public void addEmployeeUser() {
        
        String firstName = jTextFieldFirstName.getText();
        String LastName = jTextFieldLastName.getText();
        String address =jTextFieldAddress.getText();
        String contactNumber = jTextFieldContctNo.getText();
        String email = jTextFieldEmail.getText();
        String designation = "";
        String department = "";
        
        try {
            designation = jComboBoxDepartment.getSelectedItem().toString();
            department = jComboBoxDepartment.getSelectedItem().toString();
        } catch (Exception e) {
            // Handle if dropdowns are empty
            designation = "";
            department = "";
        }
        
        int selectedDepartmentIndex = jComboBoxDepartment.getSelectedIndex();
        int selectedDesignationIndex = jComboBoxDepartment.getSelectedIndex();
        
        DepartmentModel selectedDept = departmentList.get(selectedDepartmentIndex);
        DesignationModel selecteddesc = designationsList.get(selectedDesignationIndex);

        int departmentId = selectedDept.getId();
        int designationsId = selecteddesc.getId();
            
        if (firstName.isEmpty() && LastName.isEmpty() && address.isEmpty() && contactNumber.isEmpty() && email.isEmpty() && selectedDepartmentIndex != -1 && selectedDesignationIndex!= -1 ) {
            JOptionPane.showMessageDialog(null, "Input fields cannot be empty.");
            return;
        }
        
        try{
            Statement s = (Statement) DbConn.getConnection().createStatement ();
            
            s.executeUpdate("INSERT INTO employeeusers"
                    + " (FirstName, LastName, Address, MobileNumber, Email, DepartmentId,DesignationId) "
                    + "VALUES ('" + firstName + "', '" + LastName + "', '" + address + "', '" + contactNumber + "','" + email + "', '" + departmentId + "', '" + designationsId + "')");

            JOptionPane.showMessageDialog(null, "Designation added successfully!");
            ResetForm();
            loadData();
        }catch (SQLException e){
            System.out.println(e);
        }
    }

    // 🟢 Update EmployeeUser
    public void updateEmployeeUser() {
        String id = jTextFieldId.getText();
        String firstName = jTextFieldFirstName.getText();
        String LastName = jTextFieldLastName.getText();
        String address =jTextFieldAddress.getText();
        String contactNumber = jTextFieldContctNo.getText();
        String email = jTextFieldEmail.getText();
        String designation = "";
        String department = "";
        
        try {
            designation = jComboBoxDepartment.getSelectedItem().toString();
            department = jComboBoxDepartment.getSelectedItem().toString();
        } catch (Exception e) {
            // Handle if dropdowns are empty
            designation = "";
            department = "";
        }
        
        int selectedDepartmentIndex = jComboBoxDepartment.getSelectedIndex();
        int selectedDesignationIndex = jComboBoxDepartment.getSelectedIndex();
        
        DepartmentModel selectedDept = departmentList.get(selectedDepartmentIndex);
        DesignationModel selecteddesc = designationsList.get(selectedDesignationIndex);

        int departmentId = selectedDept.getId();
        int designationsId = selecteddesc.getId();
            
        if (id.isEmpty() && firstName.isEmpty() && LastName.isEmpty() && address.isEmpty() && contactNumber.isEmpty() && email.isEmpty() && selectedDepartmentIndex != -1 && selectedDesignationIndex!= -1 ) {
            JOptionPane.showMessageDialog(null, "Input fields cannot be empty.");
            return;
        }
        try {
            Statement s = DbConn.getConnection().createStatement();
            String query = "UPDATE employeeusers SET FirstName = '" + firstName + 
                            "', LastName = '" + LastName + 
                            "', Address = '" + address + 
                            "', MobileNumber = '" + contactNumber + 
                            "', Email = '" + email + 
                            "', DepartmentId  = '" + departmentId + 
                            "', DesignationId  = '" + designationsId + 
                            "' WHERE id = " + id;
            s.executeUpdate(query);
            loadData();

            JOptionPane.showMessageDialog(null, "Employee User \"" + firstName + "\" updated successfully!");
        } catch (SQLException e) {
            System.out.println("SQL Error: " + e.getMessage());
        }
    }

    // 🟢 Delete EmployeeUser
    public void deleteEmployeeUser() {
        String Id = jTextFieldId.getText();

        try{
            Statement s = DbConn.getConnection().createStatement();
            s.executeUpdate("DELETE FROM employeeusers WHERE Id = '"+Id+"'");

            loadData();
            JOptionPane.showMessageDialog(null, "Employee user deleted successfully.");
        }catch (SQLException e){
            System.out.println(e);
        }
    }

    // 🟢 Search EmployeeUser
    public void searchEmployeeUser() {
        try {
            String id = jTextFieldSearch.getText().trim(); // Get and trim ID

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter a User ID to search.");
                return;
            }

            DefaultTableModel dt = (DefaultTableModel)jTableEmpUser.getModel();
            dt.setRowCount(0); // Clear table

            Statement s = DbConn.getConnection().createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM employeeusers WHERE id = '" + id + "'");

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
                JOptionPane.showMessageDialog(null, "User with ID " + id + " not found.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage());
        }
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

        jPanel1 = new javax.swing.JPanel();
        jButtonDepartment = new javax.swing.JButton();
        jButtonHRUser = new javax.swing.JButton();
        jButtonEmployee = new javax.swing.JButton();
        jButtonSearchEmployee = new javax.swing.JButton();
        jButtonDesignation = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jButtonReset = new javax.swing.JButton();
        jTextFieldContctNo = new javax.swing.JTextField();
        jButtonUpdate = new javax.swing.JButton();
        jComboBoxDepartment = new javax.swing.JComboBox<>();
        jTextFieldId = new javax.swing.JTextField();
        jTextFieldFirstName = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableEmpUser = new javax.swing.JTable();
        jButtonSave = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextFieldSearch = new javax.swing.JTextField();
        jButtonDelete = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jButtonResetTable = new javax.swing.JButton();
        jButtonSearch = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextFieldLastName = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jComboBoxDesignation = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jTextFieldAddress = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jTextFieldEmail = new javax.swing.JTextField();
        jButtonLogOut = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(102, 255, 255));

        jButtonDepartment.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonDepartment.setText("Department");
        jButtonDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDepartmentActionPerformed(evt);
            }
        });

        jButtonHRUser.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonHRUser.setText("HR User");
        jButtonHRUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonHRUserActionPerformed(evt);
            }
        });

        jButtonEmployee.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonEmployee.setText("Employee");
        jButtonEmployee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEmployeeActionPerformed(evt);
            }
        });

        jButtonSearchEmployee.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonSearchEmployee.setText("Search Employee");
        jButtonSearchEmployee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSearchEmployeeActionPerformed(evt);
            }
        });

        jButtonDesignation.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButtonDesignation.setText("Designation");
        jButtonDesignation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDesignationActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButtonDepartment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonHRUser, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonEmployee, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonSearchEmployee, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 181, Short.MAX_VALUE)
                    .addComponent(jButtonDesignation, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jButtonDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButtonDesignation, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addComponent(jButtonHRUser, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButtonEmployee, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButtonSearchEmployee, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(111, Short.MAX_VALUE))
        );

        jLabel5.setText("Contact Number");

        jButtonReset.setText("Reset");
        jButtonReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonResetActionPerformed(evt);
            }
        });

        jButtonUpdate.setText("Update");
        jButtonUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonUpdateActionPerformed(evt);
            }
        });

        jTextFieldId.setEditable(false);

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

        jButtonSave.setText("Save");
        jButtonSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSaveActionPerformed(evt);
            }
        });

        jLabel1.setText("First Name");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        jLabel3.setText("Manage Employee Users");

        jButtonDelete.setText("Delete");
        jButtonDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDeleteActionPerformed(evt);
            }
        });

        jLabel2.setText("Id");

        jButtonResetTable.setText("Reset Table");
        jButtonResetTable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonResetTableActionPerformed(evt);
            }
        });

        jButtonSearch.setText("Search");
        jButtonSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSearchActionPerformed(evt);
            }
        });

        jLabel4.setText("Department");

        jLabel6.setText("Last Name");

        jLabel7.setText("Designation");

        jLabel8.setText("Address");

        jLabel9.setText("Email");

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(47, 47, 47)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(84, 84, 84))
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addComponent(jLabel1)
                                                .addGap(63, 63, 63)))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jTextFieldFirstName, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                                            .addComponent(jTextFieldId, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(1, 1, 1)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 58, Short.MAX_VALUE))
                                        .addGap(62, 62, 62)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jTextFieldLastName, javax.swing.GroupLayout.DEFAULT_SIZE, 148, Short.MAX_VALUE)
                                            .addComponent(jTextFieldAddress))))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(43, 43, 43)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel4)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(28, 28, 28))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel5)
                                        .addGap(18, 18, 18)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBoxDepartment, 0, 206, Short.MAX_VALUE)
                                    .addComponent(jTextFieldContctNo)
                                    .addComponent(jComboBoxDesignation, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jTextFieldEmail)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane2)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(37, 37, 37)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(8, 8, 8)
                                        .addComponent(jButtonSearch))
                                    .addComponent(jButtonResetTable))
                                .addGap(15, 15, 15))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(35, 35, 35)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jButtonReset)
                                            .addComponent(jButtonUpdate)
                                            .addComponent(jButtonDelete)
                                            .addComponent(jButtonSave)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(7, 7, 7)
                                        .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap())))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(120, 120, 120)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 98, Short.MAX_VALUE)
                        .addComponent(jButtonLogOut)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButtonLogOut)
                        .addGap(64, 64, 64)
                        .addComponent(jButtonSave)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonUpdate)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonDelete)
                        .addGap(20, 20, 20)
                        .addComponent(jButtonReset))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextFieldId, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel9)
                                        .addComponent(jTextFieldEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel1)
                                    .addComponent(jTextFieldFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5)
                                    .addComponent(jTextFieldContctNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(jTextFieldLastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4)
                                    .addComponent(jComboBoxDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel8)
                                    .addComponent(jTextFieldAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel7)
                                .addComponent(jComboBoxDesignation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonResetTable)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDepartmentActionPerformed
        openDepartment();
    }//GEN-LAST:event_jButtonDepartmentActionPerformed

    private void jButtonHRUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonHRUserActionPerformed
        openHRUser();
    }//GEN-LAST:event_jButtonHRUserActionPerformed

    private void jButtonDesignationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDesignationActionPerformed
        openDesignation();
    }//GEN-LAST:event_jButtonDesignationActionPerformed

    private void jButtonResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonResetActionPerformed
        // TODO add your handling code here:
        ResetForm();
    }//GEN-LAST:event_jButtonResetActionPerformed

    private void jButtonUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateActionPerformed
        // Update
        updateEmployeeUser();
    }//GEN-LAST:event_jButtonUpdateActionPerformed

    private void jTableEmpUserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableEmpUserMouseClicked
        // TODO add your handling code here:
        // Mouse click
        int i = jTableEmpUser.getSelectedRow();
        if (i == -1) return;

        String id = jTableEmpUser.getValueAt(i, 0).toString();
        String firstName = jTableEmpUser.getValueAt(i, 1).toString();
        String lastName = jTableEmpUser.getValueAt(i, 2).toString();
        String address = jTableEmpUser.getValueAt(i, 3).toString();
        String mobileNumber = jTableEmpUser.getValueAt(i, 4).toString();
        String email = jTableEmpUser.getValueAt(i, 5).toString();               
        String departmentName = jTableEmpUser.getValueAt(i, 6).toString();
        String designationName = jTableEmpUser.getValueAt(i, 7).toString();

        jTextFieldId.setText(id);
        jTextFieldFirstName.setText(firstName);
        jTextFieldLastName.setText(lastName);
        jTextFieldAddress.setText(address);
        jTextFieldContctNo.setText(mobileNumber);
        jTextFieldEmail.setText(email);

        // Set Department ComboBox safely
        for (int j = 0; j < jComboBoxDepartment.getItemCount(); j++) {
            Object item = jComboBoxDepartment.getItemAt(j);
            if (item != null && item.toString().equals(departmentName)) {
                jComboBoxDepartment.setSelectedIndex(j);
                break;
            }
        }
         // Set Designation ComboBox safely
        for (int j = 0; j < jComboBoxDesignation.getItemCount(); j++) {
            Object item = jComboBoxDesignation.getItemAt(j);
            if (item != null && item.toString().equals(designationName)) {
                jComboBoxDesignation.setSelectedIndex(j);
                break;
            }
        }
    }//GEN-LAST:event_jTableEmpUserMouseClicked

    private void jButtonSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSaveActionPerformed
        // Add
        addEmployeeUser();
    }//GEN-LAST:event_jButtonSaveActionPerformed

    private void jButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDeleteActionPerformed
        // Delete
        deleteEmployeeUser();
    }//GEN-LAST:event_jButtonDeleteActionPerformed

    private void jButtonResetTableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonResetTableActionPerformed
        // Load Table Data
        loadData();
    }//GEN-LAST:event_jButtonResetTableActionPerformed

    private void jButtonSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSearchActionPerformed
        // Search
        searchEmployeeUser();
    }//GEN-LAST:event_jButtonSearchActionPerformed

    private void jButtonEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEmployeeActionPerformed
        openEmployeeUser();
    }//GEN-LAST:event_jButtonEmployeeActionPerformed

    private void jButtonSearchEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSearchEmployeeActionPerformed
        openSearchEmployee();
    }//GEN-LAST:event_jButtonSearchEmployeeActionPerformed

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

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonDelete;
    private javax.swing.JButton jButtonDepartment;
    private javax.swing.JButton jButtonDesignation;
    private javax.swing.JButton jButtonEmployee;
    private javax.swing.JButton jButtonHRUser;
    private javax.swing.JButton jButtonLogOut;
    private javax.swing.JButton jButtonReset;
    private javax.swing.JButton jButtonResetTable;
    private javax.swing.JButton jButtonSave;
    private javax.swing.JButton jButtonSearch;
    private javax.swing.JButton jButtonSearchEmployee;
    private javax.swing.JButton jButtonUpdate;
    private javax.swing.JComboBox<String> jComboBoxDepartment;
    private javax.swing.JComboBox<String> jComboBoxDesignation;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableEmpUser;
    private javax.swing.JTextField jTextFieldAddress;
    private javax.swing.JTextField jTextFieldContctNo;
    private javax.swing.JTextField jTextFieldEmail;
    private javax.swing.JTextField jTextFieldFirstName;
    private javax.swing.JTextField jTextFieldId;
    private javax.swing.JTextField jTextFieldLastName;
    private javax.swing.JTextField jTextFieldSearch;
    // End of variables declaration//GEN-END:variables
}
