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
public class FindPredmetSO extends AbstractSO {

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Predmet)){
            throw new Exception("Pogresnog tipa prosledjeni objekat");
        }
        
        if(o instanceof Predmet){
            if(((Predmet) o).getNaziv().equals("") && ((Predmet) o).getId()==0){
                throw new Exception("Objekat nema potrebne parametre da bi mogao da se pretrazi u bazi podataka!");
            }
        }
        
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.getByODK((Predmet)o, o1, s);
    }
    
}
