/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package form;

import domain.Nastavnik;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author pc
 */
public class PrijavljenKorisnikTableModel extends AbstractTableModel {
    
    String[] columns={"Ime","Prezime","Korsnicko ime","Vreme prijave"};
    List<Nastavnik> prijavljeni=new ArrayList<>();
    
    public PrijavljenKorisnikTableModel(List<Nastavnik> n){
        prijavljeni=n;
    }

    @Override
    public int getRowCount() {
        return prijavljeni.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Nastavnik p=prijavljeni.get(rowIndex);
        switch(columnIndex){
            case 0:
                return p.getIme();
            case 1:
                return p.getPrezime();
            case 2:
                return p.getUsername();
            case 3:
                return p.getDatumPrijave();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
    
    
    
}
