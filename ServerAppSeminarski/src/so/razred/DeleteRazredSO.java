/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.razred;

import domain.Razred;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class DeleteRazredSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Razred)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Razred){
            if(((Razred) o).getId()==0){
                throw new Exception("Objekat nema potrebne parametre da bi se obrisao iz baze!");
            }
        }
        
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.delete((Razred)o,o1,"");
    }
    
}
