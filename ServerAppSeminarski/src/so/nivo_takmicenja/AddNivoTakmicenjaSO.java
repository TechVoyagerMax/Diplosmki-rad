/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.nivo_takmicenja;

import domain.NivoTakmicenja;
import so.AbstractSO;

/**
 *
 * @author pc
 */
public class AddNivoTakmicenjaSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof NivoTakmicenja)){
            throw new Exception("Prosledjeli objkeat nije odgovarajuceg tipa");
        }
        
        if(o instanceof NivoTakmicenja){
            if(((NivoTakmicenja) o).getNaziv().equals("")){
                throw new Exception("Objekat nema potrene parametre za cuvanje u bazi!");
            }
        }
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.add((NivoTakmicenja)o);
    }
    
}
