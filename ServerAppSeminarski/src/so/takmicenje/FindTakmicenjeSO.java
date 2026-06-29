/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.takmicenje;

import domain.*;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class FindTakmicenjeSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Takmicenje)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
    
        List<Takmicenje> takmicenja=repository.getByODK((Takmicenje)o, o1, s);
        if(takmicenja.isEmpty()){
            return takmicenja;
        }
        for(Takmicenje t:takmicenja){
            StavkaTakmicenja stavka=new StavkaTakmicenja();
            String id_razreda="";
            if(o1 instanceof Razred){
                id_razreda=((Razred) o1).getId()+"";
            }
            List<StavkaTakmicenja> stavke=repository.getByODK(stavka,t,id_razreda);
            
            for(StavkaTakmicenja sstt:stavke){
                sstt.setTakmicenje(t);
            }
            t.setStavke(stavke);
            for(StavkaTakmicenja st:stavke){
                StavkaStavkeTakmicenja stavkaStavke=new StavkaStavkeTakmicenja();
                String ucenik_id="";
                if(o1 instanceof Ucenik){
                    ucenik_id=((Ucenik) o1).getId()+"";
                }
                List<StavkaStavkeTakmicenja> sst_list=repository.getByODK(stavkaStavke,st,ucenik_id);
                for(StavkaStavkeTakmicenja sssttt:sst_list){
                    sssttt.setTakmicenje(t);
                    sssttt.setStavka(st);
                }
                st.setLista_stavki(sst_list);
                
            }
            
        }
        return takmicenja;
    
    }
}
