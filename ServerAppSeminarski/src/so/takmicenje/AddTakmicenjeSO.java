/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.takmicenje;

import domain.*;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class AddTakmicenjeSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Takmicenje)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Takmicenje){
            if(((Takmicenje) o).getPredmet()==null || ((Takmicenje) o).getNivo()==null || ((Takmicenje) o).getMesto_odrzavanja()==null){
                throw new Exception("Objekat nema potrebne parametre da bi mogao da bude sacuvan u bazi!");
            }else if(((Takmicenje) o).getStavke().isEmpty()){
                throw new Exception("Objekat nema listu objekata koej treba da sacuva!");
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        Takmicenje t=(Takmicenje)o;
        
        t.setId(repository.add(t));
       
        for(StavkaTakmicenja st:t.getStavke()){
            st.getTakmicenje().setId(t.getId());
            
            st.setId(repository.add(st));
            
            for(StavkaStavkeTakmicenja sst:st.getLista_stavki()){
                sst.getTakmicenje().setId(t.getId());
                sst.getStavka().setId(st.getId());
                
                sst.setId(repository.add(sst));
                
            }
        }
        
        
        return t.getId();
    }
    
}
