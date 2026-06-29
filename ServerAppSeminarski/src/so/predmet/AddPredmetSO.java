/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.predmet;

import domain.Predmet;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class AddPredmetSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Predmet)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Predmet){
            if(((Predmet) o).getNaziv().equals("")){
                throw new Exception("Objekat nema potrebne parametre da bi mogao biti sacuvan u bazi!");
            }
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.add((Predmet)o);
    }
    
}
