package org.karamon.java.jdbc.productos.features.domain.repositorio;

import org.karamon.java.jdbc.productos.features.domain.modelo.Producto;
import org.karamon.java.jdbc.productos.features.util.ConnectionDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioImpl implements Repositorio<Producto> {
    private Connection getConnection() throws SQLException {
        return ConnectionDataBase.getInstance();
    }

    @Override
    public List<Producto> listar() {
        List<Producto> productoList = new ArrayList<>();
        try (Statement stmt = getConnection().createStatement();
             ResultSet rst = stmt.executeQuery("SELECT * FROM productos")) {

            while (rst.next()) {
                Producto producto = crearProducto(rst);
                productoList.add(producto);
            }
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return productoList;
    }

    @Override
    public Producto porId(Long id) {
        Producto producto = null;
        try (PreparedStatement stmt = getConnection().prepareStatement("SELECT * FROM productos WHERE id=?")) {
            stmt.setLong(1, id);
            try (ResultSet rst = stmt.executeQuery()) {
                if (rst.next()) {
                    producto = crearProducto(rst);
                }
            }

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return producto;
    }

    @Override
    public void guardar(Producto producto) {
        String sqlInsertUpdate;
        if (producto.getId() != null && producto.getId() > 0) {
            sqlInsertUpdate = "UPDATE productos SET nombre=?, precio=? WHERE id=?";
        } else {
            sqlInsertUpdate = "INSERT INTO productos(nombre,precio,fecha_registro) VALUES(?,?,?)";
        }
        try (PreparedStatement stmt = getConnection().prepareStatement(sqlInsertUpdate)) {
            stmt.setString(1, producto.getNombre());
            stmt.setLong(2, producto.getPrecio());
            if (producto.getId() != null && producto.getId() > 0) {
                stmt.setLong(3, producto.getId());
            } else {
                stmt.setDate(3, new Date(producto.getFechaRegistro().getTime()));
            }
            stmt.executeUpdate();

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    @Override
    public void eliminar(Long id) {

        try(PreparedStatement stmt = getConnection().prepareStatement("DELETE FROM productos WHERE id=?")) {
            stmt.setLong(1,id);
            stmt.executeUpdate();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }

    }

    private static Producto crearProducto(ResultSet rst) throws SQLException {
        Producto producto = new Producto();
        producto.setId(rst.getLong("id"));
        producto.setNombre(rst.getString("nombre"));
        producto.setPrecio(rst.getInt("precio"));
        producto.setFechaRegistro(rst.getDate("fecha_registro"));
        return producto;
    }
}
