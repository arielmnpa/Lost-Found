package com.mycompany.lostfoundproject.model;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ModelTabelLostFound extends AbstractTableModel {
    private List<ModelLostFound> lostFoundList;
    private String[] columnNames = {"ID", "Nama Barang", "Deskripsi", "Lokasi", "Tanggal", "Status", "Penemu"};

    public ModelTabelLostFound(List<ModelLostFound> lostFoundList) {
        this.lostFoundList = lostFoundList;
    }

    @Override
    public int getRowCount() {
        return lostFoundList.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelLostFound item = lostFoundList.get(rowIndex);
        switch (columnIndex) {
            case 0: return item.getId();
            case 1: return item.getNamaBarang();
            case 2: return item.getDeskripsi();
            case 3: return item.getLokasiTemuan();
            case 4: return item.getTanggalTemuan();
            case 5: return item.getStatus();
            case 6: return item.getPenemu();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    public void setLostFoundList(List<ModelLostFound> lostFoundList) {
        this.lostFoundList = lostFoundList;
        fireTableDataChanged();
    }
}