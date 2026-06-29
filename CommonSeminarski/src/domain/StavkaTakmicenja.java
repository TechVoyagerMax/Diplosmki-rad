/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author pc
 */
public class StavkaTakmicenja implements OpstaDomenskaKlasa {
    private long id;
    private Razred razred;
    private int broj_nagrada;
    private Takmicenje takmicenje;
    private List<StavkaStavkeTakmicenja> lista_stavki;
    
    public StavkaTakmicenja(long id, Razred r, int br_nagrada, Takmicenje t){
        this.id=id;
        this.razred=r;
        this.broj_nagrada=br_nagrada;
        this.takmicenje=t;
    }
    
    public StavkaTakmicenja(){
        
    }
    
   
    @Override
    public String toString() {
        return takmicenje.getNivo().getNaziv()+" iz "+takmicenje.getPredmet().getNaziv()+" za "+razred.getRedni_broj()+". razred";
    }
    
    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Razred getRazred() {
        return razred;
    }

    public void setRazred(Razred razred) {
        this.razred = razred;
    }

    public int getBroj_nagrada() {
        return broj_nagrada;
    }

    public void setBroj_nagrada(int broj_nagrada) {
        this.broj_nagrada = broj_nagrada;
    }

    public List<StavkaStavkeTakmicenja> getLista_stavki() {
        return lista_stavki;
    }

    public void setLista_stavki(List<StavkaStavkeTakmicenja> lista_stavki) {
        this.lista_stavki = lista_stavki;
    }

    public Takmicenje getTakmicenje() {
        return takmicenje;
    }

    public void setTakmicenje(Takmicenje takmicenje) {
        this.takmicenje = takmicenje;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final StavkaTakmicenja other = (StavkaTakmicenja) obj;
        if (this.id != other.id) {
            return false;
        }
        if (this.broj_nagrada != other.broj_nagrada) {
            return false;
        }
        if (!Objects.equals(this.razred, other.razred)) {
            return false;
        }
        if (!Objects.equals(this.takmicenje, other.takmicenje)) {
            return false;
        }
        return Objects.equals(this.lista_stavki, other.lista_stavki);
    }
    
    

    @Override
    public String getTableName() {
        return "stavka_takmicenja";
    }

    @Override
    public String getColumnsForInsert() {
        return "id_takmicenja, broj_nagrada, id_razreda";
    }

    @Override
    public String getValuesForInsert() {
        return this.takmicenje.getId()+", "+this.broj_nagrada+", "+this.razred.getId();
    }

    @Override
    public String getCondition() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getJoinCondition() {
         return "stavka_takmicenja st JOIN razred r ON st.id_razreda=r.id JOIN takmicenje t ON st.id_takmicenja=t.id";
    }

    @Override
    public String getConditionForDelete(OpstaDomenskaKlasa t,String str) {
        if(t instanceof Takmicenje){
            return "id_takmicenja="+((Takmicenje) t).getId();
        }
        return "";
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
        if(which_one.equalsIgnoreCase("")){
            if(t2 instanceof Takmicenje){
                return "id_takmicenja="+((Takmicenje) t2).getId();
            }
        }else{
            int id_razreda=Integer.parseInt(which_one);
            if(t2 instanceof Takmicenje){
                return "id_takmicenja="+((Takmicenje) t2).getId()+" AND id_razreda="+id_razreda;
            }
        }
        
        return "";
    }

    @Override
    public OpstaDomenskaKlasa getObject(ResultSet rs) throws Exception {
        long id=rs.getLong("st.id");
        int broj_nagrada=rs.getInt("st.broj_nagrada");
        Razred r=new Razred(rs.getLong("r.id"),rs.getInt("r.redni_broj"));
        Takmicenje t=new Takmicenje(rs.getLong("t.id"));
        return new StavkaTakmicenja(id, r, broj_nagrada,t);
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong("st.id");
            int broj_nagrada=rs.getInt("st.broj_nagrada");
            Razred r=new Razred(rs.getLong("r.id"),rs.getInt("r.redni_broj"));
            LocalDate ld=new java.sql.Date(rs.getDate("t.datum_odrzavanja").getTime()).toLocalDate();
            Takmicenje t=new Takmicenje(rs.getLong("t.id"), ld, new Predmet(rs.getLong("t.id_predmeta")), new NivoTakmicenja(rs.getLong("t.id_nivoa")) ,new Skola(rs.getLong("t.id_skole")));
           StavkaTakmicenja st= new StavkaTakmicenja(id, r, broj_nagrada,t);
           lista.add(st);
        }
        return lista;
    }
}
