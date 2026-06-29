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
public class DeleteNastavnikSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Nastavnik)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Nastavnik){
            if(((Nastavnik) o).getId()==0){
                throw new Exception("Prosledjeni objekat nema potrebnu vrednost na osnovu koje bi se obrisao iz baze!");
            }
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.delete((Nastavnik)o,o1,"");
    }
    
}
