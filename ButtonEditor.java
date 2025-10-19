/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package scholarship;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;



import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.AbstractCellEditor;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;


import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class ButtonEditor extends DefaultCellEditor {
    private JTable table;
    private String action;
    private JButton button;

    public ButtonEditor(JTable table, String action) {
        super(new JCheckBox());
        this.table = table;
        this.action = action;

        button = new JButton(action);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                int studentId = (int) table.getValueAt(row, 0); // column 0 is student ID

                // Approve or Decline action
                if (!action.equalsIgnoreCase("Delete")) {
                    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/scholarship_db", "root", "Bogart")) {
                        // Update status and set submission_datetime to NOW() (current date and time)
                        PreparedStatement pst = con.prepareStatement(
                            "UPDATE scholarship_applications SET status = ?, submission_datetime = NOW() WHERE student_id = ?"
                        );
                        pst.setString(1, action);
                        pst.setInt(2, studentId);
                        pst.executeUpdate();
                        
                        JOptionPane.showMessageDialog(null, "Student ID " + studentId + " " + action + ".");
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Error updating status.");
                    }
                }

                // Reload the table after action
                if (table.getParent() != null) {
                    Component parent = SwingUtilities.getWindowAncestor(table);
                    if (parent instanceof AdminDashboard) {
                        ((AdminDashboard) parent).loadApplicants("");  // reload table data
                    }
                }
            }
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
        boolean isSelected, int row, int column) {
        return button;
    }
}
