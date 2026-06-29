/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.sala;

import domain.Sala;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class DeleteSalaSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Sala)){
            throw new Exception("Prosledjeni objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Sala){
            if(((Sala) o).getNastavnik().getId()==0 || ((Sala) o).getTakmicenje().getId()==0 || ((Sala) o).getStavka().getId()==0){
                throw new Exception("Objekat nema potrebne parametre da bi bio obrisan iz baze!");
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return (boolean)repository.delete((Sala)o, o1,s);
    }
    
}
