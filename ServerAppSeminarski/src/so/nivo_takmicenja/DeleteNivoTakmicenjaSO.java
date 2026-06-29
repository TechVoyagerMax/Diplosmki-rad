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
public class DeleteNivoTakmicenjaSO extends AbstractSO{

    @Override
    protected void validate(Object o) throws Exception {
        if(o==null || !(o instanceof NivoTakmicenja)){
            throw new Exception("Objekat nije odgovarajuceg tipa");
        }
        
        if(o instanceof NivoTakmicenja){
            if(((NivoTakmicenja) o).getId()==0){
                throw new Exception("Objekat nema potrebne parametre za brisanje iz baze!");
            }
        }
        
    }

    @Override
    protected Object executeOperation(Object o, Object o1, String s) throws Exception {
        return repository.delete((NivoTakmicenja)o,o1,"");
    }
    
}
