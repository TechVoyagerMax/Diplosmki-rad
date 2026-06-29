/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package domain;

import java.io.Serializable;
import java.util.List;
import java.sql.ResultSet;

/**
 *
 * @author pc
 */
public interface OpstaDomenskaKlasa extends Serializable {
    
    public String getTableName();
    public String getColumnsForInsert();
    public String getValuesForInsert();
    public String getCondition();
    public String getJoinCondition();
    public String getConditionForDelete(OpstaDomenskaKlasa t, String str);
    public String getValueForUpdate();
    public String getConditionForUpdate();
    public String getConditionForFind(String which_one, OpstaDomenskaKlasa t2);
    public OpstaDomenskaKlasa getObject(ResultSet rs) throws Exception;
    public List<OpstaDomenskaKlasa> getList(ResultSet rs) throws Exception;
    
    
}
