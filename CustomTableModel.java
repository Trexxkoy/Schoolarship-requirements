/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package scholarship;

import javax.swing.table.DefaultTableModel;

public class CustomTableModel extends DefaultTableModel {
    public CustomTableModel() {
        super(new Object[][]{}, new String[]{"Student ID", "Name", "Submission Status", "Action", "Approved", "Decline"});
    }



    @Override
    public boolean isCellEditable(int row, int column) {
        // I-enable ang pag-click sa last two columns (Approve & Decline)
        return column == 4 || column == 5;
    }
}
