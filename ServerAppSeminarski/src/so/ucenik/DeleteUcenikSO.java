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
public class DeleteUcenikSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Ucenik)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Ucenik){
            if(((Ucenik) o).getId()==0){
                throw new Exception("Objekat nema potrebne parametre da bi bio obrisan iz baze!");
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.delete((Ucenik)o,o1,"");
    }
    
}
