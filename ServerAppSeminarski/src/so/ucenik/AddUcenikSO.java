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
public class AddUcenikSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Ucenik)){
            throw new Exception("Prosledjen odjekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Ucenik){
            if(((Ucenik) o).getIme().equals("") || ((Ucenik) o).getPrezime().equals("") || ((Ucenik) o).getJmbg().equals("") || ((Ucenik) o).getRazred()==null){
                throw new Exception("Objekat nema potrebne parametre da bi bio sacuvan u bazi podataka!");
            }else{
                if(((Ucenik) o).getJmbg().length()!=13){
                    throw new Exception("Objekat nema odgovarajuci oblik nekih parametara!");
                }
            }
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.add((Ucenik)o);
    }
    
}
