
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class SupplyManager {
    private final FileManager fileManager;
    private final DefaultTableModel tableModel;

    public SupplyManager(FileManager fileManager, DefaultTableModel tableModel) {
        this.fileManager = fileManager;
        this.tableModel = tableModel;
    }

    public void addSupply(Supply supply) {
        try {
            fileManager.saveToFile(supply);

            tableModel.addRow(supply.toArray());

            JOptionPane.showMessageDialog(null, "Data Added Successfully");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving data to file");
        }
    }

    
}
