/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lostfoundproject.view;

import com.mycompany.lostfoundproject.controller.LostFoundController;
import com.mycompany.lostfoundproject.model.ModelLostFound;
import com.mycompany.lostfoundproject.model.ModelTabelLostFound;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GradientPaint;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.WindowConstants;
import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFormattedTextField;
import javax.swing.text.MaskFormatter;

public class LostFoundView extends JFrame {

    private LostFoundController controller;

    // --- Deklarasi Komponen UI ---
    private JButton simpanButton;
    private JButton refreshButton;
    private JButton hapusButton;
    private JButton editButton;
    private JButton cariButton;
    private JButton klaimButton;
    private JTable dataTable;
    
    // Field input
    private JTextField namaBarangField;
    private JTextArea deskripsiArea;
    private JTextField lokasiField;
    private JFormattedTextField tanggalField;
    private JTextField penemuField;
    private JTextField kontakPenemuField;
    private JComboBox<String> statusComboBox;
    private JTextField pemilikField;
    private JTextField kontakPemilikField;
    
    // Komponen tambahan
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JLabel jLabel5;
    private JLabel jLabel6;
    private JLabel jLabel7;
    private JLabel jLabel8;
    private JLabel jLabel9;
    private JScrollPane jScrollPane1;
    private JScrollPane jScrollPane2;
    private JPanel panelForm;
    private JPanel panelTombol;
    private JPanel panelTabel;
    private JPanel panelPencarian;
    private JTextField searchField;
    
    // Selected ID untuk edit
    private int selectedId = -1;

    public LostFoundView(LostFoundController controller) {
        this.controller = controller;
        initCustomComponents();
        loadLostFoundTable();
        setupTableSelection();

        // Pengaturan JFrame
        setTitle("Sistem Lost & Found - Barang Temuan Kampus");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setResizable(true);
    }

