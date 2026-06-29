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
public class UpdateUcenikSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Ucenik)){
            throw new Exception("objekat nije ofgovarajuceg tipa");
        }
        
        if(o instanceof Ucenik){
            if(((Ucenik) o).getIme().equals("") || ((Ucenik) o).getPrezime().equals("") || ((Ucenik) o).getRazred()==null){
                throw new Exception("Objekat nema potrebne parametre da bi se izvrsila izmena objekat!");
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.edit((Ucenik)o);
    }
    
}
