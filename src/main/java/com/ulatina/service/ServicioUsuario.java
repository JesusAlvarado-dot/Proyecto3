package com.ulatina.service;

import com.ulatina.data.Usuario;
import java.sql.*;

public class ServicioUsuario extends Servicio {

    public Usuario obtenerPorUsername(String username){
        PreparedStatement ps=null; ResultSet rs=null;
        try{
            conectarBD();
            ps = getConexion().prepareStatement("SELECT * FROM usuarios WHERE username=?");
            ps.setString(1, username);
            rs = ps.executeQuery();
            if(rs.next()){
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRol(rs.getString("rol"));
                Object idc = rs.getObject("idCliente");
                u.setIdCliente(idc==null? null : (Integer)idc);
                return u;
            }
        }catch(Exception e){ e.printStackTrace();
        }finally{ cerrarResultSet(rs); cerrarPreparedStatement(ps); cerrarConexion(); }
        return null;
    }
}
