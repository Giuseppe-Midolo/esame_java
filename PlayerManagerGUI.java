import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

import java.io.IOException;
import java.util.ArrayList;

public class PlayerManagerGUI extends JFrame {
    
    // Componenti GUI per l'input dati
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtSalary;
    private JComboBox<ProgrammingLanguage> comboLanguage;
    private JTextField txtProjName;
    private JComboBox<ProjectType> comboProjType;
    
    // Componenti per la visualizzazione
    private JTable tableStaff;
    private DefaultTableModel tableModel;
    private JTextArea txtOutput;
    
    // Pulsanti di azione dichiarati UNICAMENTE a livello di classe
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    
    // Lista dei dati e gestore del file
    private ArrayList<FrontEndDeveloper> developers;
    private DatabaseManager dbManager;
    
    public PlayerManagerGUI() {
        developers = new ArrayList<>();
        dbManager = new DatabaseManager();
        initializeGUI();
        ripristinaDatabaseSuAvvio();
    }
    
    private void initializeGUI() {
        setTitle("💻 Dashboard Aziendale - Software Lab");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        
        setLayout(new BorderLayout(10, 10));
        
        JPanel panelForm = createFormPanel();
        add(panelForm, BorderLayout.NORTH);
        
        JPanel panelCenter = new JPanel(new GridLayout(2, 1, 5, 5));
        panelCenter.add(createTablePanel());
        panelCenter.add(createOutputPanel());
        add(panelCenter, BorderLayout.CENTER);
        
        JPanel panelButtons = createButtonPanel();
        add(panelButtons, BorderLayout.SOUTH);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(41, 128, 185), 2),
            "📋 Registrazione Sviluppatore",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(41, 128, 185)
        ));
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(236, 240, 241));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // --- RIGA 0 ---
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(createBoldLabel("Nome:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        txtFirstName = new JTextField(15);
        panel.add(txtFirstName, gbc);
        
        gbc.gridx = 2; gbc.gridy = 0;
        panel.add(createBoldLabel("Cognome:"), gbc);
        
        gbc.gridx = 3; gbc.gridy = 0;
        txtLastName = new JTextField(15);
        panel.add(txtLastName, gbc);
        
        // --- RIGA 1 ---
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(createBoldLabel("Salario Base ($):"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        txtSalary = new JTextField("2000", 15);
        panel.add(txtSalary, gbc);
        
        gbc.gridx = 2; gbc.gridy = 1;
        panel.add(createBoldLabel("Linguaggio:"), gbc);
        
        gbc.gridx = 3; gbc.gridy = 1;
        comboLanguage = new JComboBox<>(ProgrammingLanguage.values());
        comboLanguage.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof ProgrammingLanguage) {
                    ProgrammingLanguage lang = (ProgrammingLanguage) value;
                    setText(lang.getIcon() + " " + lang.name());
                }
                return this;
            }
        });
        panel.add(comboLanguage, gbc);
        
        // --- RIGA 2 ---
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(createBoldLabel("Nome Progetto:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        txtProjName = new JTextField(15);
        panel.add(txtProjName, gbc);
        
        gbc.gridx = 2; gbc.gridy = 2;
        panel.add(createBoldLabel("Tipo Progetto:"), gbc);
        
        gbc.gridx = 3; gbc.gridy = 2;
        comboProjType = new JComboBox<>(ProjectType.values());
        comboProjType.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof ProjectType) {
                    ProjectType type = (ProjectType) value;
                    setText(type.getIcon() + " " + type.name());
                }
                return this;
            }
        });
        panel.add(comboProjType, gbc);
        
        return panel;
    }

    private JLabel createBoldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return label;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(39, 174, 96), 2),
            "👥 Risorse Umane Laboratorio",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(39, 174, 96)
        ));
        
        String[] columns = {"ID", "Nome", "Cognome", "Salario Totale", "Linguaggio", "Progetto Assegnato"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override 
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        tableStaff = new JTable(tableModel);
        tableStaff.setRowHeight(35);
        tableStaff.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tableStaff.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tableStaff.getTableHeader().setBackground(new Color(52, 73, 94));
        tableStaff.getTableHeader().setForeground(Color.WHITE);
        tableStaff.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tableStaff.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tableStaff.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        tableStaff.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
        
        tableStaff.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadDeveloperToForm();
        });
        
        panel.add(new JScrollPane(tableStaff), BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createOutputPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(155, 89, 182), 2),
            "📄 Output Console",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 14),
            new Color(155, 89, 182)
        ));
        
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Consolas", Font.PLAIN, 12));
        txtOutput.setBackground(new Color(44, 62, 80));
        txtOutput.setForeground(new Color(236, 240, 241));
        
        panel.add(new JScrollPane(txtOutput), BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(new Color(236, 240, 241));
        
        btnAdd = createStyledButton("➕ Aggiungi", new Color(46, 204, 113));
        btnAdd.addActionListener(e -> handleAdd());
        
        btnUpdate = createStyledButton("✏️ Modifica", new Color(241, 196, 15));
        btnUpdate.addActionListener(e -> handleUpdate());
        
        btnDelete = createStyledButton("🗑️ Elimina", new Color(231, 76, 60));
        btnDelete.addActionListener(e -> handleDelete());
        
        btnClear = createStyledButton("🔄 Pulisci", new Color(52, 152, 219));
        btnClear.addActionListener(e -> clearFields());
        
        panel.add(btnAdd); 
        panel.add(btnUpdate); 
        panel.add(btnDelete); 
        panel.add(btnClear);
        return panel;
    }
    
    private JButton createStyledButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(160, 45));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
    
    private void handleAdd() {
        try {
            String fName = txtFirstName.getText();
            String lName = txtLastName.getText();
            double salary = Double.parseDouble(txtSalary.getText().trim());
            ProgrammingLanguage lang = (ProgrammingLanguage) comboLanguage.getSelectedItem();
            String projName = txtProjName.getText();
            ProjectType projType = (ProjectType) comboProjType.getSelectedItem();

            String automaticId = "DEV_" + (developers.size() + 1);
            FrontEndDeveloper dev = new FrontEndDeveloper(automaticId, fName, lName, salary, lang);
            dev.assignProject(projName, projType);
            
            developers.add(dev);
            dbManager.iscriviDatabaseCompleto(developers);
            
            rinfrescaTabella();
            appendOutput("✅ Sviluppatore aggiunto con successo: " + dev.getDeveloperInfo());
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Il valore inserito nel campo Salario non e' valido.", "Errore Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Errore: " + ex.getMessage(), "Errore Validazione", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void handleUpdate() {
        int row = tableStaff.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Seleziona uno sviluppatore dalla lista prima di modificarlo.", "Nessuna Selezione", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            FrontEndDeveloper dev = developers.get(row);
            dev.setFirstName(txtFirstName.getText());
            dev.setLastName(txtLastName.getText());
            dev.baseSalary = Double.parseDouble(txtSalary.getText().trim());
            dev.assignProject(txtProjName.getText(), (ProjectType) comboProjType.getSelectedItem());
            
            dbManager.iscriviDatabaseCompleto(developers);
            rinfrescaTabella();
            appendOutput("✏️ Record aziendale aggiornato correttamente per ID: " + dev.getId());
            clearFields();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Errore durante la modifica: " + ex.getMessage(), "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void handleDelete() {
        int row = tableStaff.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Seleziona uno sviluppatore da rimuovere.", "Nessuna Selezione", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        developers.remove(row);
        try {
            dbManager.iscriviDatabaseCompleto(developers);
            rinfrescaTabella();
            appendOutput("🗑️ Record rimosso permanentemente dal sistema.");
            clearFields();
        } catch (IOException ex) {
            appendOutput("❌ Errore critico durante l'aggiornamento del file.");
        }
    }
    
    private void ripristinaDatabaseSuAvvio() {
        try {
            developers = dbManager.caricaDatiDalFile();
            rinfrescaTabella();
            appendOutput(" Sincronizzazione riuscita. Ripristinati " + developers.size() + " sviluppatori dal file company_db.txt");
        } catch (Exception ex) {
            appendOutput("⚠️ Archivio database vuoto o in attesa di essere inizializzato.");
        }
    }
    
    private void rinfrescaTabella() {
        tableModel.setRowCount(0);
        for (FrontEndDeveloper dev : developers) {
            Object[] row = {
                dev.getId(),
                dev.getFirstName(),
                dev.getLastName(),
                "$" + dev.calculateSalary(),
                dev.getMainLanguage().getIcon() + " " + dev.getMainLanguage().name(),
                dev.getAssignedProjectInfo()
            };
            tableModel.addRow(row);
        }
    }
    
    private void loadDeveloperToForm() {
        int row = tableStaff.getSelectedRow();
        if (row != -1 && row < developers.size()) {
            FrontEndDeveloper dev = developers.get(row);
            txtFirstName.setText(dev.getFirstName());
            txtLastName.setText(dev.getLastName());
            txtSalary.setText(String.valueOf(dev.baseSalary));
            comboLanguage.setSelectedItem(dev.getMainLanguage());
            txtProjName.setText(dev.assignedProjectName);
            comboProjType.setSelectedItem(dev.assignedProjectType);
        }
    }
    
    private void clearFields() {
        txtFirstName.setText("");
        txtLastName.setText("");
        txtSalary.setText("2000");
        txtProjName.setText("");
        tableStaff.clearSelection();
    }
    
    private void appendOutput(String text) {
        txtOutput.append(text + "\n");
    }
}