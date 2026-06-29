/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.sala;

import domain.Sala;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class GetAllSalaSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Sala)){
            throw new Exception("Prosledjeni objekat nije odgovarajuceg tipa");
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.getAll((Sala)o);
    }
    
}
