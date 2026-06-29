/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.impl;

import domain.Nastavnik;
import domain.OpstaDomenskaKlasa;
import domain.Sala;
import domain.StavkaStavkeTakmicenja;
import domain.StavkaTakmicenja;
import domain.Takmicenje;
import domain.Ucenik;
import java.util.List;
import repository.db.DbConnectionFactory;
import repository.db.DbRepository;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author pc
 */
public class RepositoryGeneric implements DbRepository<OpstaDomenskaKlasa, Long>{

    @Override
    public List<OpstaDomenskaKlasa> getAll(OpstaDomenskaKlasa t) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        String query="";
        if(t instanceof Ucenik){
            query="SELECT * FROM "+t.getJoinCondition();
        }else if(t instanceof Takmicenje){
            query="SELECT * FROM "+t.getJoinCondition();
        }else if(t instanceof StavkaTakmicenja){
            query="SELECT * FROM "+t.getJoinCondition();
        }else if(t instanceof Sala){
            query="SELECT * FROM "+t.getJoinCondition();
        }else{
            query="SELECT * FROM "+t.getTableName();
        }
        Connection conn=DbConnectionFactory.getInstance().getConnection();
        System.out.println(query);
            Statement s=conn.createStatement();
            ResultSet rs=s.executeQuery(query);
            lista=t.getList(rs);
            s.close();
            rs.close();
        
        return lista;
    }

    @Override
    public long add(OpstaDomenskaKlasa t) throws Exception {
        long id=0l;
        String query="INSERT INTO "+t.getTableName()+" ("+t.getColumnsForInsert()+") VALUES ("+t.getValuesForInsert()+")";
        System.out.println(query);
        Connection conn=DbConnectionFactory.getInstance().getConnection();
        Statement s=conn.createStatement();
        if(t instanceof Sala){
            s.execute(query);
            return 1;
        }else{
        s.execute(query, Statement.RETURN_GENERATED_KEYS);
        ResultSet rs=s.getGeneratedKeys();
        while(rs.next()){
            id=rs.getLong(1);
        }
        return id;
        }
    }

    @Override
    public boolean edit(OpstaDomenskaKlasa t) throws Exception {
        String query="UPDATE "+t.getTableName()+" SET "+t.getValueForUpdate()+" WHERE "+t.getConditionForUpdate();
        Connection conn=DbConnectionFactory.getInstance().getConnection();
        System.out.println(query);
        Statement s=conn.createStatement();
        int b=s.executeUpdate(query);
        s.close();
        if(b!=0){
            return true;
        }else{
            return false;
        }
        
    }

    @Override
    public boolean delete(OpstaDomenskaKlasa t, OpstaDomenskaKlasa t2, String str) throws Exception {
        String query="DELETE FROM "+t.getTableName()+" WHERE "+t.getConditionForDelete(t2,str);
        System.out.println(query);
        Connection conn=DbConnectionFactory.getInstance().getConnection();
        Statement s=conn.createStatement();
        int i=s.executeUpdate(query);
        s.close();
        return true;
    }

    @Override
    public List<OpstaDomenskaKlasa> getByODK(OpstaDomenskaKlasa t,OpstaDomenskaKlasa t2, String tip) throws Exception {
        List<OpstaDomenskaKlasa> lista=new ArrayList<>();
        String query="";
        if(t instanceof Ucenik){
            query="SELECT * FROM "+t.getJoinCondition()+" WHERE "+t.getConditionForFind(tip,t2);
        }else if(t instanceof Takmicenje){
            query="SELECT * FROM "+t.getJoinCondition()+" WHERE "+t.getConditionForFind(tip, t2);
        }else if(t instanceof Sala){
            query="SELECT * FROM "+t.getJoinCondition()+" WHERE "+t.getConditionForFind("", t2);
        }else if(t instanceof StavkaTakmicenja){
            query="SELECT * FROM "+t.getJoinCondition()+" WHERE "+t.getConditionForFind(tip, t2);
        }else if(t instanceof StavkaStavkeTakmicenja){
            query="SELECT * FROM "+t.getJoinCondition()+" WHERE "+t.getConditionForFind(tip, t2);
        }else{
            query="SELECT * FROM "+t.getTableName()+" WHERE "+t.getConditionForFind(tip,null);
        }
        System.out.println(query);
        Connection conn=DbConnectionFactory.getInstance().getConnection();
        Statement s=conn.createStatement();
        ResultSet rs=s.executeQuery(query);
        lista=t.getList(rs);
        s.close();
        rs.close();
        return lista;
    }

    @Override
    public Object login(OpstaDomenskaKlasa t) throws Exception {
        String query="SELECT * FROM "+t.getTableName()+" WHERE "+t.getCondition();
        Connection conn=DbConnectionFactory.getInstance().getConnection();
        try{
        Statement s=conn.createStatement();
        ResultSet rs=s.executeQuery(query);
        OpstaDomenskaKlasa odo=null;
        while(rs.next()){
            odo=t.getObject(rs);
        }
        s.close();
        rs.close();
        return ((Nastavnik)odo);
        }catch(Exception exc){
            exc.printStackTrace();
        }
        return null;
    }
    
}
