package GUI;

import Entity.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;
import javax.swing.*;
import maneger.PharmacyInventory;

public class PharmacyManagementGUI extends JFrame implements ActionListener {

    private JPanel panel;

    private JLabel lbName, lbPrice, lbQuantity, lbExpiry, lbType, lbId, lbVolume, lbStripSize, lbTitle;
    private JTextField tfName, tfPrice, tfQuantity, tfExpiry, tfType, tfId, tfVolume, tfStripSize;
    private JButton btnAdd, btnUpdate, btnRemove, btnRemoveAll, btnLoad, btnSave;
    private JTextArea output;

    private PharmacyInventory inventory;


  

    private Font labelFont = new Font("Arial", Font.BOLD, 16);
    private Font btnFont = new Font("Arial", Font.BOLD, 16);
    private Font titleFont = new Font("Arial", Font.BOLD, 22);
    

    public PharmacyManagementGUI() {

        super("Pharmacy Management System");
        this.setSize(900, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        inventory = new PharmacyInventory();

       
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 250));
        this.setContentPane(panel);

        lbTitle = new JLabel("Pharmacy Management ");
        lbTitle.setBounds(200, 10, 500, 30);
        lbTitle.setFont(titleFont);
        lbTitle.setForeground(Color.BLACK);
        panel.add(lbTitle);    
             




        lbId = new JLabel("ID:");
        lbId.setBounds(20, 60, 120, 25);
        lbId.setFont(labelFont);
        lbId.setForeground(Color.BLACK);
        panel.add(lbId);

        tfId = new JTextField();
        tfId.setBounds(150, 60, 150, 25);
        panel.add(tfId);

        lbName = new JLabel("Name:");
        lbName.setBounds(20, 100, 120, 25);
        lbName.setFont(labelFont);
        lbName.setForeground(Color.BLACK);
        panel.add(lbName);

        tfName = new JTextField();
        tfName.setBounds(150, 100, 150, 25);
        panel.add(tfName);

        lbPrice = new JLabel("Price:");
        lbPrice.setBounds(20, 140, 120, 25);
        lbPrice.setFont(labelFont);
        lbPrice.setForeground(Color.BLACK);
        panel.add(lbPrice);

        tfPrice = new JTextField();
        tfPrice.setBounds(150, 140, 150, 25);
        panel.add(tfPrice);

        lbQuantity = new JLabel("Quantity:");
        lbQuantity.setBounds(20, 180, 120, 25);
        lbQuantity.setFont(labelFont);
        lbQuantity.setForeground(Color.BLACK);
        panel.add(lbQuantity);

        tfQuantity = new JTextField();
        tfQuantity.setBounds(150, 180, 150, 25);
        panel.add(tfQuantity);

        lbExpiry = new JLabel("Expiry:");
        lbExpiry.setBounds(20, 220, 120, 25);
        lbExpiry.setFont(labelFont);
        lbExpiry.setForeground(Color.BLACK);
        panel.add(lbExpiry);

        tfExpiry = new JTextField();
        tfExpiry.setBounds(150, 220, 150, 25);
        panel.add(tfExpiry);

        lbType = new JLabel("Type:");
        lbType.setBounds(20, 260, 120, 25);
        lbType.setFont(labelFont);
        lbType.setForeground(Color.BLACK);
        panel.add(lbType);

        tfType = new JTextField();
        tfType.setBounds(150, 260, 150, 25);
        panel.add(tfType);

        lbVolume = new JLabel("Volume :");
        lbVolume.setBounds(20, 300, 120, 25);
        lbVolume.setFont(labelFont);
        lbVolume.setForeground(Color.BLACK);
        panel.add(lbVolume);

        tfVolume = new JTextField();
        tfVolume.setBounds(150, 300, 150, 25);
        panel.add(tfVolume);

        lbStripSize = new JLabel("Strip Size:");
        lbStripSize.setBounds(20, 340, 120, 25);
        lbStripSize.setFont(labelFont);
        lbStripSize.setForeground(Color.BLACK);
        panel.add(lbStripSize);

        tfStripSize = new JTextField();
        tfStripSize.setBounds(150, 340, 150, 25);
        panel.add(tfStripSize);  

        btnAdd = new JButton("Add");
        btnAdd.setBounds(500, 80, 150, 40);
        btnAdd.setBackground(new Color(46, 204, 113)); 
        btnAdd.setForeground(Color.BLACK);
        btnAdd.setOpaque(true);
        btnAdd.setBorderPainted(false);
        btnAdd.addActionListener(this);
        panel.add(btnAdd);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(500, 140, 150, 40);
        btnUpdate.setBackground(new Color(52, 152, 219)); 
        btnUpdate.setForeground(Color.BLACK);
        btnUpdate.setOpaque(true);
        btnUpdate.setBorderPainted(false);
        btnUpdate.addActionListener(this);
        panel.add(btnUpdate);

        btnRemove = new JButton("Remove");
        btnRemove.setBounds(500, 200, 150, 40);
        btnRemove.setBackground(new Color(231, 76, 60)); 
        btnRemove.setForeground(Color.BLACK);
        btnRemove.setOpaque(true);
        btnRemove.setBorderPainted(false);
        btnRemove.addActionListener(this);
        panel.add(btnRemove);

