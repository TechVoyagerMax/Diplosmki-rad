/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;


import java.io.Serializable;
import util.Operation;

/**
 *
 * @author pc
 */
public class Request implements Serializable {

    private static final long serialVersionUID = 1L;
    private Operation operation;
    private Object data;
    private Object optionalData;
    private Object secondOptionData;
    
    public Request(){
        optionalData=null;
        secondOptionData=null;
    }
    
    public Request(Operation o, Object d){
        this.operation=o;
        this.data=d;
    }

    public Operation getOperation() {
        return operation;
    }

    public void setOperation(Operation operation) {
        this.operation = operation;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public Object getOptionalData() {
        return optionalData;
    }

    public void setOptionalData(Object optionalData) {
        this.optionalData = optionalData;
    }

    public Object getSecondOptionData() {
        return secondOptionData;
    }

    public void setSecondOptionData(Object secondOptionData) {
        this.secondOptionData = secondOptionData;
    }
    
    
    
}
