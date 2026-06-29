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
public class UpdateSalaSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Sala)){
            throw new Exception("Prosledjeni objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Sala){
            if(((Sala) o).getBroj_sale()==0 || ((Sala) o).getTrajanje().equals("") || ((Sala) o).getVreme_pocetka().equals("")){
                throw new Exception("Objekat nema potrebne parametre da bi se izvrsila promena u bazi podataka!");
            }
        }
        
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.edit((Sala)o);
    }
    
}
