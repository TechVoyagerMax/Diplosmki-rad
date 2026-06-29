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
public class NivoTakmicenja implements OpstaDomenskaKlasa {
    private long id;
    private String naziv;
    
    public NivoTakmicenja(){
        
    }
    
    public NivoTakmicenja(long id){
        this.id=id;
    }
    
    public NivoTakmicenja(long id, String naziv){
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
        final NivoTakmicenja other = (NivoTakmicenja) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.naziv, other.naziv);
    }

    @Override
    public String toString() {
        return  naziv + "";
    }

    @Override
    public String getTableName() {
        return "nivo_takmicenja";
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
            long id=rs.getLong("nivo_takmicenja.id");
            String naziv=rs.getString("nivo_takmicenja.naziv");
            return new NivoTakmicenja(id,naziv);
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong("nivo_takmicenja.id");
            String naziv=rs.getString("nivo_takmicenja.naziv");
            NivoTakmicenja nt=new NivoTakmicenja(id, naziv);
            lista.add(nt);
        }
        return lista;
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
