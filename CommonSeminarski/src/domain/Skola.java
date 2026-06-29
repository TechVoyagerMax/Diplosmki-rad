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
public class Skola implements OpstaDomenskaKlasa {
    private long id;
    private String naziv;
    private String grad;

    public Skola() {
    }
    
    public Skola(long id) {
        this.id=id;
    }
    
    
    public Skola(long id, String naziv, String grad) {
        this.id=id;
        this.naziv=naziv;
        this.grad=grad;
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

    public String getGrad() {
        return grad;
    }

    public void setGrad(String grad) {
        this.grad = grad;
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
        final Skola other = (Skola) obj;
        if (this.id != other.id) {
            return false;
        }
        if (!Objects.equals(this.naziv, other.naziv)) {
            return false;
        }
        return Objects.equals(this.grad, other.grad);
    }

    @Override
    public String toString() {
        return  naziv +", " + grad ;
    }

    @Override
    public String getTableName() {
        return "skola";
    }

    @Override
    public String getColumnsForInsert() {
        return "naziv, grad";
    }

    @Override
    public String getValuesForInsert() {
        return "'"+this.naziv+"', '"+this.grad+"'";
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
            long id=rs.getLong("skola.id");
            String naziv=rs.getString("skola.naziv");
            String grad=rs.getString("skola.grad");
            return new Skola(id, naziv, grad);
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong("skola.id");
            String naziv=rs.getString("skola.naziv");
            String grad=rs.getString("skola.grad");
            Skola sk=new Skola(id, naziv, grad);
            lista.add(sk);
        }
        return lista;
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
        return "grad LIKE '"+this.grad+"%'";
    }
    
    
}
