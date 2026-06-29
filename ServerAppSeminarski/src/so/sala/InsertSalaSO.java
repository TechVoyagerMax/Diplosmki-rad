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
public class InsertSalaSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof Sala)){
            throw new Exception("Prosledjeni objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof Sala){
            if(((Sala) o).getNastavnik()==null || ((Sala) o).getTakmicenje()==null || ((Sala) o).getStavka()==null){
                throw new Exception("Objekat nema osnovne parametre da bi bio sacuvan u bazi!");
            }else{
                if(((Sala) o).getBroj_sale()==0 || ((Sala) o).getVreme_pocetka().equals("") || ((Sala) o).getTrajanje().equals("")){
                    throw new Exception("Objekat nema dodatne parametre koji su potrebni za cuvanje u bazu podataka!");
                }
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return (long)repository.add((Sala)o);
    }
    
}
