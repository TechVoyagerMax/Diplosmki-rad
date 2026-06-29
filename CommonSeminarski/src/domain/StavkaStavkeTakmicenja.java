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
public class StavkaStavkeTakmicenja implements OpstaDomenskaKlasa{
    private long id;
    private Takmicenje takmicenje;
    private StavkaTakmicenja stavka;
    private Ucenik ucenik;
    private Rang rang;
    private int br_poena;

    public StavkaStavkeTakmicenja() {
    }

    public StavkaStavkeTakmicenja(long id, Takmicenje takmicenje, StavkaTakmicenja stavka, Ucenik ucenik, Rang rang, int br_poena) {
        this.id = id;
        this.takmicenje = takmicenje;
        this.stavka = stavka;
        this.ucenik = ucenik;
        this.rang = rang;
        this.br_poena = br_poena;
    }

    
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Ucenik getUcenik() {
        return ucenik;
    }

    public void setUcenik(Ucenik ucenik) {
        this.ucenik = ucenik;
    }

    public Rang getRang(){
        return rang;
    }
    
    public void setRang(Rang rang){
        this.rang=rang;
    }

    public int getBr_poena() {
        return br_poena;
    }

    public void setBr_poena(int br_poena) {
        this.br_poena = br_poena;
    }

    public Takmicenje getTakmicenje() {
        return takmicenje;
    }

    public void setTakmicenje(Takmicenje takmicenje) {
        this.takmicenje = takmicenje;
    }

    public StavkaTakmicenja getStavka() {
        return stavka;
    }

    public void setStavka(StavkaTakmicenja stavka) {
        this.stavka = stavka;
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
        final StavkaStavkeTakmicenja other = (StavkaStavkeTakmicenja) obj;
        if (this.id != other.id) {
            return false;
        }
        if (this.br_poena != other.br_poena) {
            return false;
        }
        if (!Objects.equals(this.takmicenje, other.takmicenje)) {
            return false;
        }
        if (!Objects.equals(this.stavka, other.stavka)) {
            return false;
        }
        if (!Objects.equals(this.ucenik, other.ucenik)) {
            return false;
        }
        return Objects.equals(this.rang, other.rang);
    }


    @Override
    public String toString() {
        return "StavkaStavkeTakmicenja{" + "id=" + id + ", takmicenje=" + takmicenje + ", stavka=" + stavka + ", ucenik=" + ucenik + ", rang=" + rang + ", br_poena=" + br_poena + '}';
    }
    
    

    @Override
    public String getTableName() {
        return "stavka_stavke_takmicenja";
    }

    @Override
    public String getColumnsForInsert() {
        return "id_takmicenja, id_stavke, broj_poena, rang, id_ucenik";
    }

    @Override
    public String getValuesForInsert() {
        return this.takmicenje.getId()+", "+this.stavka.getId()+", "+this.br_poena+", '"+this.rang + "', "+this.ucenik.getId();
    }

    @Override
    public String getCondition() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getJoinCondition() {
        return "stavka_stavke_takmicenja sst JOIN ucenik u ON sst.id_ucenik=u.id JOIN stavka_takmicenja st ON sst.id_stavke=st.id JOIN takmicenje t ON sst.id_takmicenja=t.id";
    }

