/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domain.*;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;
import so.nastavnik.*;
import so.nivo_takmicenja.*;
import so.predmet.*;
import so.razred.*;
import so.sala.*;
import so.skola.*;
import so.takmicenje.*;
import so.ucenik.*;

/**
 *
 * @author pc
 */
public class ControllerServer {
    
    private static ControllerServer instance;
  

    private ControllerServer() {
    }
    
    public static ControllerServer getInstance(){
        if(instance==null){
            instance=new ControllerServer();
        }
        return instance;
    }
    
    public Nastavnik login(Nastavnik n) throws Exception{
        AbstractSO loginNastavnik=new loginNastavnikSO();
        return (Nastavnik)loginNastavnik.execute(n,null,"");
    }
    
    public List<Nastavnik> vratiListuSviNastavnik() throws Exception{
        AbstractSO getAllNastavnik=new GetAllNastavnikSO();
        Nastavnik n=new Nastavnik();
        return (List<Nastavnik>)getAllNastavnik.execute(n,null,"");
    }
    
    public long kreirajNastavnik(Nastavnik noviNas) throws Exception{
        AbstractSO addNastavnik=new AddNastavnikSO();
        long id=(long)addNastavnik.execute(noviNas,null,"");
        return id;
    }
    
    public boolean obrisiNastavnik(Nastavnik nas) throws Exception{
        AbstractSO deleteNast=new DeleteNastavnikSO();
        boolean flag=(boolean)deleteNast.execute(nas,null,"");
        return flag;
    }
    
    public boolean promeniNastvanik(Nastavnik n) throws Exception{
        AbstractSO editNastavnik=new UpdateNastavnikSO();
        boolean b=(boolean)editNastavnik.execute(n,null,"");
        return b;
    }
    
    public Nastavnik pretragaNastavnikKompletno(Nastavnik n, String tip) throws Exception{
       AbstractSO findNast=new FindNastavnikSO();
       List<Nastavnik> l=(List<Nastavnik>)findNast.execute(n,null,tip);
       Nastavnik trazeni=l.get(0);
       return trazeni;
    }
    
    public List<Nastavnik> pretragaNastavnikIme(Nastavnik n, String tip) throws Exception{
        AbstractSO findNas=new FindNastavnikSO();
        List<Nastavnik> list=(List<Nastavnik>)findNas.execute(n,null, tip);
        return list;
    }
    
    public List<Nastavnik> pretragaNastavnikaPrezime(Nastavnik n, String tip) throws Exception{
        AbstractSO findNastavnik=new FindNastavnikSO();
        List<Nastavnik> l=(List<Nastavnik>)findNastavnik.execute(n,null, tip);
        return l;
    }
    
    public List<Skola> vratiListuSviSkola() throws Exception{
            AbstractSO getSkola=new GetAllSkolaSO();
            Skola sk=new Skola();
            return (List<Skola>)getSkola.execute(sk,null,"");
    }
    
    public long kreirajSkola(Skola sk) throws Exception{
        AbstractSO addSk=new AddSkolaSO();
        return (long)addSk.execute(sk,null,"");
    }
    
    public boolean obrisiSkola(Skola sk) throws Exception{
       AbstractSO deleteSk=new DeleteSkolaSO();
       return (boolean)deleteSk.execute(sk,null,"");
    }
    
    public boolean promeniSkola(Skola sk) throws Exception{
       AbstractSO editSK=new UpdateSkolaSO();
       return (boolean)editSK.execute(sk,null,"");
    }
    
    public List<Skola> vratiListuSkola(String grad) throws Exception{
        Skola sk=new Skola();
        sk.setGrad(grad);
        AbstractSO findSk=new FindSkolaSO();
        return (List<Skola>)findSk.execute(sk,null, "");
    }
    
    public List<Ucenik> vratiListuSviUcenik() throws Exception{
        AbstractSO getUcenik=new GetAllUcenikSO();
        Ucenik u=new Ucenik();
        return (List<Ucenik>)getUcenik.execute(u,null,"");
    }
    
    
    public boolean obrisiUcenik(Ucenik u) throws Exception{
        AbstractSO deleteUcenik=new DeleteUcenikSO();
        return (boolean)deleteUcenik.execute(u,null,"");
    }
    
    public boolean promeniUcenik(Ucenik u) throws Exception{
       AbstractSO editUcenik=new UpdateUcenikSO();
       return (boolean)editUcenik.execute(u,null,"");
    }
    
    public long kreirajUcenik(Ucenik ucenik) throws Exception{
        AbstractSO addUc=new AddUcenikSO();
        return (long)addUc.execute(ucenik,null,"");
    }
    
    public Ucenik pretragaUcenik(String jmbg) throws Exception{
        AbstractSO findUcenik=new FindUcenikSO();
        Ucenik u=new Ucenik();
        u.setJmbg(jmbg);
        List<Ucenik> l=(List<Ucenik>)findUcenik.execute(u,null,"jmbg");
        Ucenik trazeni=l.get(0);
        return trazeni;
    }
    
