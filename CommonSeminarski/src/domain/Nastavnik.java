/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author pc
 */
public class Nastavnik implements OpstaDomenskaKlasa {

    private static final long serialVersionUID = 1L;
    private long id;
    private String ime;
    private String prezime;
    private String username;
    private String password;
    
    private String datumPrijave;

    public Nastavnik(String ime, String prezime) {
        this.ime = ime;
        this.prezime = prezime;
    }
    
    public Nastavnik() {
    }
    
    
    public Nastavnik(long id, String ime, String prezime, String username){
        this.id=id;
        this.ime=ime;
        this.prezime=prezime;
        this.username=username;
    }
    
    public Nastavnik(long id, String ime, String prezime, String username, String lozinka){
        this.id=id;
        this.ime=ime;
        this.prezime=prezime;
        this.username=username;
        this.password=lozinka;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDatumPrijave() {
        return datumPrijave;
    }

    public void setDatumPrijave(String datumPrijave) {
        this.datumPrijave = datumPrijave;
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
        final Nastavnik other = (Nastavnik) obj;
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        return Objects.equals(this.prezime, other.prezime);
    }

    @Override
    public String toString() {
        return ime + " " + prezime ;
    }

    @Override
    public String getTableName() {
        return "nastavnik";
    }

    @Override
    public String getColumnsForInsert() {
        return "ime, prezime, username, password";
    }

    @Override
    public String getValuesForInsert() {
        return "'"+this.ime+"', '"+this.prezime+"', '"+this.username+"', '"+this.password+"'";
    }

    @Override
    public String getCondition() {
        return "username='"+this.getUsername()+"' AND password='"+this.getPassword()+"'";
    }

    @Override
    public String getJoinCondition() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public OpstaDomenskaKlasa getObject(ResultSet rs) throws Exception {
        long id=rs.getLong("nastavnik.id");
        String ime=rs.getString("nastavnik.ime");
        String prezime=rs.getString("nastavnik.prezime");
        String username=rs.getString("nastavnik.username");
        String password=rs.getString("nastavnik.password");
        return new Nastavnik(id, ime, prezime, username, password);
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong("nastavnik.id");
            String ime=rs.getString("nastavnik.ime");
            String prezime=rs.getString("nastavnik.prezime");
            String username=rs.getString("nastavnik.username");
            Nastavnik n=new Nastavnik(id, ime, prezime, username);
            lista.add(n);
        }
        return lista;
    }

    @Override
    public String getConditionForDelete(OpstaDomenskaKlasa t, String str) {
        return "id="+this.id;
    }

    @Override
    public String getValueForUpdate() {
        return "ime='"+this.ime+"', prezime='"+this.prezime+"', username='"+this.username+"'";
    }

    @Override
    public String getConditionForUpdate() {
        return "id="+this.id;
    }

    @Override
    public String getConditionForFind(String which_one, OpstaDomenskaKlasa t2) {
        if(which_one.equalsIgnoreCase("prezime")){
            return "prezime='"+this.prezime+"'";
        }
        if(which_one.equalsIgnoreCase("ime")){
            return "ime='"+this.ime+"'";
        }
        
        if(which_one.equalsIgnoreCase("kompletno")){
            return "ime='"+this.ime+"' AND prezime='"+this.prezime+"'";
        }
        return "";
    }

    
   
}
