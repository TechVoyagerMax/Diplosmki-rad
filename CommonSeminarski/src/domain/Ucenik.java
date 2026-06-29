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
public class Ucenik implements OpstaDomenskaKlasa{
    private long id;
    private String jmbg;
    private String ime;
    private String prezime;
    private Razred razred;

    public Ucenik() {
    }
    
    public Ucenik(long id, String jmbg, String ime, String prezime, Razred r){
        this.id=id;
        this.jmbg=jmbg;
        this.ime=ime;
        this.prezime=prezime;
        this.razred=r;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getJmbg() {
        return jmbg;
    }

    public void setJmbg(String jmbg) {
        this.jmbg = jmbg;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public Razred getRazred() {
        return razred;
    }

    public void setRazred(Razred razred) {
        this.razred = razred;
    }


    @Override
    public String toString() {
        return  ime +" "+  prezime ;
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
        final Ucenik other = (Ucenik) obj;
        if (this.id != other.id) {
            return false;
        }
        if (!Objects.equals(this.jmbg, other.jmbg)) {
            return false;
        }
        
        return Objects.equals(this.razred, other.razred);
    }

    @Override
    public String getTableName() {
        return "ucenik";
    }

    @Override
    public String getColumnsForInsert() {
        return "ime, prezime, jmbg, id_razred";
    }

    @Override
    public String getValuesForInsert() {
        return "'"+this.ime+"', '"+this.prezime+"', '"+this.jmbg+"', "+this.razred.getId();
    }

    @Override
    public String getCondition() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getJoinCondition() {
        return "ucenik u JOIN razred r ON u.id_razred=r.id";
    }

    @Override
    public OpstaDomenskaKlasa getObject(ResultSet rs) throws Exception {
            long id=rs.getLong(1);
            String ime=rs.getString(2);
            String prezime=rs.getString(3);
            String jmbg=rs.getString(4);
            Razred r=new Razred(rs.getLong("r.id"),rs.getInt("r.redni_broj"));
            return new Ucenik(id, jmbg, ime, prezime, r);
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong(1);
            String ime=rs.getString(2);
            String prezime=rs.getString(3);
            String jmbg=rs.getString(4);
            Razred r=new Razred(rs.getLong("r.id"),rs.getInt("r.redni_broj"));
            Ucenik u=new Ucenik(id, jmbg, ime, prezime, r);
            lista.add(u);
        }
        return lista;
    }

    @Override
    public String getConditionForDelete(OpstaDomenskaKlasa t,String str) {
        return "id="+this.id;
    }

    @Override
    public String getValueForUpdate() {
        return "ime='"+this.ime+"', prezime='"+this.prezime+"', id_razred="+this.razred.getId();
    }

    @Override
    public String getConditionForUpdate() {
        return "jmbg='"+this.jmbg+"'";
    }

    @Override
    public String getConditionForFind(String which_one, OpstaDomenskaKlasa t2) {
        if(which_one.equals("jmbg")){
            return "jmbg='"+this.jmbg+"'";
        }else{
            return "u.id_razred="+((Razred)t2).getId();
        }
    }

        
    
    
}