    public ArrayList<Ucenik> vratiListuUcenik(Razred r) throws Exception{
        AbstractSO pronadjiUcenik=new FindUcenikSO();
        Ucenik u=new Ucenik();
        return (ArrayList<Ucenik>)pronadjiUcenik.execute(u, r, "razred");
    }
    
    
    public ArrayList<Razred> vratiListuSviRazred() throws Exception{
        AbstractSO getRazred=new GetAllRazredSO();
        Razred r=new Razred();
        return (ArrayList<Razred>)getRazred.execute(r,null,"");
    }

    
    public long kreirajRazred(Razred r) throws Exception{
        AbstractSO addRazred=new AddRazredSO();
        return (long)addRazred.execute(r,null,"");
    }
    
    
    public boolean obrisiRazred(Razred r) throws Exception{
       AbstractSO deleteRazred=new DeleteRazredSO();
       return (boolean)deleteRazred.execute(r,null,"");
    }
    
    public List<NivoTakmicenja> vratiListuSviNivoi() throws Exception{
        AbstractSO getNivoi=new GetAllNivoTakmicenjaSO();
        NivoTakmicenja nt=new NivoTakmicenja();
        return (List<NivoTakmicenja>)getNivoi.execute(nt,null,"");
    }
    
    public long kreirajNivoTakmicenja(NivoTakmicenja nivo) throws Exception{
        AbstractSO addNivo=new AddNivoTakmicenjaSO();
        return (long)addNivo.execute(nivo,null,"");
    }
    
    public boolean obrisiNivoTakmicenja(NivoTakmicenja nivo) throws Exception{
       AbstractSO deleteNivo=new DeleteNivoTakmicenjaSO();
       return (boolean)deleteNivo.execute(nivo,null,"");
    }
    
    public List<Predmet> vratiListuSviPredmet() throws Exception{
        AbstractSO getPredmet=new GetAllPredmetSO();
        Predmet p=new Predmet();
        return (List<Predmet>)getPredmet.execute(p,null,"");
    }
    
    
    public long kreirajPredmet(Predmet p) throws Exception{
        AbstractSO addPredmet=new AddPredmetSO();
        return (long)addPredmet.execute(p,null,"");
    }
    
    
    public boolean obrisiPredmet(Predmet p) throws Exception{
        AbstractSO deletePred=new DeletePredmetSO();
        return (boolean)deletePred.execute(p,null,"");
    }
    
    public boolean promeniPredmet(Predmet p) throws Exception{
        AbstractSO editPred=new UpdatePredmetSO();
        return (boolean)editPred.execute(p,null,"");
    }
    
    
    public List<Predmet> vratiListuPredmet(Predmet p) throws Exception{
        AbstractSO findPredmet=new FindPredmetSO();
        return (List<Predmet>)findPredmet.execute(p,null, "");
    }
    
    public List<Takmicenje> vratiListuTakmicenja(Skola sk) throws Exception{
        AbstractSO findTakmicenje=new FindTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        return (List<Takmicenje>)findTakmicenje.execute(t, sk, "lista");
    }
    
    
    public long kreirajTakmicenje(Takmicenje t) throws Exception{
        AbstractSO addTakm=new AddTakmicenjeSO();
        return (long)addTakm.execute(t,null,"");
    }
    
    
    public boolean obrisiTakmicenje(Predmet p) throws Exception{
        AbstractSO obrisiTakm=new DeleteTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        return (boolean) obrisiTakm.execute(t, p, "");
    }
    
    public boolean obrisiTakmicenje(Takmicenje t,Ucenik u) throws Exception{
        AbstractSO obrisiTakm=new DeleteTakmicenjeSO();
        return (boolean) obrisiTakm.execute(t, u, "");
    }
    
    
    public boolean obrisiTakmicenje(Takmicenje t, StavkaStavkeTakmicenja sst) throws Exception{
        AbstractSO obrisiTakmi=new DeleteTakmicenjeSO();
        return (boolean)obrisiTakmi.execute(t, sst, "");
    }
    
    public List<Takmicenje> vratiListuTakmicenja(Predmet p) throws Exception{
        AbstractSO findTakm=new FindTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        return (List<Takmicenje>)findTakm.execute(t, p, "lista");
    }
    
    public boolean obrisiTakmicenje(NivoTakmicenja nivo) throws Exception{
       AbstractSO deleteTakm=new DeleteTakmicenjeSO();
       Takmicenje t=new Takmicenje();
       return (boolean)deleteTakm.execute(t, nivo, "");
    }
    
    
    public List<Takmicenje> vratiListuTakmicenja(NivoTakmicenja nivo) throws Exception{
        AbstractSO findTakmicenje=new FindTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        return (List<Takmicenje>)findTakmicenje.execute(t, nivo, "lista");
    }
    
    
    public List<Takmicenje> vratiListuTakmicenja(Razred razred) throws Exception{
        AbstractSO findTakmicenje=new FindTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        return (List<Takmicenje>)findTakmicenje.execute(t, razred, "lista");
    }
    
    
    