    @Override
    public OpstaDomenskaKlasa getObject(ResultSet rs) throws Exception {
            long id=rs.getLong("sst.rb");
            int broj_poena=rs.getInt("sst.broj_poena");
            Ucenik u=new Ucenik();
            u.setId(rs.getLong("u.id"));
            u.setIme(rs.getString("u.ime"));
            u.setPrezime(rs.getString("u.prezime"));
            u.setJmbg(rs.getString("u.jmbg"));
            u.setRazred(new Razred(rs.getLong("u.id_razred")));
            Rang r=Rang.valueOf(rs.getString("sst.rang"));
            Takmicenje t=new Takmicenje();
            t.setId(rs.getLong("t.id"));
            t.setMesto_odrzavanja(new Skola(rs.getLong("t.id_skole")));
            t.setNivo(new NivoTakmicenja(rs.getLong("t.id_nivoa")));
            t.setPredmet(new Predmet(rs.getLong("t.id_predmeta")));
            LocalDate ld=new java.sql.Date(rs.getDate("t.datum_odrzavanja").getTime()).toLocalDate();
            t.setDatum_odrzavanja(ld);
            StavkaTakmicenja st=new StavkaTakmicenja();
            st.setId(rs.getLong("st.id"));
            st.setTakmicenje(t);
            st.setBroj_nagrada(rs.getInt("st.broj_nagrada"));
            st.setRazred(new Razred(rs.getLong("st.id_razreda")));
            StavkaStavkeTakmicenja sst=new StavkaStavkeTakmicenja();
            sst.setBr_poena(broj_poena);
            sst.setId(id);
            sst.setRang(r);
            sst.setUcenik(u);
            sst.setTakmicenje(t);
            sst.setStavka(st);
            return sst;
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong("sst.rb");
            int broj_poena=rs.getInt("sst.broj_poena");
            Ucenik u=new Ucenik();
            u.setId(rs.getLong("u.id"));
            u.setIme(rs.getString("u.ime"));
            u.setPrezime(rs.getString("u.prezime"));
            u.setJmbg(rs.getString("u.jmbg"));
            u.setRazred(new Razred(rs.getLong("u.id_razred")));
            Rang r=Rang.valueOf(rs.getString("sst.rang"));
            Takmicenje t=new Takmicenje();
            t.setId(rs.getLong("t.id"));
            t.setMesto_odrzavanja(new Skola(rs.getLong("t.id_skole")));
            t.setNivo(new NivoTakmicenja(rs.getLong("t.id_nivoa")));
            t.setPredmet(new Predmet(rs.getLong("t.id_predmeta")));
            LocalDate ld=new java.sql.Date(rs.getDate("t.datum_odrzavanja").getTime()).toLocalDate();
            t.setDatum_odrzavanja(ld);
            StavkaTakmicenja st=new StavkaTakmicenja();
            st.setId(rs.getLong("st.id"));
            st.setTakmicenje(t);
            st.setBroj_nagrada(rs.getInt("st.broj_nagrada"));
            StavkaStavkeTakmicenja sst=new StavkaStavkeTakmicenja();
            sst.setBr_poena(broj_poena);
            sst.setId(id);
            sst.setRang(r);
            sst.setUcenik(u);
            sst.setTakmicenje(t);
            sst.setStavka(st);
            lista.add(sst);
        }
        return lista;
    }

    @Override
    public String getConditionForDelete(OpstaDomenskaKlasa t,String str) {
        if(str.equalsIgnoreCase("")){
            if(t instanceof StavkaTakmicenja){
                return "id_stavke="+((StavkaTakmicenja) t).getId();
            }
            if(t instanceof StavkaStavkeTakmicenja){
                return "rb="+((StavkaStavkeTakmicenja) t).getId();
            }
        }else{
            int id=Integer.parseInt(str);
            if(t instanceof StavkaTakmicenja){
                return "id_stavke="+((StavkaTakmicenja) t).getId()+" AND id_ucenik="+id;
            }
        }
        return "";
    }

    @Override
    public String getValueForUpdate() {
        return "broj_poena="+this.br_poena+", rang='"+this.getRang()+"'";
    }

    @Override
    public String getConditionForUpdate() {
        return "rb="+this.id;
    }

    @Override
    public String getConditionForFind(String which_one, OpstaDomenskaKlasa t2) {
        if(which_one.equalsIgnoreCase("")){
            if(t2 instanceof StavkaTakmicenja){
                return "id_stavke="+((StavkaTakmicenja) t2).getId();
            }
        }else{
            long id_ucenika=Integer.parseInt(which_one);
            if(t2 instanceof StavkaTakmicenja){
                return "id_stavke="+((StavkaTakmicenja) t2).getId()+" AND id_ucenik="+id_ucenika;
            }
        }
        
        return "";
    }
    
    
}
