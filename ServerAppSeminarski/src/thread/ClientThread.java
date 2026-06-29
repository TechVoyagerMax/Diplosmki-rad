package thread;

import communication.*;
import controller.ControllerServer;
import domain.*;
import form.MainFormServer;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingUtilities;
import util.*;

/**
 *
 * @author pc
 */
public class ClientThread extends Thread{
    
    private Socket socket;
    private Sender sender;
    private Receiver receiver;
    private MainFormServer mainForm;
    
    public ClientThread(Socket socket, MainFormServer m){
        this.socket=socket;
        sender=new Sender(socket);
        receiver=new Receiver(socket);
        mainForm=m;
    }
    
    @Override
    public void run(){
        Request request=null;
        Response response=null;
        while(!socket.isClosed()){
            try{
                request=(Request)receiver.receive();
                switch(request.getOperation()){
                    case Operation.LOG_IN:
                        response=login(request);
                        break;
                    case Operation.GET_ALL_NASTAVNIK:
                        response=getAllNastavnik();
                        break;
                    case Operation.CREATE_NASTAVNIK:
                        response=createNastavnik(request);
                        break;
                    case Operation.DELETE_NASTAVNIK:
                        response=deleteNastavnik(request);
                        break;
                    case Operation.CHANGE_NASTAVNIK:
                        response=changeNastavnik(request);
                        break;
                    case Operation.FIND_ONE_PARAM_NASTAVNIK:
                        response=findNastavnikKompletno(request);
                        break;
                    case Operation.FIND_MORE_PARAM_NASTAVNIK_IME:
                        response=findNastavnikIme(request);
                        break;
                    case Operation.FIND_MORE_PARAM_NASTAVNIK_PREZIME:
                        response=findNastavnikPrezime(request);
                        break;
                    case Operation.CREATE_SKOLA:
                        response=createSkola(request);
                        break;
                    case Operation.GET_ALL_SKOLA:
                        response=getAllSkola(request);
                        break;
                    case Operation.DELETE_SKOLA:
                        response=deleteSkola(request);
                        break;
                    case Operation.CHANGE_SKOLA:
                        response=changeSkola(request);
                        break;
                    case Operation.FIND_SKOLA:
                        response=findSkola(request);
                        break;
                    case Operation.GET_ALL_UCENIK:
                        response=getAllUcenik(request);
                        break;
                    case Operation.CREATE_UCENIK:
                        response=createUcenik(request);
                        break;
                    case Operation.DELETE_UCENIK:
                        response=deleteUcenik(request);
                        break;
                    case Operation.CHANGE_UCENIK:
                        response=changeUcenik(request);
                        break;
                    case Operation.FIND_UCENIK:
                        response=findUcenik(request);
                        break;
                    case Operation.FIND_ALL_UCENIK:
                        response=findAllUcenik(request);
                        break;
                    case Operation.GET_ALL_RAZRED:
                        response=getAllRazred(request);
                        break;
                    case Operation.CREATE_RAZRED:
                        response=createRazred(request);
                        break;
                    case Operation.DELETE_RAZRED:
                        response=deleteRazred(request);
                        break;
                    case Operation.GET_ALL_NIVO:
                        response=getAllNivoTakmicenja(request);
                        break;
                    case Operation.CREATE_NIVO:
                        response=createNivoTakmicenja(request);
                        break;
                    case Operation.DELETE_NIVO:
                        response=deleteNivoTakmicenja(request);
                        break;
                    case Operation.GET_ALL_PREDMET:
                        response=getAllPredmet(request);
                        break;
                    case Operation.CREATE_PREDMET:
                        response=createPredmet(request);
                        break;
                    case Operation.DELETE_PREDMET:
                        response=deletePredmet(request);
                        break;
                    case Operation.CHANGE_PREDMET:
                        response=changePredmet(request);
                        break;
                    case Operation.FIND_PREDMET:
                        response=findPredmet(request);
                        break;
                    case Operation.CREATE_TAKMICENJE:
                        response=createTakmicenje(request);
                        break;
                    case Operation.GET_ALL_TAKMICENJE:
                        response=getAllTakmicenja(request);
                        break;
                    case Operation.GET_TAKMICENJE_NIVO:
                        response=getAllTakmicenjaNivo(request);
                        break;
                    case Operation.GET_TAKMICENJE_PREDMET:
                        response=getAllTakmicenjaPredmet(request);
                        break;
                    case Operation.GET_TAKMICENJE_SKOLA:
                        response=getAllTakmicenjaSkola(request);
                       break;
                    case Operation.GET_TAKMICENJE_STAVKA:
                        response=findTakmicenjeStavka(request);
                        break;
                    case Operation.FIND_TAKMICENJE_UCENIK:
                        response=findTakmicenjeUcenik(request);
                        break;
                    case Operation.FIND_TAKMICENJE_PREDMET_NIVO:
                        response=findTakmicenjePredmetNivo(request);
                        break;
                    case Operation.FIND_TAKMICENJE_STAVKA:
                        response=findTakmicenjeStavka(request);
                        break;
                    case Operation.DELETE_TAKMICENJE:
                        response=deleteTakmicenje(request);
                        break;
                    case Operation.DELETE_TAKMICENJE_UCENIK:
                        response=deleteTakmicenjeUcenik(request);
                        break;
                    case Operation.GET_TAKMICENJE_PREDMET_NIVO:
                        response=getTakmicenjePredmetNivo(request);
                        break;
                    case Operation.GET_TAKMICENJA_RAZRED:
                        response=getTakmicenjaRazred(request);
                        break;
                    case Operation.UPDATE_TAKMICENJE_SST:
                        response=changeSST(request);
                        break;
                    case Operation.UPDATE_TAKMICENJE_ADD_SST:
                        response =changeTakmicnjeSST(request);
                        break;
                    case Operation.INSERT_SALA:
                        response=insertSala(request);
                        break;
                    case Operation.DELETE_SALA_NASTAVNIK:
                        response=deleteSalaNastavnik(request);
                        break;
                    case Operation.DELETE_SALA_SALA:
                        response=deleteSalaSala(request);
                        break;
                    case Operation.DELETE_SALA_STAVKAtakm:
                        response=deleteSalaStavkaTakm(request);
                        break;
                    case Operation.DELETE_SALA_TAKMICENJE:
                        response=deleteSalaTakmicenje(request);
                        break;
                    case Operation.CHANGE_SALA:
                        response=changeSala(request);
                        break;
                    case Operation.GET_SALA_NASTAVNIK:
                        response=getSalaNastavnik(request);
                        break;
                    case Operation.GET_SALA_STAVKAtakm:
                        response=getSalaStavkaTakmicenja(request);
                        break;
                    case Operation.GET_ALL_SALA:
                        response=getAllSala(request);
                        break;
                    case Operation.DELETE_TAKMICENJE_SST:
                        response=deleteTakmicenjeSST(request);
                        break;
                    case Operation.LOG_OUT:
                        response =logout(request);
                        break;
                }
                sender.send(response);
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }
    }
    
    public Socket getSocket() {
        return socket;
    }
    
    public Response login(Request request){
        Response odgovor=null;
        Nastavnik n=(Nastavnik)request.getData();
        try{
            odgovor=new Response();
            n=ControllerServer.getInstance().login(n);
            odgovor.setData(n);
            odgovor.setStatus(ResponseStatus.SUCCESS);
            final Nastavnik nast=n;
            SwingUtilities.invokeLater(() -> mainForm.dodajPrijavljenogNastavnika(nast));
        }catch(Exception ex){
            ex.printStackTrace();
            odgovor.setErrorMessage(ex.getMessage());
        }
        return odgovor;
    }
    
    
    public Response logout(Request request){
        Response res=null;
        Nastavnik nas=(Nastavnik)request.getData();
        try{
            res=new Response();
            SwingUtilities.invokeLater(()-> mainForm.odjaviNastavnika(nas));
            res.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            e.printStackTrace();
            res.setErrorMessage(e.getMessage());
        }
        return res;
    }
    
    
    public Response getAllNastavnik(){
        Response response=null;
        List<Nastavnik> list=new ArrayList<>();
        try{
            response=new Response();
            list=ControllerServer.getInstance().vratiListuSviNastavnik();
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            e.printStackTrace();
            response.setStatus(ResponseStatus.ERROR);
            response.setErrorMessage(e.getMessage());
        }
        return response;
    }
    
    public Response deleteNastavnik(Request request){
        Response response=null;
        Nastavnik nas=(Nastavnik) request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().obrisiNastavnik(nas);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setStatus(ResponseStatus.ERROR);
            response.setErrorMessage(ex.getMessage());
        }
        return response;
    }
    
