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
public class UpdateSkolaSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Skola)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Skola){
            if(((Skola) o).getNaziv().equals("")){
                throw new Exception("Objeakt nema potrebne parametre za izmenu!");
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.edit((Skola)o);
    }
    
}
