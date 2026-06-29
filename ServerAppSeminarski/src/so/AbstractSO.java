/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;
import repository.Repository;
import repository.db.DbRepository;
import repository.db.impl.RepositoryGeneric;
/**
 *
 * @author pc
 */
public abstract class AbstractSO {
    protected final Repository repository;
    
    public AbstractSO(){
        this.repository=new RepositoryGeneric();
    }
    
    public Object execute(Object o, Object o1, String s) throws Exception{
        try{
            validate(o);
            startTransaction();
           Object obj=executeOperation(o, o1, s);
            commitTransaction();
            return obj;
        }catch(Exception ex){
            rollbackTransaction();
            return ex;
        }
        
    }

    protected abstract void validate(Object o) throws Exception;

    private void startTransaction() throws Exception {
        ((DbRepository)repository).connect();
    }

    protected abstract Object executeOperation(Object o, Object o1, String s) throws Exception;

    private  void commitTransaction() throws Exception{
        ((DbRepository)repository).commit();
    }

    private  void rollbackTransaction() throws Exception{
        ((DbRepository)repository).rollback();
    }
    
}