    public Response changeNastavnik(Request request){
        Response res=null;
        Nastavnik n=(Nastavnik)request.getData();
        try{
            res=new Response();
            boolean tag=ControllerServer.getInstance().promeniNastvanik(n);
            res.setData(tag);
            res.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            e.printStackTrace();
            res.setErrorMessage(e.getMessage());
            res.setStatus(ResponseStatus.ERROR);
        }
        return res;
    }
    
    public Response createNastavnik(Request request){
        Response response=null;
        long id=0l;
        Nastavnik nastavnik=(Nastavnik)request.getData();
        try{
            response=new Response();
            id=ControllerServer.getInstance().kreirajNastavnik(nastavnik);
            response.setData(id);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    
    public Response findNastavnikKompletno(Request request){
        Response response=null;
        Nastavnik n=(Nastavnik)request.getData();
        try{
            response=new Response();
            n=ControllerServer.getInstance().pretragaNastavnikKompletno(n,"kompletno");
            response.setData(n);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            e.printStackTrace();
            response.setErrorMessage(e.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    public Response findNastavnikIme(Request request){
        Response response=null;
        List<Nastavnik> list=new ArrayList<>();
        Nastavnik nast=(Nastavnik)request.getData();
        try{
            response=new Response();
            list=ControllerServer.getInstance().pretragaNastavnikIme(nast, "ime");
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            e.printStackTrace();
            response.setErrorMessage(e.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    public Response findNastavnikPrezime(Request request){
        Response response=null;
        List<Nastavnik> lista=new ArrayList<>();
        Nastavnik n=(Nastavnik)request.getData();
        try{
            response=new Response();
            lista=ControllerServer.getInstance().pretragaNastavnikaPrezime(n, "prezime");
            response.setData(lista);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    
    public Response getAllSkola(Request request){
        Response response=null;
        List<Skola> lista=new ArrayList<>();
        try{
            response=new Response();
            lista=ControllerServer.getInstance().vratiListuSviSkola();
            response.setData(lista);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setStatus(ResponseStatus.ERROR);
            response.setErrorMessage(ex.getMessage());
        }
        return response;
    }
    
    
    public Response deleteSkola(Request request){
        Response response=null;
        Skola sk=(Skola)request.getData();
        try{
            response=new Response();
            boolean tag=ControllerServer.getInstance().obrisiSkola(sk);
            response.setData(tag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            e.printStackTrace();
            response.setErrorMessage(e.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    
    public Response changeSkola(Request request){
        Response res=null;
        Skola s=(Skola)request.getData();
        try{
            res=new Response();
            boolean tag=ControllerServer.getInstance().promeniSkola(s);
            res.setData(tag);
            res.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            res.setErrorMessage(ex.getMessage());
            res.setStatus(ResponseStatus.ERROR);
        }
        return res;
    }
    
    public Response createSkola(Request request){
        Response response=null;
        Skola skola=(Skola)request.getData();
        try{
            response=new Response();
            long id=ControllerServer.getInstance().kreirajSkola(skola);
            response.setData(id);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    public Response findSkola(Request request){
        Response response=null;
        String grad=(String)request.getData();
        try{
            response=new Response();
            List<Skola> pronadjeno=ControllerServer.getInstance().vratiListuSkola(grad);
            response.setData(pronadjeno);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception e){
            e.printStackTrace();
            response.setErrorMessage(e.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    
    public Response getAllUcenik(Request request){
        Response response=null;
        try{
            response=new Response();
            List<Ucenik> lista=ControllerServer.getInstance().vratiListuSviUcenik();
            response.setData(lista);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    
    public Response createUcenik(Request request){
        Response response=null;
        Ucenik ucenik=(Ucenik)request.getData();
        try{
            response=new Response();
            long id=ControllerServer.getInstance().kreirajUcenik(ucenik);
            response.setData(id);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    
    public Response deleteUcenik(Request request){
         Response response=null;
        Ucenik uc=(Ucenik)request.getData();
        try{
            response=new Response();
            boolean b=ControllerServer.getInstance().obrisiUcenik(uc);
            response.setData(b);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    
    public Response changeUcenik(Request request){
         Response response=null;
        Ucenik uc=(Ucenik)request.getData();
        try{
            response=new Response();
            boolean b=ControllerServer.getInstance().promeniUcenik(uc);
            response.setData(b);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    public Response findUcenik(Request request){
        Response response=null;
        String jmbg=(String)request.getData();
        try{
            response=new Response();
            Ucenik u=ControllerServer.getInstance().pretragaUcenik(jmbg);
            response.setData(u);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
    
    public Response findAllUcenik(Request request){
         Response response=null;
        Razred r=(Razred)request.getData();
        try{
            response=new Response();
            ArrayList<Ucenik> uc=ControllerServer.getInstance().vratiListuUcenik(r);
            response.setData(uc);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
    }
    
   public Response getAllRazred(Request request){
       Response response=null;
        try{
            response=new Response();
            List<Razred> razredi=ControllerServer.getInstance().vratiListuSviRazred();
            response.setData(razredi);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response createRazred(Request request){
        Response response=null;
        Razred r=(Razred)request.getData();
        try{
            response=new Response();
            long id=ControllerServer.getInstance().kreirajRazred(r);
            response.setData(id);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response deleteRazred(Request request){
       Response response=null;
        Razred r=(Razred)request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().obrisiRazred(r);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response getAllNivoTakmicenja(Request request){
       Response response=null;
        try{
            response=new Response();
            List<NivoTakmicenja> lista=ControllerServer.getInstance().vratiListuSviNivoi();
            response.setData(lista);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response createNivoTakmicenja(Request request){
       Response response=null;
       NivoTakmicenja nt=(NivoTakmicenja)request.getData();
        try{
            response=new Response();
            long id=ControllerServer.getInstance().kreirajNivoTakmicenja(nt);
            response.setData(id);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response deleteNivoTakmicenja(Request request){
       Response response=null;
       NivoTakmicenja nt=(NivoTakmicenja)request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().obrisiNivoTakmicenja(nt);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response getAllPredmet(Request request){
       Response response=null;
        try{
            response=new Response();
            List<Predmet> list=ControllerServer.getInstance().vratiListuSviPredmet();
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response createPredmet(Request request){
        Response response=null;
        Predmet p=(Predmet)request.getData();
        try{
            response=new Response();
            long id=ControllerServer.getInstance().kreirajPredmet(p);
            response.setData(id);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response deletePredmet(Request request){
        Response response=null;
        Predmet p=(Predmet)request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().obrisiPredmet(p);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response changePredmet(Request request){
        Response response=null;
        Predmet p=(Predmet)request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().promeniPredmet(p);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response findPredmet(Request request){
        Response response=null;
        Predmet p=(Predmet)request.getData();
        try{
            response=new Response();
            List<Predmet> list=ControllerServer.getInstance().vratiListuPredmet(p);
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response getAllTakmicenjaSkola(Request request){
       Response response=null;
        Skola skola=(Skola)request.getData();
        try{
            response=new Response();
            List<Takmicenje> list=ControllerServer.getInstance().vratiListuTakmicenja(skola);
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   } 
   
   
   public Response createTakmicenje(Request request){
       Response response=null;
       Takmicenje t=(Takmicenje)request.getData();
        try{
            response=new Response();
            long id=ControllerServer.getInstance().kreirajTakmicenje(t);
            response.setData(id);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   } 
   
   
   
   public Response getAllTakmicenjaPredmet(Request request){
       Response response=null;
        Predmet p=(Predmet)request.getData();
        try{
            response=new Response();
            List<Takmicenje> list=ControllerServer.getInstance().vratiListuTakmicenja(p);
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response getAllTakmicenjaNivo(Request request){
       Response response=null;
        NivoTakmicenja nt=(NivoTakmicenja)request.getData();
        try{
            response=new Response();
            List<Takmicenje> list=ControllerServer.getInstance().vratiListuTakmicenja(nt);
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response getAllTakmicenja(Request request){
       Response response=null;
        try{
            response=new Response();
            List<Takmicenje> list=ControllerServer.getInstance().vratiListuSviTakmicenja();
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response deleteTakmicenje(Request request){
       Response response=null;
       Takmicenje t=(Takmicenje)request.getData();
        try{
            response=new Response();
            boolean b=ControllerServer.getInstance().obrisiTakmicenje(t);
            response.setData(b);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response deleteTakmicenjeUcenik(Request request){
       Response response=null;
       Takmicenje t=(Takmicenje)request.getData();
       Ucenik u=(Ucenik)request.getOptionalData();
        try{
            response=new Response();
            boolean b=ControllerServer.getInstance().obrisiTakmicenje(t,u);
            response.setData(b);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response deleteTakmicenjeSST(Request request){
       Response response=null;
       Takmicenje t=(Takmicenje)request.getData();
       StavkaStavkeTakmicenja sst=(StavkaStavkeTakmicenja)request.getOptionalData();
        try{
            response=new Response();
            boolean b=ControllerServer.getInstance().obrisiTakmicenje(t,sst);
            response.setData(b);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response findTakmicenjeStavka(Request request){
       Response response=null;
        StavkaTakmicenja st=(StavkaTakmicenja)request.getData();
        try{
            response=new Response();
            Takmicenje t=ControllerServer.getInstance().pretragaTakmicenja(st);
            response.setData(t);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
    public Response findTakmicenjeUcenik(Request request){
       Response response=null;
        Ucenik u=(Ucenik)request.getData();
        try{
            response=new Response();
            ArrayList<Takmicenje> t=ControllerServer.getInstance().pretragaTakmicenja(u);
            response.setData(t);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response findTakmicenjePredmetNivo(Request request){
       Response response=null;
       Predmet p=(Predmet)request.getData();
       NivoTakmicenja nt=(NivoTakmicenja)request.getOptionalData();
        try{
            response=new Response();
            Takmicenje takmicenje=ControllerServer.getInstance().pretragaTakmicenja(p, nt);
            response.setData(takmicenje);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response findTakmicenjeID(Request request){
       Response response=null;
        long id=(long)request.getData();
        try{
            response=new Response();
            Takmicenje takmicenje=ControllerServer.getInstance().pretraziTakmicenje(id);
            response.setData(takmicenje);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response getTakmicenjePredmetNivo(Request request){
       Response response=null;
       Predmet p=(Predmet)request.getData();
       NivoTakmicenja nt=(NivoTakmicenja) request.getOptionalData();
        try{
            response=new Response();
            ArrayList<Takmicenje> lista=ControllerServer.getInstance().vratiListuTakmicenja(p, nt);
            response.setData(lista);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   
   public Response getTakmicenjaRazred(Request request){
        Response response=null;
        Razred r=(Razred) request.getData();
        try{
            response=new Response();
            List<Takmicenje> lista=ControllerServer.getInstance().vratiListuTakmicenja(r);
            response.setData(lista);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   
   
   public Response changeSST(Request request){
       Response response=null;
       Takmicenje takm=(Takmicenje) request.getData();
       Ucenik u=(Ucenik)request.getOptionalData();
       System.out.println(takm);
       System.out.println(u);
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().promenaTakmicenja(takm,u);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response changeTakmicnjeSST(Request request){
       Response response=null;
       Takmicenje takm=(Takmicenje) request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().promenaTakmicenjaSST(takm);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   
   public Response insertSala(Request request){
       Response response=null;
       Sala s=(Sala)request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().UbaciSalaAsocijativna(s);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response deleteSalaSala(Request request){
       Response response=null;
       Sala sala=(Sala)request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().obrisiSalu(sala);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response deleteSalaNastavnik(Request request){
       Response response=null;
       Nastavnik n=(Nastavnik) request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().obrisiSala(n);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response deleteSalaTakmicenje(Request request){
       Response response=null;
       Takmicenje t=(Takmicenje) request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().obrisiSala(t);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response deleteSalaStavkaTakm(Request request){
       Response response=null;
       StavkaTakmicenja st=(StavkaTakmicenja) request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().obrisiSala(st);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   public Response changeSala(Request request){
       Response response=null;
       Sala sala=(Sala) request.getData();
        try{
            response=new Response();
            boolean flag=ControllerServer.getInstance().promeniSala(sala);
            response.setData(flag);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response getSalaNastavnik(Request request){
       Response response=null;
       Nastavnik n=(Nastavnik) request.getData();
        try{
            response=new Response();
            ArrayList<Sala> lista=ControllerServer.getInstance().vratiListuPretraziSala(n);
            response.setData(lista);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response getSalaStavkaTakmicenja(Request request){
       Response response=null;
       StavkaTakmicenja st=(StavkaTakmicenja) request.getData();
        try{
            response=new Response();
            ArrayList<Sala> list=ControllerServer.getInstance().vratiListuSala(st);
            response.setData(list);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   public Response getAllSala(Request request){
       Response response=null;
        try{
            response=new Response();
            ArrayList<Sala> lista=ControllerServer.getInstance().vratiListuSveSale();
            response.setData(lista);
            response.setStatus(ResponseStatus.SUCCESS);
        }catch(Exception ex){
            ex.printStackTrace();
            response.setErrorMessage(ex.getMessage());
            response.setStatus(ResponseStatus.ERROR);
        }
        return response;
   }
   
   
   
   
   
}
