/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.takmicenje;

import domain.Razred;
import domain.StavkaStavkeTakmicenja;
import domain.StavkaTakmicenja;
import domain.Takmicenje;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class GetAllTakmicenje extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Takmicenje)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
    
        List<Takmicenje> takmicenja=repository.getAll((Takmicenje)o);
        
        for(Takmicenje t:takmicenja){
            StavkaTakmicenja stavka=new StavkaTakmicenja();
            
            List<StavkaTakmicenja> stavke=repository.getByODK(stavka,t,"");
            
            for(StavkaTakmicenja sstt:stavke){
                sstt.setTakmicenje(t);
            }
            t.setStavke(stavke);
            for(StavkaTakmicenja st:stavke){
                StavkaStavkeTakmicenja stavkaStavke=new StavkaStavkeTakmicenja();
                List<StavkaStavkeTakmicenja> sst_list=repository.getByODK(stavkaStavke,st,"");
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
