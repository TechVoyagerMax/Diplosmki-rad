/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.predmet;

import domain.Predmet;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class GetAllPredmetSO extends AbstractSO {

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Predmet)){
            throw new Exception("Objekat nije dobrog tipa");
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.getAll((Predmet)o);
    }
    
}
