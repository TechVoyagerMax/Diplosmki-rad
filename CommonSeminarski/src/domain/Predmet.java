/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author pc
 */
public class Predmet implements OpstaDomenskaKlasa {
    private long id;
    private String naziv;

    public Predmet() {
    }
    
    public Predmet(long id) {
        this.id=id;
    }
    
    public Predmet(long id, String naziv) {
        this.id=id;
        this.naziv=naziv;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Predmet other = (Predmet) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.naziv, other.naziv);
    }

    @Override
    public String toString() {
        return  naziv;
    }

    @Override
    public String getTableName() {
        return "predmet";
    }

    @Override
    public String getColumnsForInsert() {
        return "naziv";
    }

    @Override
    public String getValuesForInsert() {
        return "'"+this.naziv+"'";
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
            long id=rs.getLong("predmet.id");
            String naziv=rs.getString("predmet.naziv");
            return new Predmet(id,naziv);
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> list=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong("predmet.id");
            String naziv=rs.getString("predmet.naziv");
            Predmet p=new Predmet(id, naziv);
            list.add(p);
        }
        return list;
    }

    @Override
    public String getConditionForDelete(OpstaDomenskaKlasa t,String str) {
        return "id="+this.id;
    }

    @Override
    public String getValueForUpdate() {
        return "naziv='"+this.naziv+"'";
    }

    @Override
    public String getConditionForUpdate() {
        return "id="+this.id;
    }

    @Override
    public String getConditionForFind(String which_one, OpstaDomenskaKlasa t2) {
        return "naziv LIKE '%"+this.naziv.trim()+"%'";
    }
    
    
}