    private void initCustomComponents() {
        // Font
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 13);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 12);
        Font titleFont = new Font("Segoe UI", Font.BOLD, 16);
        
        // Warna
        Color primaryColor = new Color(41, 128, 185); // Biru
        Color successColor = new Color(39, 174, 96);  // Hijau
        Color dangerColor = new Color(231, 76, 60);   // Merah
        Color warningColor = new Color(243, 156, 18); // Orange
        Color infoColor = new Color(52, 152, 219);    // Biru muda
        
        // Panel Utama dengan Gradasi
        class GradientPanel extends JPanel {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(240, 248, 255); // Alice Blue
                Color color2 = new Color(230, 240, 250);
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        }
        
        JPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        this.setContentPane(mainPanel);

        // === Panel Pencarian (Atas) ===
        panelPencarian = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelPencarian.setOpaque(false);
        panelPencarian.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Pencarian Barang",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                titleFont, new Color(50, 50, 70)));
        
        JLabel searchLabel = new JLabel("Cari Barang:");
        searchLabel.setFont(labelFont);
        panelPencarian.add(searchLabel);
        
        searchField = new JTextField(20);
        searchField.setFont(fieldFont);
        searchField.setToolTipText("Masukkan nama barang atau lokasi");
        panelPencarian.add(searchField);
        
        cariButton = new JButton("Cari");
        styleButton(cariButton, buttonFont, infoColor, new Color(41, 128, 185));
        panelPencarian.add(cariButton);
        
        JButton resetButton = new JButton("Reset");
        styleButton(resetButton, buttonFont, new Color(149, 165, 166), new Color(127, 140, 141));
        panelPencarian.add(resetButton);
        
        mainPanel.add(panelPencarian, BorderLayout.NORTH);

        // === Panel Form (Kiri) ===
        panelForm = new JPanel(new GridBagLayout());
        panelForm.setOpaque(false);
        panelForm.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Form Barang Temuan",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                titleFont, new Color(50, 50, 70)));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.LINE_START;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Baris 0: Nama Barang
        jLabel1 = new JLabel("Nama Barang *");
        jLabel1.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        panelForm.add(jLabel1, gbc);
        
        namaBarangField = new JTextField(20);
        namaBarangField.setFont(fieldFont);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(namaBarangField, gbc);

        // Baris 1: Deskripsi
        jLabel2 = new JLabel("Deskripsi");
        jLabel2.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        panelForm.add(jLabel2, gbc);
        
        deskripsiArea = new JTextArea(3, 20);
        deskripsiArea.setFont(fieldFont);
        deskripsiArea.setLineWrap(true);
        deskripsiArea.setWrapStyleWord(true);
        jScrollPane2 = new JScrollPane(deskripsiArea);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(jScrollPane2, gbc);

        // Baris 2: Lokasi Temuan
        jLabel3 = new JLabel("Lokasi Temuan *");
        jLabel3.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        panelForm.add(jLabel3, gbc);
        
        lokasiField = new JTextField(20);
        lokasiField.setFont(fieldFont);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(lokasiField, gbc);

        // Baris 3: Tanggal Temuan
        jLabel4 = new JLabel("Tanggal Temuan *");
        jLabel4.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.3;
        panelForm.add(jLabel4, gbc);
        
        try {
            MaskFormatter dateFormatter = new MaskFormatter("####-##-##");
            dateFormatter.setPlaceholderCharacter('_');
            tanggalField = new JFormattedTextField(dateFormatter);
            tanggalField.setFont(fieldFont);
            tanggalField.setText(LocalDate.now().toString());
        } catch (Exception e) {
            tanggalField = new JFormattedTextField();
            tanggalField.setFont(fieldFont);
            tanggalField.setText(LocalDate.now().toString());
        }
        tanggalField.setToolTipText("Format: YYYY-MM-DD");
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(tanggalField, gbc);

        // Baris 4: Status
        jLabel5 = new JLabel("Status *");
        jLabel5.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.3;
        panelForm.add(jLabel5, gbc);
        
        String[] statusOptions = {"DITEMUKAN", "HILANG", "DIKLAIM"};
        statusComboBox = new JComboBox<>(statusOptions);
        statusComboBox.setFont(fieldFont);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(statusComboBox, gbc);

        // Baris 5: Penemu
        jLabel6 = new JLabel("Penemu");
        jLabel6.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0.3;
        panelForm.add(jLabel6, gbc);
        
        penemuField = new JTextField(20);
        penemuField.setFont(fieldFont);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(penemuField, gbc);

        // Baris 6: Kontak Penemu
        jLabel7 = new JLabel("Kontak Penemu");
        jLabel7.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0.3;
        panelForm.add(jLabel7, gbc);
        
        kontakPenemuField = new JTextField(20);
        kontakPenemuField.setFont(fieldFont);
        kontakPenemuField.setToolTipText("Nomor HP atau email");
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(kontakPenemuField, gbc);

        // Baris 7: Pemilik (untuk klaim)
        jLabel8 = new JLabel("Pemilik");
        jLabel8.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 7; gbc.weightx = 0.3;
        panelForm.add(jLabel8, gbc);
        
        pemilikField = new JTextField(20);
        pemilikField.setFont(fieldFont);
        pemilikField.setEnabled(false);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(pemilikField, gbc);

        // Baris 8: Kontak Pemilik
        jLabel9 = new JLabel("Kontak Pemilik");
        jLabel9.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 8; gbc.weightx = 0.3;
        panelForm.add(jLabel9, gbc);
        
        kontakPemilikField = new JTextField(20);
        kontakPemilikField.setFont(fieldFont);
        kontakPemilikField.setEnabled(false);
        kontakPemilikField.setToolTipText("Diisi saat klaim");
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelForm.add(kontakPemilikField, gbc);

        // Panel Tombol di Form
        panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelTombol.setOpaque(false);
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.CENTER;
        panelForm.add(panelTombol, gbc);

        // Tombol Simpan
        simpanButton = new JButton("Simpan");
        styleButton(simpanButton, buttonFont, successColor, new Color(33, 150, 83));
        panelTombol.add(simpanButton);

        // Tombol Edit
        editButton = new JButton("Edit");
        styleButton(editButton, buttonFont, primaryColor, new Color(31, 97, 141));
        editButton.setEnabled(false);
        panelTombol.add(editButton);

        // Tombol Refresh
        refreshButton = new JButton("Refresh");
        styleButton(refreshButton, buttonFont, infoColor, new Color(41, 128, 185));
        panelTombol.add(refreshButton);

        // Tombol Hapus
        hapusButton = new JButton("Hapus");
        styleButton(hapusButton, buttonFont, dangerColor, new Color(192, 57, 43));
        hapusButton.setEnabled(false);
        panelTombol.add(hapusButton);

        // Tombol Klaim
        klaimButton = new JButton("Klaim");
        styleButton(klaimButton, buttonFont, warningColor, new Color(210, 125, 45));
        klaimButton.setEnabled(false);
        panelTombol.add(klaimButton);

        // Tambah panel form ke kiri
        mainPanel.add(panelForm, BorderLayout.WEST);

        // === Panel Tabel (Kanan) ===
        panelTabel = new JPanel(new BorderLayout());
        panelTabel.setOpaque(false);
        panelTabel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Daftar Barang Temuan",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                titleFont, new Color(50, 50, 70)));
        
        jScrollPane1 = new JScrollPane();
        dataTable = new JTable();
        
        // Styling Tabel
        dataTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        dataTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        dataTable.getTableHeader().setBackground(new Color(220, 230, 240));
        dataTable.setRowHeight(25);
        dataTable.setGridColor(new Color(200, 200, 200));
        dataTable.setSelectionBackground(new Color(52, 152, 219));
        dataTable.setSelectionForeground(Color.WHITE);
        
        jScrollPane1.setViewportView(dataTable);
        panelTabel.add(jScrollPane1, BorderLayout.CENTER);
        
        // Info jumlah data
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setOpaque(false);
        JLabel infoLabel = new JLabel("Total barang: 0");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        infoLabel.setForeground(new Color(100, 100, 100));
        infoPanel.add(infoLabel);
        panelTabel.add(infoPanel, BorderLayout.SOUTH);
        
        mainPanel.add(panelTabel, BorderLayout.CENTER);

        // === EVENT LISTENERS ===
        
        // Tombol Simpan
        simpanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                simpanBarang();
            }
        });

        // Tombol Edit
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                editBarang();
            }
        });

        // Tombol Refresh
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                loadLostFoundTable();
                resetForm();
            }
        });

        // Tombol Hapus
        hapusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                hapusBarang();
            }
        });

        // Tombol Cari
        cariButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                cariBarang();
            }
        });

        // Tombol Klaim
        klaimButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                klaimBarang();
            }
        });

        // Tombol Reset Pencarian
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                searchField.setText("");
                loadLostFoundTable();
            }
        });

        // Status ComboBox listener untuk enable/disable field pemilik
        statusComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                String status = (String) statusComboBox.getSelectedItem();
                boolean isKlaim = "DIKLAIM".equals(status);
                pemilikField.setEnabled(isKlaim);
                kontakPemilikField.setEnabled(isKlaim);
                if (isKlaim) {
                    pemilikField.setText("");
                    kontakPemilikField.setText("");
                }
            }
        });
    }

    private void styleButton(JButton button, Font font, Color background, Color hover) {
        button.setFont(font);
        button.setBackground(background);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        button.setBorderPainted(false);
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(hover);
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(background);
            }
        });
    }

    private void setupTableSelection() {
        dataTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                int row = dataTable.getSelectedRow();
                if (row >= 0) {
                    selectedId = (int) dataTable.getValueAt(row, 0);
                    loadDataToForm(selectedId);
                    editButton.setEnabled(true);
                    hapusButton.setEnabled(true);
                    klaimButton.setEnabled(true);
                }
            }
        });
    }

    private void loadDataToForm(int id) {
        ModelLostFound item = controller.getItem(id);
        if (item != null) {
            namaBarangField.setText(item.getNamaBarang());
            deskripsiArea.setText(item.getDeskripsi());
            lokasiField.setText(item.getLokasiTemuan());
            tanggalField.setText(item.getTanggalTemuan() != null ? 
                item.getTanggalTemuan().toString() : LocalDate.now().toString());
            statusComboBox.setSelectedItem(item.getStatus());
            penemuField.setText(item.getPenemu());
            kontakPenemuField.setText(item.getKontakPenemu());
            pemilikField.setText(item.getPemilik());
            kontakPemilikField.setText(item.getKontakPemilik());
            
            boolean isKlaim = "DIKLAIM".equals(item.getStatus());
            pemilikField.setEnabled(isKlaim);
            kontakPemilikField.setEnabled(isKlaim);
        }
    }

    public void loadLostFoundTable() {
        List<ModelLostFound> listBarang = controller.getAllItems();
        ModelTabelLostFound tableModel = new ModelTabelLostFound(listBarang);
        dataTable.setModel(tableModel);
        
        // Update info jumlah
        JPanel infoPanel = (JPanel) panelTabel.getComponent(1);
        JLabel infoLabel = (JLabel) infoPanel.getComponent(0);
        infoLabel.setText("Total barang: " + listBarang.size());
    }

    private void simpanBarang() {
        try {
            // Validasi input
            if (namaBarangField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama barang harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (lokasiField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Lokasi temuan harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Parse tanggal
            LocalDate tanggalTemuan;
            try {
                tanggalTemuan = LocalDate.parse(tanggalField.getText());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Format tanggal salah! Gunakan YYYY-MM-DD", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Buat objek baru
            ModelLostFound item = new ModelLostFound();
            item.setNamaBarang(namaBarangField.getText().trim());
            item.setDeskripsi(deskripsiArea.getText().trim());
            item.setLokasiTemuan(lokasiField.getText().trim());
            item.setTanggalTemuan(tanggalTemuan);
            item.setStatus((String) statusComboBox.getSelectedItem());
            item.setPenemu(penemuField.getText().trim());
            item.setKontakPenemu(kontakPenemuField.getText().trim());
            
            // Jika status DIKLAIM, ambil data pemilik
            if ("DIKLAIM".equals(item.getStatus())) {
                item.setPemilik(pemilikField.getText().trim());
                item.setKontakPemilik(kontakPemilikField.getText().trim());
                item.setTanggalKlaim(LocalDate.now());
            }
            
            controller.addItem(item);
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            
            loadLostFoundTable();
            resetForm();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void editBarang() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Validasi
            if (namaBarangField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama barang harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            ModelLostFound item = controller.getItem(selectedId);
            if (item == null) {
                JOptionPane.showMessageDialog(this, "Data tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Update data
            item.setNamaBarang(namaBarangField.getText().trim());
            item.setDeskripsi(deskripsiArea.getText().trim());
            item.setLokasiTemuan(lokasiField.getText().trim());
            
            try {
                item.setTanggalTemuan(LocalDate.parse(tanggalField.getText()));
            } catch (Exception e) {
                item.setTanggalTemuan(LocalDate.now());
            }
            
            item.setStatus((String) statusComboBox.getSelectedItem());
            item.setPenemu(penemuField.getText().trim());
            item.setKontakPenemu(kontakPenemuField.getText().trim());
            
            if ("DIKLAIM".equals(item.getStatus())) {
                item.setPemilik(pemilikField.getText().trim());
                item.setKontakPemilik(kontakPemilikField.getText().trim());
                if (item.getTanggalKlaim() == null) {
                    item.setTanggalKlaim(LocalDate.now());
                }
            } else {
                item.setPemilik(null);
                item.setKontakPemilik(null);
                item.setTanggalKlaim(null);
            }
            
            controller.updateItem(item);
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            
            loadLostFoundTable();
            resetForm();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void hapusBarang() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
                "Apakah Anda yakin ingin menghapus data ini?", 
                "Konfirmasi Hapus", 
                JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            controller.deleteItem(selectedId);
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadLostFoundTable();
            resetForm();
        }
    }

    private void cariBarang() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadLostFoundTable();
            return;
        }
        
        List<ModelLostFound> allItems = controller.getAllItems();
        List<ModelLostFound> filteredItems = allItems.stream()
                .filter(item -> 
                    item.getNamaBarang().toLowerCase().contains(keyword.toLowerCase()) ||
                    item.getLokasiTemuan().toLowerCase().contains(keyword.toLowerCase()) ||
                    item.getDeskripsi().toLowerCase().contains(keyword.toLowerCase()) ||
                    item.getPenemu().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
        
        ModelTabelLostFound tableModel = new ModelTabelLostFound(filteredItems);
        dataTable.setModel(tableModel);
        
        // Update info jumlah
        JPanel infoPanel = (JPanel) panelTabel.getComponent(1);
        JLabel infoLabel = (JLabel) infoPanel.getComponent(0);
        infoLabel.setText("Hasil pencarian: " + filteredItems.size() + " barang ditemukan");
    }

    private void klaimBarang() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diklaim!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        ModelLostFound item = controller.getItem(selectedId);
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Jika sudah diklaim
        if ("DIKLAIM".equals(item.getStatus())) {
            JOptionPane.showMessageDialog(this, "Barang ini sudah diklaim!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Form untuk klaim
        JTextField namaPemilik = new JTextField(20);
        JTextField kontakPemilik = new JTextField(20);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.LINE_START;
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nama Pemilik:"), gbc);
        gbc.gridx = 1;
        panel.add(namaPemilik, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Kontak Pemilik:"), gbc);
        gbc.gridx = 1;
        panel.add(kontakPemilik, gbc);
        
        int result = JOptionPane.showConfirmDialog(this, panel, 
                "Klaim Barang: " + item.getNamaBarang(), 
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            if (namaPemilik.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama pemilik harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            item.setStatus("DIKLAIM");
            item.setPemilik(namaPemilik.getText().trim());
            item.setKontakPemilik(kontakPemilik.getText().trim());
            item.setTanggalKlaim(LocalDate.now());
            
            controller.updateItem(item);
            JOptionPane.showMessageDialog(this, "Barang berhasil diklaim!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            
            loadLostFoundTable();
            resetForm();
        }
    }

    private void resetForm() {
        selectedId = -1;
        namaBarangField.setText("");
        deskripsiArea.setText("");
        lokasiField.setText("");
        tanggalField.setText(LocalDate.now().toString());
        statusComboBox.setSelectedIndex(0);
        penemuField.setText("");
        kontakPenemuField.setText("");
        pemilikField.setText("");
        kontakPemilikField.setText("");
        pemilikField.setEnabled(false);
        kontakPemilikField.setEnabled(false);
        
        editButton.setEnabled(false);
        hapusButton.setEnabled(false);
        klaimButton.setEnabled(false);
        
        dataTable.clearSelection();
    }
}