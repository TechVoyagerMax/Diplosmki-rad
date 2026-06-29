/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.takmicenje;

import domain.StavkaStavkeTakmicenja;
import domain.StavkaTakmicenja;
import domain.Takmicenje;
import domain.Ucenik;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class UpdateTakmicenjeSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Takmicenje)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Takmicenje){
            if(((Takmicenje) o).getStavke().isEmpty()){
                throw new Exception("Objekat nema pod-objekte koje bi mogao da izmeni!");
            }
            
            for(StavkaTakmicenja st:((Takmicenje) o).getStavke()){
                if(st.getLista_stavki().isEmpty()){
                    throw new Exception("Objekat nema pod-objekte koje bi mogao da izmeni!");
                }
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
       
      boolean uspesno=false;
      
      if(s.equals("samo broj poena")){
        Ucenik u=(Ucenik)o1;    
        StavkaStavkeTakmicenja za_izmenu=new StavkaStavkeTakmicenja();
        if(o instanceof Takmicenje){
            List<StavkaTakmicenja> stavke=((Takmicenje) o).getStavke();
            for(StavkaTakmicenja st:stavke){
                for(StavkaStavkeTakmicenja sst:st.getLista_stavki()){
                    if( sst.getUcenik()==u){
                        za_izmenu=sst;
                    }
                }
            }
            uspesno=repository.edit(za_izmenu);
          }
      
      }else if(s.equals("dodavanje nove sst")){
          if(o instanceof Takmicenje){
              List<StavkaTakmicenja> stavke=((Takmicenje) o).getStavke();
              StavkaTakmicenja stavka_poslednja=stavke.getLast();
              List<StavkaStavkeTakmicenja> stavkeStavki=stavka_poslednja.getLista_stavki();
              StavkaStavkeTakmicenja sst_za_dodavanje=stavkeStavki.getLast();
              long i=repository.add(sst_za_dodavanje);
              if(i!=0){
                  uspesno=true;
              }else{
                  uspesno=false;
              }
          }
      }
      return uspesno;
    }
    
}
