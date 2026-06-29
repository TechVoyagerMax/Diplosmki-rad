/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import communication.*;
import domain.*;
import java.io.FileInputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Properties;
import util.*;
/**
 *
 * @author pc
 */
public class Controller {
    
    private Sender sender;
    private Receiver receiver;
    private Socket socket;
    private static Controller instance;
    
    private Controller() throws Exception {
        Properties prop=new Properties();
        prop.load(new FileInputStream(MyConstants.SERVER_FILE_NAME));
        int port=Integer.parseInt(prop.getProperty(MyConstants.SERVER_PORT));
        socket = new Socket("localhost", port);
        sender = new Sender(socket);
        receiver = new Receiver(socket);
    }
    
    public static Controller getInstance() throws Exception {
        if(instance == null){
            instance = new Controller();
        }
        return instance;
    }
    
    
    public Nastavnik login(Nastavnik n) throws Exception{
        Request request=new Request();
        request.setOperation(Operation.LOG_IN);
        request.setData(n);
        sender.send(request);
        
        Response response=(Response) receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            n=(Nastavnik)response.getData();
            return n;
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public void logout(Nastavnik n) throws Exception{
        Request request=new Request();
        request.setOperation(Operation.LOG_OUT);
        request.setData(n);
        sender.send(request);
        
        Response response=(Response) receiver.receive();
        
        if(response.getStatus()==ResponseStatus.ERROR){
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public ArrayList<Nastavnik> vratiListuSviNastavnik() throws Exception{
        Request request=new Request();
        request.setOperation(Operation.GET_ALL_NASTAVNIK);
        request.setData(null);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Nastavnik>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public long kreirajNastavnik(Nastavnik n) throws Exception{
        Request request=new Request();
        request.setOperation(Operation.CREATE_NASTAVNIK);
        request.setData(n);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
             return (long)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean obrisiNastavnik(Nastavnik nastavnik) throws Exception{
        Request request=new Request();
        request.setOperation(Operation.DELETE_NASTAVNIK);
        request.setData(nastavnik);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean promeniNastavnik(Nastavnik n) throws Exception{
        Request request=new Request();
        request.setOperation(Operation.CHANGE_NASTAVNIK);
        request.setData(n);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public Nastavnik pretragaNastavnikKompletno(Nastavnik n) throws Exception{
        Request request=new Request();
        request.setOperation(Operation.FIND_ONE_PARAM_NASTAVNIK);
        request.setData(n);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (Nastavnik)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Nastavnik> pretragaNastavnikIme(Nastavnik n) throws Exception{
        Request request=new Request();
        request.setOperation(Operation.FIND_MORE_PARAM_NASTAVNIK_IME);
        request.setData(n);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Nastavnik>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Nastavnik> pretragaNastavnikPrezime(Nastavnik n) throws Exception{
        Request request=new Request();
        request.setOperation(Operation.FIND_MORE_PARAM_NASTAVNIK_PREZIME);
        request.setData(n);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Nastavnik>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public long kreirajSkola(Skola sk) throws Exception{
        Request request=new Request();
        request.setData(sk);
        request.setOperation(Operation.CREATE_SKOLA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (long)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Skola> vratiListuSveSkole() throws Exception{
        Request request=new Request();
        request.setOperation(Operation.GET_ALL_SKOLA);
        request.setData(null);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Skola>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiSkola(Skola skola) throws Exception{
        Request request=new Request();
        request.setData(skola);
        request.setOperation(Operation.DELETE_SKOLA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean promeniSkola(Skola sk) throws Exception{
        Request request=new Request();
        request.setData(sk);
        request.setOperation(Operation.CHANGE_SKOLA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Skola> vratiListuSkola(String grad) throws Exception{
        Request request=new Request();
        request.setData(grad);
        request.setOperation(Operation.FIND_SKOLA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Skola>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
        
    }
    
    public ArrayList<Ucenik> vratiListuSviUcenik() throws Exception{
        Request request=new Request();
        request.setData(null);
        request.setOperation(Operation.GET_ALL_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Ucenik>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public long kreirajUcenik(Ucenik u) throws Exception{
        Request request=new Request();
        request.setData(u);
        request.setOperation(Operation.CREATE_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (long)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiUcenik(Ucenik u) throws Exception{
        Request request=new Request();
        request.setData(u);
        request.setOperation(Operation.DELETE_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean promeniUcenik(Ucenik u) throws Exception{
        Request request=new Request();
        request.setData(u);
        request.setOperation(Operation.CHANGE_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public Ucenik pretragaUcenik(String jmbg) throws Exception{
        Request request=new Request();
        request.setData(jmbg);
        request.setOperation(Operation.FIND_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (Ucenik)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public ArrayList<Ucenik> vratiListuUcenik(Razred r) throws Exception{
        Request request=new Request();
        request.setData(r);
        request.setOperation(Operation.FIND_ALL_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Ucenik>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public ArrayList<Razred> vratiListuSviRazred() throws Exception{
         Request request=new Request();
        request.setData(null);
        request.setOperation(Operation.GET_ALL_RAZRED);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Razred>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public long kreirajRazred(Razred r) throws Exception{
        Request request=new Request();
        request.setData(r);
        request.setOperation(Operation.CREATE_RAZRED);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (long)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiRazred(Razred r) throws Exception{
        Request request=new Request();
        request.setData(r);
        request.setOperation(Operation.DELETE_RAZRED);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<NivoTakmicenja> vratiListuSviNivoiTakmicenja() throws Exception{
        Request request=new Request();
        request.setData(null);
        request.setOperation(Operation.GET_ALL_NIVO);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<NivoTakmicenja>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public long kreirajNivoTakmicenja(NivoTakmicenja nivo) throws Exception{
        Request request=new Request();
        request.setData(nivo);
        request.setOperation(Operation.CREATE_NIVO);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (long)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiNivoTakmicenja(NivoTakmicenja nivo) throws Exception{
        Request request=new Request();
        request.setData(nivo);
        request.setOperation(Operation.DELETE_NIVO);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Predmet> vratiListuSviPredmet() throws Exception{
        Request request=new Request();
        request.setData(null);
        request.setOperation(Operation.GET_ALL_PREDMET);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Predmet>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public long kreirajPredmet(Predmet p) throws Exception{
        Request request=new Request();
        request.setData(p);
        request.setOperation(Operation.CREATE_PREDMET);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (long)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiPredmet(Predmet p) throws Exception{
        Request request=new Request();
        request.setData(p);
        request.setOperation(Operation.DELETE_PREDMET);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean promeniPredmet(Predmet p) throws Exception{
        Request request=new Request();
        request.setData(p);
        request.setOperation(Operation.CHANGE_PREDMET);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Predmet> vratiListuPredmet(Predmet p) throws Exception{
        Request request=new Request();
        request.setData(p);
        request.setOperation(Operation.FIND_PREDMET);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Predmet>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public ArrayList<Takmicenje> vratiListuTakmicenja(Skola sk) throws Exception{
        Request request=new Request();
        request.setData(sk);
        request.setOperation(Operation.GET_TAKMICENJE_SKOLA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Takmicenje>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public long kreirajTakmicenje(Takmicenje t) throws Exception{
        Request request=new Request();
        request.setData(t);
        request.setOperation(Operation.CREATE_TAKMICENJE);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (long)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    
    public ArrayList<Takmicenje> vratiListuTakmicenja(Predmet p) throws Exception{
        Request request=new Request();
        request.setData(p);
        request.setOperation(Operation.GET_TAKMICENJE_PREDMET);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Takmicenje>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
   
    
    public ArrayList<Takmicenje> vratiListuTakmicenja(NivoTakmicenja nivo) throws Exception{
        Request request=new Request();
        request.setData(nivo);
        request.setOperation(Operation.GET_TAKMICENJE_NIVO);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Takmicenje>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public ArrayList<Takmicenje> vratiListuSviTakmicenja() throws Exception{
        Request request=new Request();
        request.setData(null);
        request.setOperation(Operation.GET_ALL_TAKMICENJE);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Takmicenje>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean obrisiTakmicenje(Takmicenje t) throws Exception{
        Request request=new Request();
        request.setData(t);
        request.setOperation(Operation.DELETE_TAKMICENJE);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public long vratiTakmicenjeID(StavkaTakmicenja st) throws Exception{
        Request request=new Request();
        request.setData(st);
        request.setOperation(Operation.GET_TAKMICENJE_STAVKA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (long)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public Takmicenje pretragaTakmicenja(StavkaTakmicenja st) throws Exception{
         Request request=new Request();
        request.setData(st);
        request.setOperation(Operation.FIND_TAKMICENJE_STAVKA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (Takmicenje)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Takmicenje> vratiListuTakmicenja(Ucenik u) throws Exception{
         Request request=new Request();
        request.setData(u);
        request.setOperation(Operation.FIND_TAKMICENJE_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Takmicenje>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public Takmicenje pretragaTakmicenja(Predmet p, NivoTakmicenja nt) throws Exception{
         Request request=new Request();
        request.setData(p);
        request.setOptionalData(nt);
        request.setOperation(Operation.FIND_TAKMICENJE_PREDMET_NIVO);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (Takmicenje)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public Takmicenje pretraziTakmicenje(long id) throws Exception{
        Request request=new Request();
        request.setData(id);
        request.setOperation(Operation.FIND_TAKMICENJE_ID);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (Takmicenje)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Takmicenje> vratiListuTakmicenja(Predmet p, NivoTakmicenja nt) throws Exception{
         Request request=new Request();
        request.setData(p);
        request.setOptionalData(nt);
        request.setOperation(Operation.GET_TAKMICENJE_PREDMET_NIVO);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Takmicenje>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean obrisiTakmicenjaUcenik(Takmicenje t, Ucenik u) throws Exception{
         Request request=new Request();
        request.setData(t);
        request.setOptionalData(u);
        request.setOperation(Operation.DELETE_TAKMICENJE_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiTakmicenjaSST(Takmicenje t, StavkaStavkeTakmicenja sst) throws Exception{
         Request request=new Request();
        request.setData(t);
        request.setOptionalData(sst);
        request.setOperation(Operation.DELETE_TAKMICENJE_SST);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    
    public ArrayList<StavkaTakmicenja> vratiListuSveStavkeTakmicenja() throws Exception{
         Request request=new Request();
         request.setData(null);
        request.setOperation(Operation.GET_ALL_STAVKAtakm);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<StavkaTakmicenja>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<StavkaTakmicenja> vratiListuStavkiTakmicenja(Takmicenje t) throws Exception{
         Request request=new Request();
         request.setData(t);
        request.setOperation(Operation.GET_STAVKAtakm_TAKMICENJE);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<StavkaTakmicenja>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiStavkuTakmicenja(Takmicenje t) throws Exception{
        Request request=new Request();
         request.setData(t);
        request.setOperation(Operation.DELETE_STAVKAtakm_TAKMICENJE);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiStavkuTakmicenja(Razred r) throws Exception{
         Request request=new Request();
         request.setData(r);
        request.setOperation(Operation.DELETE_STAVKAtakm_RAZRED);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Takmicenje> vratiListuTakmicenja(Razred razred) throws Exception{
         Request request=new Request();
         request.setData(razred);
        request.setOperation(Operation.GET_TAKMICENJA_RAZRED);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Takmicenje>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean obrisiStavkuStavke(StavkaTakmicenja st) throws Exception{
         Request request=new Request();
         request.setData(st);
        request.setOperation(Operation.DELETE_SST_STAVKAtakm);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public boolean obrisiStavkuStavke(Ucenik u) throws Exception{
        Request request=new Request();
         request.setData(u);
        request.setOperation(Operation.DELETE_SST_UCENIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    
    
    public boolean promenaTakmicenja(Takmicenje t, Ucenik u) throws Exception{
        Request request=new Request();
        request.setData(t);
        request.setOptionalData(u);
        request.setOperation(Operation.UPDATE_TAKMICENJE_SST);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean promenaTakmicenjaSST(Takmicenje t) throws Exception{
        Request request=new Request();
         request.setData(t);
        request.setOperation(Operation.UPDATE_TAKMICENJE_ADD_SST);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    
    public ArrayList<StavkaStavkeTakmicenja> vratiListuSveStavkeStavki(StavkaTakmicenja st) throws Exception{
         Request request=new Request();
         request.setData(st);
        request.setOperation(Operation.GET_ALL_SST);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<StavkaStavkeTakmicenja>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean UbaciSalaAsocijativna(Sala s) throws Exception{
        Request request=new Request();
         request.setData(s);
        request.setOperation(Operation.INSERT_SALA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean obrisiSalu(Sala sala) throws Exception{
        Request request=new Request();
         request.setData(sala);
        request.setOperation(Operation.DELETE_SALA_SALA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean obrisiSala(Nastavnik n) throws Exception{
        Request request=new Request();
         request.setData(n);
        request.setOperation(Operation.DELETE_SALA_NASTAVNIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean obrisiSala(Takmicenje t) throws Exception{
        Request request=new Request();
         request.setData(t);
        request.setOperation(Operation.DELETE_SALA_TAKMICENJE);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean obrisiSala(StavkaTakmicenja st) throws Exception{
        Request request=new Request();
         request.setData(st);
        request.setOperation(Operation.DELETE_SALA_STAVKAtakm);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public boolean promeniSala(Sala sala) throws Exception{
        Request request=new Request();
         request.setData(sala);
        request.setOperation(Operation.CHANGE_SALA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (boolean)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Sala> vratiListuPretraziSala(Nastavnik nast) throws Exception{
        Request request=new Request();
         request.setData(nast);
        request.setOperation(Operation.GET_SALA_NASTAVNIK);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Sala>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Sala> vratiListuSala(StavkaTakmicenja stavka) throws Exception{
        Request request=new Request();
         request.setData(stavka);
        request.setOperation(Operation.GET_SALA_STAVKAtakm);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Sala>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
    
    public ArrayList<Sala> vratiListuSveSale() throws Exception{
        Request request=new Request();
         request.setData(null);
        request.setOperation(Operation.GET_ALL_SALA);
        
        sender.send(request);
        
        Response response=(Response)receiver.receive();
        
        if(response.getStatus()==ResponseStatus.SUCCESS){
            return (ArrayList<Sala>)response.getData();
        }else{
            throw new Exception(response.getErrorMessage());
        }
    }
}
