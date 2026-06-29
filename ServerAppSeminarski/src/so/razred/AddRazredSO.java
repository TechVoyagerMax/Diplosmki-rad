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
public class AddRazredSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Razred)){
            throw new Exception("Prosledjeni objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Razred){
            if(((Razred) o).getRedni_broj()!=5 || ((Razred) o).getRedni_broj()!=6 || ((Razred) o).getRedni_broj()!=7 || ((Razred) o).getRedni_broj()!=8){
                throw new Exception("Objekat nema tacne parametre za cuvanje u bazi!");
            }
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.add((Razred)o);
    }
    
}
