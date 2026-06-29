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
public class AddNastavnikSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Nastavnik)){
            throw new Exception("Prosledjeni objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Nastavnik){
            if(((Nastavnik) o).getIme().equals("") || ((Nastavnik) o).getPrezime().equals("") || ((Nastavnik) o).getUsername().equals("") || ((Nastavnik) o).getPassword().equals("")){
                throw new Exception("Objekat nema sve potrebne parametre za kreiranje!");
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.add((Nastavnik)o);
    }
    
}
