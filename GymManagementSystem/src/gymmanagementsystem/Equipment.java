/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gymmanagementsystem;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class Equipment extends javax.swing.JFrame {

    /**
     * Creates new form Equipment
     */
    Connection con;
    DefaultTableModel model;
    
    Object tablerow [][];
    String tablecol[] = {"Equipment ID","Equipment Name","Condition","Type Used For","Location Used","Quantity","Purchased Date","Supplier ID","Lastly Serviced Date","Warranty Status","Note"};
    
    public Equipment() {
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
                eqID.setText(jTable1.getValueAt(row, 0).toString());
                eqName.setText(jTable1.getValueAt(row, 1).toString());
                condition.setText(jTable1.getValueAt(row, 2).toString());
                usedFor.setText(jTable1.getValueAt(row, 3).toString());
                locationUsed.setText(jTable1.getValueAt(row, 4).toString());
                quantity.setText(jTable1.getValueAt(row, 5).toString());
                purchaseDate.setText(jTable1.getValueAt(row, 6).toString());
                supplierID.setText(jTable1.getValueAt(row, 7).toString());
                lastlyServicedDate.setText(jTable1.getValueAt(row, 8).toString());
                warrantyStatus.setText(jTable1.getValueAt(row, 9).toString());
                Note.setText(jTable1.getValueAt(row, 10).toString());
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
            String sql = "SELECT * FROM equipment";
           // Execute the query and get the result set
           try (PreparedStatement preparedStatement = con.prepareStatement(sql); // Execute the query and get the result set
                   ResultSet resultSet = preparedStatement.executeQuery()) {
               
               // Create a list to hold all rows retrieved from the database
               ArrayList<Object[]> rowDataList = new ArrayList<>();
               
               // Process the result set and populate the rowDataList
               while (resultSet.next()) {
                   Object[] row = {
                       resultSet.getString("eqID"),
                       resultSet.getString("eqName"),
                       resultSet.getString("condition"),
                       resultSet.getString("usedFor"),
                       resultSet.getString("locationUsed"),
                       resultSet.getString("quantity"),
                       resultSet.getString("purchaseDate"),
                       resultSet.getString("supplierID"),
                       resultSet.getString("lastlyServicedDate"),
                       resultSet.getString("warrantyStatus"),
                       resultSet.getString("Note")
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
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        eqID = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        usedFor = new javax.swing.JTextArea();
        jScrollPane5 = new javax.swing.JScrollPane();
        eqName = new javax.swing.JTextArea();
        jScrollPane6 = new javax.swing.JScrollPane();
        condition = new javax.swing.JTextArea();
        jScrollPane7 = new javax.swing.JScrollPane();
        locationUsed = new javax.swing.JTextArea();
        jScrollPane8 = new javax.swing.JScrollPane();
        quantity = new javax.swing.JTextArea();
        jScrollPane9 = new javax.swing.JScrollPane();
        purchaseDate = new javax.swing.JTextArea();
        jScrollPane10 = new javax.swing.JScrollPane();
        supplierID = new javax.swing.JTextArea();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane11 = new javax.swing.JScrollPane();
        lastlyServicedDate = new javax.swing.JTextArea();
        jScrollPane13 = new javax.swing.JScrollPane();
        warrantyStatus = new javax.swing.JTextArea();
        jScrollPane1 = new javax.swing.JScrollPane();
        Note = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("SriLankan", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Equipment");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(487, 487, 487)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(487, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 74, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(5, 5, 5)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel3.setText("Lastly Serviced Date");

        jLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel4.setText("Location Used");

        jLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel5.setText("Supplier ID");

        jLabel6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel6.setText("Condition");

        jLabel7.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel7.setText("Type Used For");

        jLabel8.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel8.setText("Purchase Date");

        jLabel9.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel9.setText("Equipment ID");

        jLabel10.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel10.setText("Equipment Name ");

        eqID.setColumns(20);
        eqID.setRows(5);
        jScrollPane2.setViewportView(eqID);

        usedFor.setColumns(20);
        usedFor.setRows(5);
        jScrollPane4.setViewportView(usedFor);

        eqName.setColumns(20);
        eqName.setRows(5);
        jScrollPane5.setViewportView(eqName);

        condition.setColumns(20);
        condition.setRows(5);
        jScrollPane6.setViewportView(condition);

        locationUsed.setColumns(20);
        locationUsed.setRows(5);
        jScrollPane7.setViewportView(locationUsed);

        quantity.setColumns(20);
        quantity.setRows(5);
        jScrollPane8.setViewportView(quantity);

        purchaseDate.setColumns(20);
        purchaseDate.setRows(5);
        jScrollPane9.setViewportView(purchaseDate);

        supplierID.setColumns(20);
        supplierID.setRows(5);
        jScrollPane10.setViewportView(supplierID);

        jLabel11.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel11.setText("Quantity");

        jLabel12.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel12.setText("Warranty Status");

        jLabel13.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        jLabel13.setText("Note");

        lastlyServicedDate.setColumns(20);
        lastlyServicedDate.setRows(5);
        jScrollPane11.setViewportView(lastlyServicedDate);

        warrantyStatus.setColumns(20);
        warrantyStatus.setRows(5);
        jScrollPane13.setViewportView(warrantyStatus);

        Note.setColumns(20);
        Note.setRows(5);
        jScrollPane1.setViewportView(Note);

        jButton1.setBackground(new java.awt.Color(204, 204, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(102, 0, 0));
        jButton1.setText("Submit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(204, 204, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(102, 0, 0));
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(204, 204, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(102, 0, 0));
        jButton3.setText("Reset");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(204, 204, 255));
        jButton5.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(102, 0, 0));
        jButton5.setText("Delete");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(204, 204, 255));
        jButton4.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(102, 0, 0));
        jButton4.setText("Back");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(204, 204, 255));
        jButton6.setFont(new java.awt.Font("Segoe UI Historic", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(102, 0, 0));
        jButton6.setText("Log Out");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Equi. ID", "Equi. Name", "Condition", "Type", "Location Used", "Quantity", "Purchased Date", "Supplier ID", "Lastly Serviced Date", "Warranty Status", "Note"
            }
        ));
        jScrollPane3.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(89, 89, 89)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 942, Short.MAX_VALUE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(65, 65, 65)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1)
                .addGap(18, 18, 18)
                .addComponent(jButton2)
                .addGap(18, 18, 18)
                .addComponent(jButton3)
                .addGap(18, 18, 18)
                .addComponent(jButton5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton4)
                .addGap(61, 61, 61)
                .addComponent(jButton6)
                .addGap(45, 45, 45))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(34, 34, 34)
                                .addComponent(jLabel9)
                                .addGap(24, 24, 24)
                                .addComponent(jLabel10)
                                .addGap(24, 24, 24))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(24, 24, 24)
                                .addComponent(jLabel12)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel13)))
                        .addGap(39, 39, 39))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3)
                    .addComponent(jButton5)
                    .addComponent(jButton6)
                    .addComponent(jButton4))
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // submit button
        // Submit button action
        String id = eqID.getText();  // Auto-generated ID
        String nm = eqName.getText();
        String cn = condition.getText();
        String uf = usedFor.getText();
        String lu = locationUsed.getText();
        String q = quantity.getText();
        String pd = purchaseDate.getText();
        String si = supplierID.getText();
        String sd = lastlyServicedDate.getText();
        String ws = warrantyStatus.getText();
        String nt = Note.getText();

        try {
            // 1. Open a connection to the database
            con = Connections.getConnection(); // Assuming you have a class for handling DB connection

            // 2. SQL query for inserting the form data into the 'members' table
            String sql = "INSERT INTO equipment (eqId, eqName, `condition`, usedFor, locationUsed, quantity, purchaseDate, supplierID, lastlyServicedDate, warrantyStatus, Note) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try ( // 3. Prepare the SQL query and set the values
                PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                preparedStatement.setString(1, id);      
                preparedStatement.setString(2, nm);     
                preparedStatement.setString(3, cn);     
                preparedStatement.setString(4, uf);     
                preparedStatement.setString(5, lu);     
                preparedStatement.setString(6, q);      
                preparedStatement.setString(7, pd); 
                preparedStatement.setString(8, si);
                preparedStatement.setString(9, sd);
                preparedStatement.setString(10, ws);
                preparedStatement.setString(11, nt);
                
                // 4. Execute the update to insert the data
                int rowsInserted = preparedStatement.executeUpdate();
                // 5. Check if insertion was successful
                if (rowsInserted > 0) {
                    JOptionPane.showMessageDialog(this, "Equipment registered successfully!");
                    // 6. Refresh JTable after successful insertion
                    refreshTable(); // Call the refresh method to reload data
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to register Equipment.");
                }
                // Close the prepared statement
            } // Set MemberID

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        } finally {
            try {
                // 6. Close the connection
                if (con != null) {
                    con.close();
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error closing the connection: " + ex.getMessage());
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
        String sql = "SELECT * FROM equipment";
        try (java.sql.Statement stmt = con.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            
            // 3. Loop through the result set and add rows to the table
            while (rs.next()) {
                String id = rs.getString("eqId");
                String nm = rs.getString("eqName");
                String cn = rs.getString("condition");
                String uf = rs.getString("usedFor");
                String lu = rs.getString("locationUsed");
                String q = rs.getString("quantity");
                String pd = rs.getString("purchaseDate");
                String si = rs.getString("supplierID");
                String sd = rs.getString("lastlyServicedDate");
                String ws = rs.getString("warrantyStatus");
                String nt = rs.getString("Note");
                
                // Add each row to the table model
                tbmodel.addRow(new Object[]{id, nm, cn, uf, lu, q, pd, si, sd, ws, nt});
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
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // update button
        int i = jTable1.getSelectedRow();
        System.out.println("Update button clicked. Selected row: " + i);
        DefaultTableModel tbmodel = (DefaultTableModel) jTable1.getModel();
        jTable1.setFocusable(true);
        jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        if (i <0) {
            JOptionPane.showMessageDialog(null, "Please select a row to update.");
            return;
        }

        if (i >= 0) {
            // Validate inputs before updating
            if (eqID.getText().isEmpty() || eqName.getText().isEmpty() || condition.getText().isEmpty() ||
                usedFor.getText().isEmpty() || locationUsed.getText().isEmpty() || quantity.getText().isEmpty() || 
                purchaseDate.getText().isEmpty() || supplierID.getText().isEmpty() || lastlyServicedDate.getText().isEmpty() || 
                warrantyStatus.getText().isEmpty() || Note.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be filled out.");
                return;
            }

            // Update values in the table
            tbmodel.setValueAt(eqID.getText(), i, 0); // Update member ID if needed
            tbmodel.setValueAt(eqName.getText(), i, 1);
            tbmodel.setValueAt(condition.getText(), i, 2);
            tbmodel.setValueAt(usedFor.getText(), i, 3);
            tbmodel.setValueAt(locationUsed.getText(), i, 4);
            tbmodel.setValueAt(quantity.getText(), i, 5);
            tbmodel.setValueAt(purchaseDate.getText(), i, 6);
            tbmodel.setValueAt(supplierID.getText(), i, 7);
            tbmodel.setValueAt(lastlyServicedDate.getText(), i, 8);
            tbmodel.setValueAt(warrantyStatus.getText(), i, 9);
            tbmodel.setValueAt(Note.getText(), i, 10);


            // Database update logic
            con = null;
            try {
                // Open a connection to the database
                con = Connections.getConnection(); // Assuming you have a class for handling DB connection

                String sqlUpdate = "UPDATE equipment SET eqID=?, eqName=?, `condition`=?, usedFor=?, locationUsed=?, quantity=?, purchaseDate=?, supplierID=?, lastlyServicedDate=?, warrantyStatus=?,Note=? WHERE eqID=?";
                try (PreparedStatement updateStatement = con.prepareStatement(sqlUpdate)) {
                    updateStatement.setString(1, eqID.getText());
                    updateStatement.setString(2, eqName.getText());
                    updateStatement.setString(3, condition.getText());
                    updateStatement.setString(4, usedFor.getText());
                    updateStatement.setString(5, locationUsed.getText());
                    updateStatement.setString(6, quantity.getText());
                    updateStatement.setString(7, purchaseDate.getText());
                    updateStatement.setString(8, supplierID.getText());
                    updateStatement.setString(9, lastlyServicedDate.getText());
                    updateStatement.setString(10, warrantyStatus.getText());
                    updateStatement.setString(11, Note.getText());
                    updateStatement.setString(12, eqID.getText()); // Ensure this matches the member ID in the selected row
                    int rowsUpdated = updateStatement.executeUpdate();
                    if (rowsUpdated > 0) {
                        JOptionPane.showMessageDialog(this, "Equipment updated successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to update Equipment.");
                    }
                    // Close the prepared statement
                }

            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            } finally {
                try {
                    // Close the connection
                    if (con != null) {
                        con.close();
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "Error closing the connection: " + ex.getMessage());
                }
            }

            JOptionPane.showMessageDialog(null, "Data updated successfully.");
        } else {
            JOptionPane.showMessageDialog(null, "Error in Updating Data. No row selected.");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // Reset button to the form

        // Clear all text fields
        eqID.setText("");
        eqName.setText("");
        condition.setText("");
        usedFor.setText("");
        locationUsed.setText("");
        quantity.setText("");
        purchaseDate.setText("");
        supplierID.setText("");
        lastlyServicedDate.setText("");
        warrantyStatus.setText("");
        Note.setText("");

        // Optionally, deselect any selected row in the table
        jTable1.clearSelection();

        // Optionally, you can set focus back to the first field
        eqID.requestFocus();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed

        // Delete button action

        int row = jTable1.getSelectedRow(); // Get selected row index
        if (row >= 0) {
            // Optional: Confirm before deleting
            int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this Equipment Detail?", "Delete Confirmation", JOptionPane.YES_NO_OPTION);

            if (confirmation == JOptionPane.YES_OPTION) {
                DefaultTableModel tbmodel = (DefaultTableModel) jTable1.getModel();

                // Get memberID from the selected row
                String id = tbmodel.getValueAt(row, 0).toString(); // Assuming memberID is in the first column

                try {
                    // Open a connection to the database
                    con = Connections.getConnection(); // Assuming you have a class for handling DB connection

                    // SQL query for deleting the selected member
                    String sql = "DELETE FROM equipment WHERE eqID = ?";

                    try ( // Prepare the SQL query
                        PreparedStatement preparedStatement = con.prepareStatement(sql)) {
                        preparedStatement.setString(1, id);  // Set the member ID to be deleted
                        // Execute the query
                        int rowsDeleted = preparedStatement.executeUpdate();
                        // Check if deletion was successful
                        if (rowsDeleted > 0) {
                            JOptionPane.showMessageDialog(this, "Equipment deleted successfully!");

                            // Remove the row from the JTable
                            tbmodel.removeRow(row);
                        } else {
                            JOptionPane.showMessageDialog(this, "Failed to delete Equipment Details.");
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
            java.util.logging.Logger.getLogger(Equipment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Equipment().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea Note;
    private javax.swing.JTextArea condition;
    private javax.swing.JTextArea eqID;
    private javax.swing.JTextArea eqName;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea lastlyServicedDate;
    private javax.swing.JTextArea locationUsed;
    private javax.swing.JTextArea purchaseDate;
    private javax.swing.JTextArea quantity;
    private javax.swing.JTextArea supplierID;
    private javax.swing.JTextArea usedFor;
    private javax.swing.JTextArea warrantyStatus;
    // End of variables declaration//GEN-END:variables
}
