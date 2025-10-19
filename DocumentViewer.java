/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package scholarship;
import scholarship.DocumentViewer;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.sql.*;

public class DocumentViewer extends javax.swing.JFrame {
    private int studentId;

    
    
    public DocumentViewer(int studentId) {
        initComponents();
        this.studentId = studentId;
        setLocationRelativeTo(null);
        loadDocuments();
    }

    
    
    private void makeLabelOpenFile(JLabel label, String path) {
        if (path != null && !path.isEmpty()) {
            label.setText("<html><u>" + path + "</u></html>");
            label.setForeground(Color.BLUE);
            label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            label.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    try {
                        Desktop.getDesktop().open(new File(path));
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Cannot open file: " + path);
                    }
                }
            });
        } else {
            label.setText("Not submitted.");
        }
    }

    private void loadDocuments() {
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT birth_certificate, gpa_document, family_income_document, " +
                     "high_school_report_card, certificate_of_indigence, latest_income_tax " +
                     "FROM scholarship_applications WHERE student_id = ?")) {

            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                makeLabelOpenFile(jLabel1, rs.getString("birth_certificate"));
                makeLabelOpenFile(jLabel2, rs.getString("gpa_document"));
                makeLabelOpenFile(jLabel3, rs.getString("family_income_document"));
                makeLabelOpenFile(jLabel4, rs.getString("high_school_report_card"));
                makeLabelOpenFile(jLabel5, rs.getString("certificate_of_indigence"));
                makeLabelOpenFile(jLabel6, rs.getString("latest_income_tax"));
            } else {
                jLabel1.setText("No documents found.");
                jLabel2.setText("");
                jLabel3.setText("");
                jLabel4.setText("");
                jLabel5.setText("");
                jLabel6.setText("");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading documents: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new JLabel("Birth Certificate:");
        jLabel2 = new JLabel("GPA Document:");
        jLabel3 = new JLabel("Family Income:");
        jLabel4 = new JLabel("High School Report Card:");
        jLabel5 = new JLabel("Certificate of Indigence:");
        jLabel6 = new JLabel("Latest Income Tax:");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Submitted Documents");

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2)
                        .addComponent(jLabel3)
                        .addComponent(jLabel4)
                        .addComponent(jLabel5)
                        .addComponent(jLabel6))
                    .addContainerGap(400, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(20)
                .addComponent(jLabel1)
                .addGap(10)
                .addComponent(jLabel2)
                .addGap(10)
                .addComponent(jLabel3)
                .addGap(10)
                .addComponent(jLabel4)
                .addGap(10)
                .addComponent(jLabel5)
                .addGap(10)
                .addComponent(jLabel6)
                .addGap(20)
        );

        pack();
    }

    // Declare JLabel variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
}
