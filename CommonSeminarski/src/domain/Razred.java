/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author pc
 */
public class Razred implements OpstaDomenskaKlasa {
    private long id;
    private int redni_broj;
    
    public Razred(){
        
    }
    
    public Razred(long id){
        this.id=id;
    }
    
    public Razred(long id, int broj){
        this.id=id;
        this.redni_broj=broj;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getRedni_broj() {
        return redni_broj;
    }

    public void setRedni_broj(int redni_broj) {
        this.redni_broj = redni_broj;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Razred other = (Razred) obj;
        if (this.id != other.id) {
            return false;
        }
        return this.redni_broj == other.redni_broj;
    }

    @Override
    public String toString() {
        return redni_broj+"";
    }

    @Override
    public String getTableName() {
        return "razred";
    }

    @Override
    public String getColumnsForInsert() {
        return "redni_broj";
    }

    @Override
    public String getValuesForInsert() {
        return "'"+this.redni_broj+"'";
    }

    @Override
    public String getCondition() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getJoinCondition() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public OpstaDomenskaKlasa getObject(ResultSet rs) throws Exception {
            long id=rs.getLong("razred.id");
            int broj=rs.getInt("razred.redni_broj");
            return new Razred(id,broj);
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> list=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong("razred.id");
            int broj=rs.getInt("razred.redni_broj");
            Razred r=new Razred(id, broj);
            list.add(r);
        }
        return list;
    }

    @Override
    public String getConditionForDelete(OpstaDomenskaKlasa t,String str) {
        return "id="+this.id;
    }

    @Override
    public String getValueForUpdate() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getConditionForUpdate() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getConditionForFind(String which_one, OpstaDomenskaKlasa t2) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
