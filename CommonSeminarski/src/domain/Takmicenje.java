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
public class Takmicenje implements OpstaDomenskaKlasa{
    private long id;
    private LocalDate datum_odrzavanja;
    private Predmet predmet;
    private NivoTakmicenja nivo;
    private Skola mesto_odrzavanja;
    private List<StavkaTakmicenja> stavke;
    
    public Takmicenje(){
    }
    
    
    public Takmicenje(long id){
        this.id=id;
    }
    
    public Takmicenje(long id, LocalDate datum, Predmet p, NivoTakmicenja nt, Skola s, ArrayList<StavkaTakmicenja> st){
        this.id=id;
        this.datum_odrzavanja=datum;
        this.predmet=p;
        this.nivo=nt;
        this.mesto_odrzavanja=s;
        this.stavke=st;
    }
    
    public Takmicenje(long id, LocalDate datum, Predmet p, NivoTakmicenja nt, Skola s){
        this.id=id;
        this.datum_odrzavanja=datum;
        this.predmet=p;
        this.nivo=nt;
        this.mesto_odrzavanja=s;
        
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getDatum_odrzavanja() {
        return datum_odrzavanja;
    }

    public void setDatum_odrzavanja(LocalDate datum_odrzavanja) {
        this.datum_odrzavanja = datum_odrzavanja;
    }

    public Predmet getPredmet() {
        return predmet;
    }

    public void setPredmet(Predmet predmet) {
        this.predmet = predmet;
    }

    public NivoTakmicenja getNivo() {
        return nivo;
    }

    public void setNivo(NivoTakmicenja nivo) {
        this.nivo = nivo;
    }

    public Skola getMesto_odrzavanja() {
        return mesto_odrzavanja;
    }

    public void setMesto_odrzavanja(Skola mesto_odrzavanja) {
        this.mesto_odrzavanja = mesto_odrzavanja;
    }


    public List<StavkaTakmicenja> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaTakmicenja> stavke) {
        this.stavke = stavke;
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
        final Takmicenje other = (Takmicenje) obj;
        if (this.id != other.id) {
            return false;
        }
        if (!Objects.equals(this.datum_odrzavanja, other.datum_odrzavanja)) {
            return false;
        }
        if (!Objects.equals(this.predmet, other.predmet)) {
            return false;
        }
        if (!Objects.equals(this.nivo, other.nivo)) {
            return false;
        }
        if (!Objects.equals(this.mesto_odrzavanja, other.mesto_odrzavanja)) {
            return false;
        }
        return Objects.equals(this.stavke, other.stavke);
    }


    
    @Override
    public String toString() {
        return  nivo+" iz "+predmet;
    }

    @Override
    public String getTableName() {
        return "takmicenje";
    }

    @Override
    public String getColumnsForInsert() {
        return "datum_odrzavanja, id_nivoa, id_predmeta, id_skole";
    }

    @Override
    public String getValuesForInsert() {
        return "'"+this.datum_odrzavanja+"', '"+this.nivo.getId()+"', '"+this.predmet.getId()+"', '"+this.mesto_odrzavanja.getId()+"'";
    }

    @Override
    public String getCondition() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getJoinCondition() {
        return "takmicenje t JOIN nivo_takmicenja nt ON t.id_nivoa=nt.id JOIN predmet p ON t.id_predmeta=p.id JOIN skola sk ON t.id_skole=sk.id";
    }

    @Override
    public OpstaDomenskaKlasa getObject(ResultSet rs) throws Exception {
            long id=rs.getLong("t.id");
            LocalDate ld=new java.sql.Date(rs.getDate("t.datum_odrzavanja").getTime()).toLocalDate();
            NivoTakmicenja nt=new NivoTakmicenja(rs.getLong("nt.id"), rs.getString("nt.naziv"));
            Predmet p=new Predmet(rs.getLong("p.id"),rs.getString("p.naziv"));
            Skola sk=new Skola(rs.getLong("sk.id"), rs.getString("sk.naziv"), rs.getString("sk.grad"));
            return new Takmicenje(id, ld, p, nt, sk);
    }

    @Override
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        while(rs.next()){
            long id=rs.getLong("t.id");
            LocalDate ld=new java.sql.Date(rs.getDate("t.datum_odrzavanja").getTime()).toLocalDate();
            NivoTakmicenja nt=new NivoTakmicenja(rs.getLong("nt.id"), rs.getString("nt.naziv"));
            Predmet p=new Predmet(rs.getLong("p.id"),rs.getString("p.naziv"));
            Skola sk=new Skola(rs.getLong("sk.id"), rs.getString("sk.naziv"), rs.getString("sk.grad"));
            Takmicenje t= new Takmicenje(id, ld, p, nt, sk);
            lista.add(t);
        }
        return lista;
    }

    @Override
    public String getConditionForDelete(OpstaDomenskaKlasa t,String str) {
        if(t instanceof Predmet){
            return "id_predmeta="+((Predmet)t).getId();
        }
        if(t instanceof NivoTakmicenja){
            return "id_nivoa="+((NivoTakmicenja)t).getId();
        }
        if(t instanceof Skola){
            return "id_skole="+((Skola)t).getId();
        }
        if(t instanceof Takmicenje){
            return "id="+((Takmicenje) t).getId();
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
        if(which_one.equalsIgnoreCase("lista")){
            if(t2 instanceof Skola){
                return "t.id_skole="+((Skola) t2).getId();
            }else if(t2 instanceof Predmet){
                return "t.id_predmeta="+((Predmet) t2).getId();
            }else if(t2 instanceof NivoTakmicenja){
                return "t.id_nivoa="+((NivoTakmicenja) t2).getId();
            }else if(t2 instanceof Razred){
                return "true";
            }else if(t2 instanceof Takmicenje){
                return "t.id_predmeta="+((Takmicenje) t2).getPredmet().getId()+" AND t.id_nivoa="+((Takmicenje) t2).getNivo().getId();
            }else if(t2 instanceof Ucenik){
                return "true";
            }
        } 
        if(which_one.equalsIgnoreCase("jedan")){
            if(t2 instanceof Takmicenje){
                if(((Takmicenje) t2).getPredmet()!=null){
                    return "t.id_predmeta="+((Takmicenje) t2).getPredmet().getId()+" AND t.id_nivoa="+((Takmicenje) t2).getNivo().getId();
                }else{
                    return "t.id="+((Takmicenje) t2).getId();
                }
            }else if(t2 instanceof StavkaTakmicenja){
                return "";
            }
        }
        return "";
    }
    
    
}