        btnRemoveAll = new JButton("Remove All");
        btnRemoveAll.setBounds(700, 80, 150, 40);
        btnRemoveAll.setBackground(new Color(46, 204, 113)); 
        btnRemoveAll.setForeground(Color.BLACK);
        btnRemoveAll.setOpaque(true);
        btnRemoveAll.setBorderPainted(false);
        btnRemoveAll.addActionListener(this);
        panel.add(btnRemoveAll);

        btnLoad = new JButton("Load File");
        btnLoad.setBounds(700, 200, 150, 40);
        btnLoad.setBackground(new Color(241, 196, 15)); 
        btnLoad.setForeground(Color.BLACK);
        btnLoad.setOpaque(true);
        btnLoad.setBorderPainted(false);
        btnLoad.addActionListener(this);
        panel.add(btnLoad);

        btnSave = new JButton("Save File");
        btnSave.setBounds(700, 140, 150, 40);
        btnSave.setBackground(new Color(26, 188, 156)); 
        btnSave.setForeground(Color.BLACK);
        btnSave.setOpaque(true);
        btnSave.setBorderPainted(false);
        btnSave.addActionListener(this);
        panel.add(btnSave);

        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Arial", Font.BOLD, 14));
        output.setBackground(new Color(230, 240, 250));
        output.setForeground(Color.BLACK);

        JScrollPane scroll = new JScrollPane(output);
        scroll.setBounds(20, 400, 840, 230);
        panel.add(scroll);

        this.setVisible(true);
    }

   
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd){
             addMedicine();
            }
        else if (e.getSource() == btnUpdate) {
            updateMedicine();
        }
        else if (e.getSource() == btnRemove) {
            removeMedicine();
        }
        else if (e.getSource() == btnRemoveAll) {
             removeAllMedicines(); 
            }
        else if (e.getSource() == btnLoad) {
            loadFromFile();
        }
        else if (e.getSource() == btnSave) {
            saveToFile();
        }
    }

   
    public void addMedicine() {

    String id = tfId.getText();
    String name = tfName.getText();
    String type = tfType.getText();
    String expiry = tfExpiry.getText();

    double price = Double.parseDouble(tfPrice.getText());
    double quantity = Double.parseDouble(tfQuantity.getText());

    Medicine med = null;

    if (type.equals("Syrup")) {

        double volume = Double.parseDouble(tfVolume.getText());

        med = new Syrup(id, name, price, quantity, expiry, volume);

    } else if (type.equals("Tablet")) {

        int strip = Integer.parseInt(tfStripSize.getText());

        med = new Tablet(id, name, price, quantity, expiry, strip);
    }

    inventory.addMedicine(med);

    refreshOutput();
}

    public void updateMedicine() {

    String id = tfId.getText();
    String name = tfName.getText();
    String type = tfType.getText();
    String expiry = tfExpiry.getText();

    double price = Double.parseDouble(tfPrice.getText());
    double quantity = Double.parseDouble(tfQuantity.getText());

    Medicine med = null;

    if (type.equals("Syrup")) {

        double volume = Double.parseDouble(tfVolume.getText());

        med = new Syrup(id, name, price, quantity, expiry, volume);

    } 
    else if (type.equals("Tablet")) {

        int strip = Integer.parseInt(tfStripSize.getText());

        med = new Tablet(id, name, price, quantity, expiry, strip);
    }

    inventory.updateMedicine(med);

    refreshOutput();
}

    public void removeMedicine() {
        inventory.removeMedicine(tfId.getText());
        refreshOutput();
    }

    public void removeAllMedicines() {
        inventory.clearAll();
        refreshOutput();
    }

    
      public void refreshOutput() {

       output.setText(" ");

     Medicine[] meds = inventory.getAllMedicines();

    for (int i = 0; i < meds.length; i++) {

        if (meds[i] != null) {

            output.append(meds[i] + "\n");
        }
    }
    }

   
    public void saveToFile() {

    try {

        PrintWriter pw = new PrintWriter("medicines.txt");

        Medicine meds[] = inventory.getAllMedicines();

        for (int i = 0; i < meds.length; i++) {

            if (meds[i] != null) {

                pw.println(meds[i].toFileString());
            }
        }

        pw.close();

    } catch (Exception e) {

        e.printStackTrace();
    }
}

    
    public void loadFromFile() {

    try {

        Scanner sc = new Scanner(new File("medicines.txt"));

        inventory.clearAll();

        while (sc.hasNextLine()) {

            String line = sc.nextLine();
            String p[] = line.split(",");

            String id = p[0];
            String name = p[1];
            double price = Double.parseDouble(p[2]);
            double qty = Double.parseDouble(p[3]);
            String expiry = p[4];
            String type = p[5];

            if (type.equalsIgnoreCase("tablet")) {

                int strip = Integer.parseInt(p[6]);

                inventory.addMedicine(new Tablet(id, name, price, qty, expiry, strip));
            }

            else if (type.equalsIgnoreCase("syrup")) {

                double volume = Double.parseDouble(p[6]);

                inventory.addMedicine(new Syrup(id, name, price, qty, expiry, volume));
            }
        }

        sc.close();
        refreshOutput();

    } catch (Exception e) {

        e.printStackTrace();
    }
}
}