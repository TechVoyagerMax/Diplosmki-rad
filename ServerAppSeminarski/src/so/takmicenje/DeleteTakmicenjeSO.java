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
public class DeleteTakmicenjeSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Takmicenje)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Takmicenje){
            if(((Takmicenje) o).getId()==0){
                throw new Exception("Objekat nije moguce obrisati iz baze!");
            }else{
                for(StavkaTakmicenja st:((Takmicenje) o).getStavke()){
                    if(st.getId()==0){
                        throw new Exception("Objekat nije moguce obrisati iz baze!");
                    }else{
                        for(StavkaStavkeTakmicenja sst:st.getLista_stavki()){
                            if(sst.getId()==0 && st.getId()==0 && ((Takmicenje) o).getId()==0){
                                throw new Exception("Objekat nema potrebne parametre da bi bio obrisan iz baze!");
                            }
                        }
                    }
                }
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        boolean b1=false,b2=false,b3=false;
        if(o1 instanceof Takmicenje){
            List<StavkaTakmicenja> stavke=((Takmicenje) o1).getStavke();
            StavkaTakmicenja st=stavke.getFirst();
            StavkaStavkeTakmicenja sst=st.getLista_stavki().getFirst();
            b1=repository.delete(sst,st,"");
            if(b1==true){
                b2=repository.delete(st,o1,"");
            }
            
            if(b1==true && b2==true){
                b3=repository.delete((Takmicenje)o,(Takmicenje)o1,"");
            }
        return b3;
            
        }else if(o1 instanceof Ucenik){
            String id_ucenika=((Ucenik) o1).getId()+"";
            List<StavkaTakmicenja> stavke=((Takmicenje)o).getStavke();
            for(StavkaTakmicenja st:stavke){
                if(!st.getLista_stavki().isEmpty()){
                    StavkaStavkeTakmicenja sst=st.getLista_stavki().getFirst();
                    b1=repository.delete(sst, st, id_ucenika);
                }
            }
            
            return b1;
        }else if(o1 instanceof StavkaStavkeTakmicenja){
            b1=repository.delete(o1, o1, "");
            return b1;
        }
        
        return false;
    }
    
    
   
    
}
