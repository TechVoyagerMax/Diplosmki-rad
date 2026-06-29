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
public class Sala implements OpstaDomenskaKlasa {
    private Nastavnik nastavnik;
    private Takmicenje takmicenje;
    private StavkaTakmicenja stavka;
    private int broj_sale;
    private String vreme_pocetka;
    private String trajanje;

    public Sala() {
    }
    
    public Sala(Nastavnik n, Takmicenje t, StavkaTakmicenja st, int sala, String vreme, String trajanje){
        this.nastavnik=n;
        this.takmicenje=t;
        this.stavka=st;
        this.broj_sale=sala;
        this.vreme_pocetka=vreme;
        this.trajanje=trajanje;
    }

    public Nastavnik getNastavnik() {
        return nastavnik;
    }

    public void setNastavnik(Nastavnik nastavnik) {
        this.nastavnik = nastavnik;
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

    public int getBroj_sale() {
        return broj_sale;
    }

    public void setBroj_sale(int broj_sale) {
        this.broj_sale = broj_sale;
    }

    public String getVreme_pocetka() {
        return vreme_pocetka;
    }

    public void setVreme_pocetka(String vreme_pocetka) {
        this.vreme_pocetka = vreme_pocetka;
    }

    public String getTrajanje() {
        return trajanje;
    }

    public void setTrajanje(String trajanje) {
        this.trajanje = trajanje;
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
        final Sala other = (Sala) obj;
        if (this.broj_sale != other.broj_sale) {
            return false;
        }
        if (!Objects.equals(this.vreme_pocetka, other.vreme_pocetka)) {
            return false;
        }
        if (!Objects.equals(this.trajanje, other.trajanje)) {
            return false;
        }
        if (!Objects.equals(this.nastavnik, other.nastavnik)) {
            return false;
        }
        if (!Objects.equals(this.takmicenje, other.takmicenje)) {
            return false;
        }
        return Objects.equals(this.stavka, other.stavka);
    }

    @Override
    public String toString() {
        return "Sala{" + "nastavnik=" + nastavnik + ", takmicenje=" + takmicenje + ", stavka=" + stavka + ", broj_sale=" + broj_sale + ", vreme_pocetka=" + vreme_pocetka + ", trajanje=" + trajanje + '}';
    }

    @Override
    public String getTableName() {
        return "sala";
    }

    @Override
    public String getColumnsForInsert() {
        return "id_nastavnik, id_takmicenja, id_stavka, broj_sale, vreme_pocetka_dezurstva, trajanje_dezurstva";
    }

    @Override
    public String getValuesForInsert() {
        return this.nastavnik.getId()+", "+this.takmicenje.getId()+", "+this.stavka.getId()+", "+this.broj_sale+", '"+this.vreme_pocetka+"', '"+this.trajanje+"'";
    }

    @Override
    public String getCondition() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getJoinCondition() {
        return "sala s JOIN nastavnik n ON s.id_nastavnik=n.id JOIN takmicenje t ON s.id_takmicenja=t.id JOIN stavka_takmicenja st ON s.id_stavka=st.id JOIN predmet p ON t.id_predmeta=p.id JOIN nivo_takmicenja nt ON t.id_nivoa=nt.id JOIN razred r ON st.id_razreda=r.id JOIN skola sk ON sk.id=t.id_skole";
    }

    @Override
    public OpstaDomenskaKlasa getObject(ResultSet rs) throws Exception {
                Sala sala=new Sala();
                 sala.setBroj_sale(rs.getInt("s.broj_sale"));
                 sala.setTrajanje(rs.getString("s.trajanje_dezurstva"));
                 sala.setVreme_pocetka(rs.getString("s.vreme_pocetka_dezurstva"));
                 sala.setNastavnik(new Nastavnik(rs.getLong("s.id_nastavnik"),rs.getString("n.ime"),rs.getString("n.prezime"),rs.getString("n.username") ));
                 Takmicenje takm=new Takmicenje();
                 takm.setId(rs.getLong("s.id_takmicenja"));
                 LocalDate ld=new java.sql.Date(rs.getDate("t.datum_odrzavanja").getTime()).toLocalDate();
                 takm.setDatum_odrzavanja(ld);
                 Skola skola=new Skola();
                 skola.setId(rs.getLong("t.id_skole"));
                 skola.setGrad(rs.getString("sk.grad"));
                 skola.setNaziv(rs.getString("sk.naziv"));
                 takm.setMesto_odrzavanja(skola);
                 NivoTakmicenja nt =new NivoTakmicenja();
                 nt.setId(rs.getLong("t.id_nivoa"));
                 nt.setNaziv(rs.getString("nt.naziv"));
                takm.setNivo(nt);
                Predmet p=new Predmet();
                p.setId(rs.getLong("t.id_predmeta"));
                p.setNaziv(rs.getString("p.naziv"));
                takm.setPredmet(p);
                sala.setTakmicenje(takm);
                StavkaTakmicenja stavka=new StavkaTakmicenja();
                stavka.setId(rs.getLong("s.id_stavka"));
                stavka.setTakmicenje(takm);
                stavka.setBroj_nagrada(rs.getInt("st.broj_nagrada"));
                Razred r=new Razred();
                r.setId(rs.getLong("st.id_razreda"));
                r.setRedni_broj(rs.getInt("r.redni_broj"));
                stavka.setRazred(r);
                sala.setStavka(stavka);
                 return sala;

    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> list=new ArrayList<>();
        while(rs.next()){
            Sala sala=new Sala();
                 sala.setBroj_sale(rs.getInt("s.broj_sale"));
                 sala.setTrajanje(rs.getString("s.trajanje_dezurstva"));
                 sala.setVreme_pocetka(rs.getString("s.vreme_pocetka_dezurstva"));
                 sala.setNastavnik(new Nastavnik(rs.getLong("s.id_nastavnik"),rs.getString("n.ime"),rs.getString("n.prezime"),rs.getString("n.username") ));
                 Takmicenje takm=new Takmicenje();
                 takm.setId(rs.getLong("s.id_takmicenja"));
                 LocalDate ld=new java.sql.Date(rs.getDate("t.datum_odrzavanja").getTime()).toLocalDate();
                 Skola skola=new Skola();
                 skola.setId(rs.getLong("t.id_skole"));
                 skola.setGrad(rs.getString("sk.grad"));
                 skola.setNaziv(rs.getString("sk.naziv"));
                 takm.setMesto_odrzavanja(skola);
                 takm.setDatum_odrzavanja(ld);
                 NivoTakmicenja nt =new NivoTakmicenja();
                 nt.setId(rs.getLong("t.id_nivoa"));
                 nt.setNaziv(rs.getString("nt.naziv"));
                takm.setNivo(nt);
                Predmet p=new Predmet();
                p.setId(rs.getLong("t.id_predmeta"));
                p.setNaziv(rs.getString("p.naziv"));
                takm.setPredmet(p);
                sala.setTakmicenje(takm);
                StavkaTakmicenja stavka=new StavkaTakmicenja();
                stavka.setId(rs.getLong("s.id_stavka"));
                stavka.setTakmicenje(takm);
                stavka.setBroj_nagrada(rs.getInt("st.broj_nagrada"));
                Razred r=new Razred();
                r.setId(rs.getLong("st.id_razreda"));
                r.setRedni_broj(rs.getInt("r.redni_broj"));
                stavka.setRazred(r);
                sala.setStavka(stavka);
                list.add(sala);
        }
        return list;
    }

    @Override
    public String getConditionForDelete(OpstaDomenskaKlasa t,String str) {
        if(t instanceof Sala){
            return "id_nastavnik="+((Sala) t).getNastavnik().getId()+" AND id_takmicenja="+((Sala) t).getTakmicenje().getId()+" AND id_stavka="+((Sala) t).getStavka().getId();
        }else if(t instanceof Nastavnik){
            return "id_nastavnik="+((Nastavnik) t).getId();
        }else if(t instanceof Takmicenje){
            return "id_takmicenja="+((Takmicenje) t).getId();
        }else if(t instanceof StavkaTakmicenja){
            return "id_stavka="+((StavkaTakmicenja) t).getId();
        }
        return "";
    }

    @Override
    public String getValueForUpdate() {
        return "vreme_pocetka_dezurstva='"+this.vreme_pocetka+"', trajanje_dezurstva='"+this.trajanje+"', broj_sale="+this.broj_sale;
    }

    @Override
    public String getConditionForUpdate() {
        return "id_nastavnik="+this.getNastavnik().getId()+" AND id_takmicenja="+this.getTakmicenje().getId()+" AND id_stavka="+this.getStavka().getId();
    }

    @Override
    public String getConditionForFind(String which_one, OpstaDomenskaKlasa t2) {
        if(t2 instanceof Nastavnik){
            return "s.id_nastavnik="+((Nastavnik) t2).getId();
        }
        if(t2 instanceof StavkaTakmicenja){
            return "s.id_stavka="+((StavkaTakmicenja) t2).getId();
        }
        return "";
    }

    

    
    
}
