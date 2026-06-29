/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.nastavnik;

import domain.Nastavnik;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class GetAllNastavnikSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Nastavnik)){
            throw new Exception("Tip objekta nije dobrar");
        }            
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
      return repository.getAll((Nastavnik)o);
    }
    
}
