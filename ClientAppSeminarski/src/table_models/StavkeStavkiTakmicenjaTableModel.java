/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package table_models;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import domain.*;
import java.util.List;

/**
 *
 * @author pc
 */
public class StavkeStavkiTakmicenjaTableModel extends AbstractTableModel{
    
     private Takmicenje takmicenje;
    private List<StavkaStavkeTakmicenja> sveStavkeStavki; 
    private String[] columns = {"nivo", "predmet", "razred", "ucenik","broj poena","rang"};
    
    public StavkeStavkiTakmicenjaTableModel(List<StavkaStavkeTakmicenja> lista) throws Exception{
        sveStavkeStavki=lista;
        if(sveStavkeStavki.isEmpty()){
            throw new Exception("Prazna lista");
        }
    }
    
    @Override
    public int getRowCount() {
        return sveStavkeStavki.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }
    


    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaStavkeTakmicenja sst=sveStavkeStavki.get(rowIndex);
        switch(columnIndex){
            case 0:
                return sst.getTakmicenje().getNivo().getNaziv();
            case 1:
                return sst.getTakmicenje().getPredmet().getNaziv();
            case 2:
                return sst.getStavka().getRazred().getRedni_broj();
            case 3:
                return sst.getUcenik();
            case 4:
                return sst.getBr_poena();
            case 5:
                return sst.getRang()+"";
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
    
    
     public StavkaStavkeTakmicenja get(int index){
        if(index<0){
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return sveStavkeStavki.get(index);
    }
    
}
