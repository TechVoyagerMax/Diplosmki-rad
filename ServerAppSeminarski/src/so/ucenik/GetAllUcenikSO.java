/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.ucenik;

import domain.Ucenik;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class GetAllUcenikSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Ucenik)){
            throw new Exception("Objekat nije dobrog tipa");
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.getAll((Ucenik)o);
    }
    
}
