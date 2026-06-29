/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.skola;

import domain.Skola;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class FindSkolaSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Skola)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Skola){
            if(((Skola) o).getGrad().equals("")){
                throw new Exception("Objekat nema potrebne parametre za pretragu u bazu!");
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.getByODK((Skola)o,o1, s);
    }
    
}
