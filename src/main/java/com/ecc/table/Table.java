package com.ecc.table;

import java.util.ArrayList;
import java.util.List;

public class Table {
    private List<List<Cell>> table;

    public Table() {
        this.table = new ArrayList<>();
    }

    public Table(List<List<Cell>> table) {
        this.table = table;
    }

    public List<List<Cell>> getTable() {
        return table;
    }

    public List<Cell> getRow(int index) {
        return table.get(index);
    }

    public void addRow(int index, List<Cell> newRow) {
        table.add(index, newRow);
    }

    public void removeRow(int index) {
        table.remove(index);
    }

    public int rowCount() {
        return table.size();
    }

    public int columnCount(int rowIndex) {
        return table.get(rowIndex).size();
    }

    public Cell getCell(int rowIndex, int colIndex) {
        return table.get(rowIndex).get(colIndex);
    }

    public void setCell(int rowIndex, int colIndex, Cell cell) {
        table.get(rowIndex).set(colIndex, cell);
    }
}