    public List<Takmicenje> vratiListuSviTakmicenja() throws Exception{
       AbstractSO getTakmicenje=new GetAllTakmicenje();
       Takmicenje t=new Takmicenje();
       return (List<Takmicenje>)getTakmicenje.execute(t,null,"");
    }
    
    
    public boolean obrisiTakmicenje(Takmicenje t) throws Exception{
       AbstractSO deleteTakmicenje=new DeleteTakmicenjeSO();
       Takmicenje t2=new Takmicenje();
       return (boolean)deleteTakmicenje.execute(t2, t, "");
    }
    
    
    
    
    public ArrayList<Takmicenje> pretragaTakmicenja(Ucenik u) throws Exception{
        AbstractSO findTakmicenje=new FindTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        return (ArrayList<Takmicenje>)findTakmicenje.execute(t, u, "lista");
    }
    
       
    public Takmicenje pretragaTakmicenja(StavkaTakmicenja st) throws Exception{
        AbstractSO findOneTakmicenje=new FindTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        return (Takmicenje)findOneTakmicenje.execute(t, st, "jedan");
    }
    
    
    public Takmicenje pretragaTakmicenja(Predmet p, NivoTakmicenja nt) throws Exception{
        AbstractSO findTakm=new FindTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        t.setPredmet(p);
        t.setNivo(nt);
        return (Takmicenje) findTakm.execute(t, t, "jedan");
    }
    
    
    public Takmicenje pretraziTakmicenje(long id) throws Exception{
        AbstractSO findOneTakm=new FindTakmicenjeSO();
        Takmicenje t=new Takmicenje();
        t.setId(id);
        return (Takmicenje)findOneTakm.execute(t, t, "jedan");
    }
    
    
    public ArrayList<Takmicenje> vratiListuTakmicenja(Predmet p, NivoTakmicenja nt) throws Exception{
       AbstractSO findTakmPN=new FindTakmicenjeSO();
       Takmicenje t=new Takmicenje();
       t.setPredmet(p);
       t.setNivo(nt);
       return(ArrayList<Takmicenje>)findTakmPN.execute(t, t, "lista");
    }
    
    
    
    public boolean promenaTakmicenja(Takmicenje takm, Ucenik u) throws Exception{
        AbstractSO promeniTakm=new UpdateTakmicenjeSO();
        return (boolean)promeniTakm.execute(takm, u, "samo broj poena");
    }
    
    public boolean promenaTakmicenjaSST(Takmicenje takm) throws Exception{
        AbstractSO promeniTakm=new UpdateTakmicenjeSO();
        return (boolean)promeniTakm.execute(takm, null, "dodavanje nove sst");
    }
    
    
    public boolean UbaciSalaAsocijativna(Sala s) throws Exception{
       AbstractSO insertSala=new InsertSalaSO();
       long i=(long)insertSala.execute(s, null, "");
       if(i==1){
           return true;
       }else{
           return false;
       }
    }
    
    public boolean obrisiSalu(Sala sala) throws Exception{
        AbstractSO deleteSala=new DeleteSalaSO();
        return (boolean)deleteSala.execute(sala, sala, "");
    }
    
    public boolean obrisiSala(Nastavnik n) throws Exception{
        AbstractSO deleteSala=new DeleteSalaSO();
        Sala s=new Sala();
        return (boolean)deleteSala.execute(s, n, "");
    }
    
    public boolean obrisiSala(Takmicenje t) throws Exception{
        AbstractSO deleteSala=new DeleteSalaSO();
        Sala s=new Sala();
        return (boolean)deleteSala.execute(s, t, "");
    }
    
    public boolean obrisiSala(StavkaTakmicenja st) throws Exception{
        AbstractSO deleteSala=new DeleteSalaSO();
        Sala s=new Sala();
        return (boolean)deleteSala.execute(s, st, "");
    }
    
    public boolean promeniSala(Sala sala) throws Exception{
        AbstractSO updateSala=new UpdateSalaSO();
        return (boolean)updateSala.execute(sala, null, "");
    }
    
    public ArrayList<Sala> vratiListuPretraziSala(Nastavnik nast) throws Exception{
        AbstractSO findSala=new FindSalaSO();
        Sala s=new Sala();
        return (ArrayList<Sala>)findSala.execute(s, nast, "");
    }
    
    public ArrayList<Sala> vratiListuSala(StavkaTakmicenja stavka) throws Exception{
        AbstractSO findSala=new FindSalaSO();
        Sala s=new Sala();
        return (ArrayList<Sala>)findSala.execute(s, stavka, "");
    }
    
    
    public ArrayList<Sala> vratiListuSveSale() throws Exception{
        AbstractSO getAllSala=new GetAllSalaSO();
        Sala s=new Sala();
        return (ArrayList<Sala>)getAllSala.execute(s, null, "");
    }
}
