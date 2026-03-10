package modelo;

import config.conexcion;
import java.sql.*;
import java.util.*;

public class estudianteDAO {
    conexcion cn = new conexcion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    
    public List<estudiante> listar() {
        List<estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                estudiante e = new estudiante();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setCarrera(rs.getString("carrera"));
                e.setEdad(rs.getInt("edad"));
                e.setImagen(rs.getString("imagen"));
                lista.add(e);
            }
        } catch (Exception ex) {
            System.out.println("Error listar: " + ex.getMessage());
        }
        return lista;
    }

    
    public void agregar(estudiante e) {
        String sql = "INSERT INTO estudiantes(nombre,carrera,edad,imagen) VALUES(?,?,?,?)";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getCarrera());
            ps.setInt(3, e.getEdad());
            ps.setString(4, e.getImagen());
            ps.executeUpdate();
        } catch (Exception ex) {
            System.out.println("Error agregar: " + ex.getMessage());
        }
    }

 
    public void actualizar(estudiante e) {
        String sql = "UPDATE estudiantes SET nombre=?, carrera=?, edad=?, imagen=? WHERE id=?";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getCarrera());
            ps.setInt(3, e.getEdad());
            ps.setString(4, e.getImagen());
            ps.setInt(5, e.getId());
            ps.executeUpdate();
        } catch (Exception ex) {
            System.out.println("Error actualizar: " + ex.getMessage());
        }
    }

    
    
    public void eliminar(int id) {
        String sql = "DELETE FROM estudiantes WHERE id=?";
        try {
            con = cn.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception ex) {
            System.out.println("Error eliminar: " + ex.getMessage());
        }
    }
    
    
    public estudiante buscarPorId(int id) {
    estudiante e = null;
    String sql = "SELECT * FROM estudiantes WHERE id=?";
    try {
        con = cn.getConexion();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        rs = ps.executeQuery();
        if (rs.next()) {
            e = new estudiante();
            e.setId(rs.getInt("id"));
            e.setNombre(rs.getString("nombre"));
            e.setCarrera(rs.getString("carrera"));
            e.setEdad(rs.getInt("edad"));
            e.setImagen(rs.getString("imagen"));
        }
    } catch (Exception ex) {
        System.out.println("Error buscarPorId: " + ex.getMessage());
    }
    return e;
}
    
}