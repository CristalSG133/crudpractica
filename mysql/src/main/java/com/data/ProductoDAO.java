/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.data;

import com.data.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    private final conexion miConexion = new conexion();

    // CONSULTAR
    public List<Producto> consultar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT idProducto, nombre, precio, cantidad FROM productos ORDER BY idProducto;";

        try {
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("idProducto"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setCantidad(rs.getInt("cantidad"));
                lista.add(p);
            }
        } catch (Exception ex) {
            System.out.println("Error al consultar productos: " + ex.toString());
        }

        return lista;
    }

    // GUARDAR
    public boolean guardar(Producto producto) {
        String sql = "INSERT INTO productos (nombre, precio, cantidad) VALUES (?, ?, ?);";

        try {
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getCantidad());
            ps.executeUpdate();
            return ps.executeUpdate()> 0;
        } catch (SQLException ex) {
            System.out.println("Exception al guardar producto: " + ex.toString());
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Producto producto) {
        String sql = "UPDATE productos SET nombre = ?, precio = ?, cantidad = ? WHERE idProducto = ?;";

        try {
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getCantidad());
            ps.setInt(4, producto.getIdProducto());
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.out.println("Exception al actualizar producto: " + ex.toString());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminar(int idProducto) {
        String sql = "DELETE FROM productos WHERE idProducto = ?;";

        try {
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idProducto);
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.out.println("Exception al eliminar producto: " + ex.toString());
            return false;
        }
    }
}
