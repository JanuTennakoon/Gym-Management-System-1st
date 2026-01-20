/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gymmanagementsystem;


import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.text.SimpleDateFormat;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;




public class payment extends javax.swing.JFrame {

    /**
     * Creates new form payment
     */
    Connection con;
    DefaultTableModel model;
    
    Object tablerow [][];
    String tablecol[] = {"Member ID","Class Type","Class Amount","No. of Visits","Total Amount"};
    
    public payment() {
        initComponents();
        
         //in the constructor , we will call the setTable() so that when we run the JFrame, the setTable() will be executed
        setTable();
        
        jTable1.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent evt) {
            int row = jTable1.rowAtPoint(evt.getPoint());
            System.out.println("Mouse clicked at row: " + row); // Debug output
            
            if (row >= 0) {
                // Populate fields from the selected row
                memberID.setText(jTable1.getValueAt(row, 0).toString());
                classType.setText(jTable1.getValueAt(row, 1).toString());
                classAmount.setText(jTable1.getValueAt(row, 2).toString());
                visits.setText(jTable1.getValueAt(row, 3).toString());
                amount.setText(jTable1.getValueAt(row, 4).toString());
                
            }
        }
});
         jTable1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                int row = jTable1.rowAtPoint(evt.getPoint());
                System.out.println("Clicked row: " + row); // Debug output
            }
        });

    }
    
    //Create a setTable() to setup the Jtable
    public final void setTable(){
        //calling SELECT statement to retrieve all records in the database
        // and display them in the Jtable
       try {
            // Open the database connection
            con = Connections.getConnection(); // Assuming you have this method for DB connection

            // SQL query to retrieve all member records
            String sql = "SELECT * FROM memberpayment";
           // Execute the query and get the result set
           try (PreparedStatement preparedStatement = con.prepareStatement(sql); // Execute the query and get the result set
                   ResultSet resultSet = preparedStatement.executeQuery()) {
               
               // Create a list to hold all rows retrieved from the database
               ArrayList<Object[]> rowDataList = new ArrayList<>();
               
               // Process the result set and populate the rowDataList
               while (resultSet.next()) {
                   Object[] row = {
                       resultSet.getString("memberID"),
                       resultSet.getString("classType"),
                       resultSet.getString("classAmount"),
                       resultSet.getString("visits"),
                       resultSet.getString("amount"),
                       resultSet.getString("paymentDate")
                      
                   };
                   rowDataList.add(row);
               }
               
               // Convert the list to an array to be used in the table model
               tablerow = rowDataList.toArray(Object[][]::new);
               
               // Set the table model with the retrieved data
               model = new DefaultTableModel(tablerow, tablecol);
               jTable1.setModel(model);
               
           }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving data: " + ex.getMessage());
        } finally {
            try {
                if (con != null) {
                    con.close();  // Close the connection
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error closing the connection: " + ex.getMessage());
            }
        }
    }
    // Other methods like jButton1ActionPerformed for member insertion would go here

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    
     // Initialize UI components
       @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        mem = new javax.swing.JLabel();
        memberID = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton7 = new javax.swing.JButton();
        mem2 = new javax.swing.JLabel();
        mem3 = new javax.swing.JLabel();
        mem4 = new javax.swing.JLabel();
        mem5 = new javax.swing.JLabel();
        classType = new javax.swing.JTextField();
        classAmount = new javax.swing.JTextField();
        visits = new javax.swing.JTextField();
        amount = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("SriLankan", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Payment Bill");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(369, 369, 369)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        mem.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        mem.setText("Member ID ");

        memberID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                memberIDActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton1.setText("Submit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton3.setText("Reset");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton5.setText("Delete");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton4.setText("Back");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton6.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton6.setText("Log Out");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jTable1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Member ID", "Class Type", "Class Amount", "No.of Visits", "Total Amount", "paymentDate"
            }
        ));
        jTable1.setRowHeight(15);
        jScrollPane1.setViewportView(jTable1);

        jButton7.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton7.setText("Print Bill");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        mem2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        mem2.setText("Total Payment");

        mem3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        mem3.setText("No. of Visits");

        mem4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        mem4.setText("Class Amount");

        mem5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        mem5.setText("Class Type");

        classType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                classTypeActionPerformed(evt);
            }
        });

        classAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                classAmountActionPerformed(evt);
            }
        });

        visits.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                visitsActionPerformed(evt);
            }
        });

        amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                amountActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(mem, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mem4, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mem3, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mem2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mem5, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(56, 56, 56)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(memberID, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(classType, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(classAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(visits, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(amount, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton5)
                        .addGap(70, 70, 70)
                        .addComponent(jButton7)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton4, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jButton6)
                .addGap(14, 14, 14))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 427, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(memberID, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mem))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton3))
                        .addGap(37, 37, 37)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(mem5)
                            .addComponent(classType, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(mem4)
                            .addComponent(classAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(mem3)
                            .addComponent(visits, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(mem2)
                            .addComponent(amount, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(48, 48, 48)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton5)
                            .addComponent(jButton7))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton6)
                    .addComponent(jButton4))
                .addGap(71, 71, 71))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void memberIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_memberIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_memberIDActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            // submit button
            // Submit button action
            String id = memberID.getText();
            
            // Get class type and visit count from attendance table
            String classTypeValue = getClassType(id);
            int visitCount = getVisitCount(id);
            
            // Set class amount based on class type
            int classAmountValue = getClassAmountByType(classTypeValue);
            
            // Calculate total amount
            int totalAmount = classAmountValue * visitCount;
            
            // Set the fields
            classType.setText(classTypeValue);
            classAmount.setText(String.valueOf(classAmountValue));
            visits.setText(String.valueOf(visitCount));
            amount.setText(String.valueOf(totalAmount));
            
            // Insert data into memberpayment table
            insertPaymentRecord(id, classTypeValue, classAmountValue, visitCount, totalAmount);
        } catch (SQLException ex) {
            Logger.getLogger(payment.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private String getClassType(String memberID) throws SQLException {
        String classtype = "";
        try {
            con = Connections.getConnection();
            String sql = "SELECT classType FROM attendence WHERE memberID = ? LIMIT 1";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, memberID);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                classtype = rs.getString("classType");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching class type: " + ex.getMessage());
        } finally {
            con.close();
        }
        return classtype;
    }

    private int getVisitCount(String memberID) throws SQLException {
        int visitCount = 0;
        try {
            con = Connections.getConnection();
            String sql = "SELECT COUNT(*) AS visit_count FROM attendence WHERE memberID = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, memberID);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                visitCount = rs.getInt("visit_count");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching visit count: " + ex.getMessage());
        } finally {
            con.close();
        }
        return visitCount;
    }

    private int getClassAmountByType(String classType) {
        return switch (classType.toLowerCase()) {
            case "yoga" -> 250;
            case "fitness" -> 300;
            case "heavy exercise" -> 400;
            default -> 200;
        }; // Normal class
    }

    private void insertPaymentRecord(String memberID, String classType, int classAmount, int visits, int totalAmount) {
        try {
            con = Connections.getConnection();
            String sql = "INSERT INTO memberpayment (memberID, classType, classAmount, visits, amount) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, memberID);
            ps.setString(2, classType);
            ps.setInt(3, classAmount);
            ps.setInt(4, visits);
            ps.setInt(5, totalAmount);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Payment tracked successfully!");
            refreshTable();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error inserting payment record: " + ex.getMessage());
        } finally {
            try {
                con.close();
            } catch (SQLException ex) {
                Logger.getLogger(payment.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed
    private void refreshTable() {
    try {
        // Clear the existing table data
        DefaultTableModel tbmodel = (DefaultTableModel) jTable1.getModel();
        tbmodel.setRowCount(0);  // Clear the table content

        // 1. Open a connection to the database
        con = Connections.getConnection();
        
        // 2. SQL query to fetch all records from the members table
        String sql = "SELECT * FROM memberpayment";
        try (java.sql.Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            
            // 3. Loop through the result set and add rows to the table
            while (rs.next()) {
                String id = rs.getString("memberID");
                String nm = rs.getString("classType");
                String db = rs.getString("classAmount");
                String add = rs.getString("visits");
                String em = rs.getString("amount");
                String cn = rs.getString("paymentDate");
                
                
                // Add each row to the table model
                tbmodel.addRow(new Object[]{id, nm, db, add, em, cn});
            }
            // Close the result set and statement

        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error refreshing table: " + ex.getMessage());
    } finally {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error closing the connection: " + ex.getMessage());
        }
    }
}

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // Reset button to the form

        // Clear all text fields
        memberID.setText("");
        classType.setText("");
        classAmount.setText("");
        visits.setText("");
        amount.setText("");
        
        // Optionally, deselect any selected row in the table
        jTable1.clearSelection();

        // Optionally, you can set focus back to the first field
        memberID.requestFocus();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed

        // Delete button action

        int row = jTable1.getSelectedRow(); // Get selected row index
        if (row >= 0) {
            // Optional: Confirm before deleting
            int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this payment data?", "Delete Confirmation", JOptionPane.YES_NO_OPTION);

            if (confirmation == JOptionPane.YES_OPTION) {
                DefaultTableModel tbmodel = (DefaultTableModel) jTable1.getModel();

                // Get memberID from the selected row
                String id = tbmodel.getValueAt(row, 0).toString(); // Assuming memberID is in the first column

                try {
                    // Open a connection to the database
                    con = Connections.getConnection(); // Assuming you have a class for handling DB connection

                    // SQL query for deleting the selected member
                    String sql = "DELETE FROM memberpayment WHERE memberID = ?";

                    try ( // Prepare the SQL query
                        PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                        preparedStatement.setString(1, id);  // Set the member ID to be deleted
                        // Execute the query
                        int rowsDeleted = preparedStatement.executeUpdate();
                        // Check if deletion was successful
                        if (rowsDeleted > 0) {
                            JOptionPane.showMessageDialog(this, "Payment data deleted successfully!");

                            // Remove the row from the JTable
                            tbmodel.removeRow(row);
                        } else {
                            JOptionPane.showMessageDialog(this, "Failed to delete Payment.");
                        }
                        // Close the prepared statement
                    } // Set the member ID to be deleted
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                } finally {
                    try {
                        if (con != null) {
                            con.close();
                        }
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(this, "Error closing connection: " + ex.getMessage());
                    }
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please select a row to delete.");
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // back to AdminPage
        // Create an instance of AdminPage
        AdminPage adminPage = new AdminPage();

        // Optionally, dispose of the current frame to free resources
        this.dispose();

        // Make the AdminPage visible
        adminPage.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // log out
        System.exit(0);
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // print bill
        String id = memberID.getText().trim();
        String cl = classType.getText().trim();
        String ca = classAmount.getText().trim();
        String vts = visits.getText().trim();
        String amt = amount.getText().trim();

        // Check if any of the fields are empty
        if (id.isEmpty() || cl.isEmpty() || ca.isEmpty() || vts.isEmpty() || amt.isEmpty()) {
            // Show an error message dialog if any field is empty
            JOptionPane.showMessageDialog(this, "Please fill in all fields before printing the bill.", "Input Error", JOptionPane.ERROR_MESSAGE);
        } else {
            // Show the bill details in a message dialog
            String billMessage = "Bill for MemberID: " + id + "\n"
                    + "Class Type: " + cl + "\n"
                    + "Class Amount: " + ca + "\n"
                    + "Visits: " + vts + "\n"
                    + "Total Amount: " + amt;
            JOptionPane.showMessageDialog(this, billMessage);

            // Save the bill as a PDF
            saveBillAsPDF(id, billMessage);
        }

   
    }//GEN-LAST:event_jButton7ActionPerformed
    private void saveBillAsPDF(String memberID, String billContent) {
    // Get current timestamp to make the filename unique
    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    
    // Define the directory and dynamic filename (with timestamp)
    String dest = "C:\\Users\\User\\OneDrive\\Desktop\\GYM\\Bills\\" + memberID + "_bill_" + timestamp + ".pdf"; // Unique file name
    
    // Create a File object for the destination folder (to ensure it exists)
    File directory = new File("C:\\Users\\User\\OneDrive\\Desktop\\GYM\\Bills");
    if (!directory.exists()) {
        directory.mkdirs(); // Create the directory if it doesn't exist
    }
    
    Document document = new Document();  // Proper instantiation of Document
    try {
        // Initialize PdfWriter and Document
        PdfWriter.getInstance(document, new FileOutputStream(dest));
        document.open();
        document.add(new Paragraph(billContent));
        
        // Show a success message with the file location
        JOptionPane.showMessageDialog(this, "Bill saved as: " + dest);
    } catch (DocumentException | FileNotFoundException ex) {
        JOptionPane.showMessageDialog(this, "Error saving PDF: " + ex.getMessage());
    } finally {
        document.close(); // Ensure the document is closed
    }
}


    private void classTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_classTypeActionPerformed
        // class type
        
    String classtype = this.classType.getText(); // Get the class type from the text field
    int classamount;

    classamount = switch (classtype.toLowerCase()) {
            case "yoga" -> 250;
            case "fitness" -> 300;
            case "heavy exercise" -> 400;
            default -> 200;
        };
    this.classAmount.setText(String.valueOf(classamount));


    }//GEN-LAST:event_classTypeActionPerformed

    private void classAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_classAmountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_classAmountActionPerformed

    private void visitsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_visitsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_visitsActionPerformed

    private void amountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_amountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_amountActionPerformed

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
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(payment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new payment().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField amount;
    private javax.swing.JTextField classAmount;
    private javax.swing.JTextField classType;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel mem;
    private javax.swing.JLabel mem2;
    private javax.swing.JLabel mem3;
    private javax.swing.JLabel mem4;
    private javax.swing.JLabel mem5;
    private javax.swing.JTextField memberID;
    private javax.swing.JTextField visits;
    // End of variables declaration//GEN-END:variables
}
