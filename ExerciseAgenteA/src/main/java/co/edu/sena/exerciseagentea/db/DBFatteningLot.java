/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.db;

import co.edu.sena.exerciseagentea.model.FatteningLot;
import co.edu.sena.exerciseagentea.model.Line;
import co.edu.sena.exerciseagentea.model.Shed;
import co.edu.sena.exerciseagentea.utils.MessageUtils;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Fecha: 03/12/2026
 * @author afescobar
 * Objetivo: clase para conexion a tabla fattening_lot
 */
public class DBFatteningLot extends DBConnection{
    
    public void insert(FatteningLot fatteningLot)
    {
        try {
            connect();            
            String sql = "insert into fattening_lot values (null, ?,?,?,?,?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            int position = 0;
            ps.setString(++position, fatteningLot.getLotCode());
            ps.setString(++position, fatteningLot.getBirthdate());
            ps.setInt(++position, fatteningLot.getDensity());
            ps.setInt(++position, fatteningLot.getInitialNumber());
            ps.setInt(++position, fatteningLot.getFinalNumber());
            ps.setDouble(++position, fatteningLot.getInitialWeight());
            ps.setInt(++position, fatteningLot.getLine().getId());
            ps.setInt(++position, fatteningLot.getShed().getId());
            ps.executeUpdate();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al insertar el lote " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }
    
    public void update(FatteningLot fatteningLot)
    {
        try {
            connect();            
            String sql = "update fattening_lot set lot_code = ?, birthdate = ?, density = ?, " +
                            "initial_number = ?, final_number = ?, initial_weight = ?, line_id = ?, " +
                            "shed_id = ? where id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            int position = 0;
            ps.setString(++position, fatteningLot.getLotCode());
            ps.setString(++position, fatteningLot.getBirthdate());
            ps.setInt(++position, fatteningLot.getDensity());
            ps.setInt(++position, fatteningLot.getInitialNumber());
            ps.setInt(++position, fatteningLot.getFinalNumber());
            ps.setDouble(++position, fatteningLot.getInitialWeight());
            ps.setInt(++position, fatteningLot.getLine().getId());
            ps.setInt(++position, fatteningLot.getShed().getId());     
            ps.setInt(++position, fatteningLot.getId());      
            ps.executeUpdate();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al modificar el lote " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }
    
    public void delete(int id)
    {
        try {
            connect();            
            String sql = "delete from fattening_lot where id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);            
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al eliminar el lote " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
    }
    
    public List<FatteningLot> findAll()
    {
        List<FatteningLot> result = new ArrayList<>();
        try {
            connect();
            String query = "select * from fattening_lot, line, shed " + 
                            "where fattening_lot.shed_id = shed.id and fattening_lot.line_id = line.id";
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            
            while(resultSet.next())
            {
                //FKs
                Line line = new Line(resultSet.getInt(10), resultSet.getString("name"));
                Shed shed = new Shed(resultSet.getInt(12),resultSet.getInt("number"), resultSet.getString("status"));
                
                FatteningLot fatteningLot = new FatteningLot();
                fatteningLot.setId(resultSet.getInt("id"));
                fatteningLot.setLotCode(resultSet.getString("lot_code"));
                fatteningLot.setBirthdate(resultSet.getString("birthdate")); 
                fatteningLot.setDensity(resultSet.getInt("density"));        
                fatteningLot.setFinalNumber(resultSet.getInt("final_number")); 
                fatteningLot.setInitialNumber(resultSet.getInt("initial_number")); 
                fatteningLot.setInitialWeight(resultSet.getDouble("initial_weight")); 
                fatteningLot.setLine(line);
                fatteningLot.setShed(shed);
                result.add(fatteningLot);
            }
            
            resultSet.close();
            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar los lotes " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
        
        return result;
    }
    
    public FatteningLot find(int id)
    {
        FatteningLot fatteningLot = null;
        try {
            connect();
            String query = "select * from fattening_lot, line, shed " + 
                            "where fattening_lot.shed_id = shed.id and fattening_lot.line_id = line.id "+
                            " and fattening_lot.id = ?";
            PreparedStatement ps = connection.prepareCall(query);
            ps.setInt(1, id);
            ResultSet resultSet = ps.executeQuery();
            
            if(resultSet.next())
            {
                //FKs
                Line line = new Line(resultSet.getInt(10), resultSet.getString("name"));
                Shed shed = new Shed(resultSet.getInt(12),resultSet.getInt("number"), resultSet.getString("status"));
                
                fatteningLot = new FatteningLot();
                fatteningLot.setId(resultSet.getInt("id"));
                fatteningLot.setLotCode(resultSet.getString("lot_code"));
                fatteningLot.setBirthdate(resultSet.getString("birthdate")); 
                fatteningLot.setDensity(resultSet.getInt("density"));        
                fatteningLot.setFinalNumber(resultSet.getInt("final_number")); 
                fatteningLot.setInitialNumber(resultSet.getInt("initial_number")); 
                fatteningLot.setInitialWeight(resultSet.getDouble("initial_weight")); 
                fatteningLot.setLine(line);
                fatteningLot.setShed(shed);              
            }
            
            resultSet.close();
            ps.close();            
        } catch (SQLException e) {
            MessageUtils.getInstance().showError("Error al consultar el lote " + e.getMessage());
        }
        finally
        {
            disconnect();
        }
        
        return fatteningLot;
    }
    
    
    
}
