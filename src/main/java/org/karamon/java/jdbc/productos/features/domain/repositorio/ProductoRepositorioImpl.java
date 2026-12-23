package org.karamon.java.jdbc.productos.features.domain.repositorio;

import org.karamon.java.jdbc.productos.features.domain.modelo.Categoria;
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
        final String SQL = "SELECT p.*, c.nombre AS categoria FROM productos AS p " +
                "INNER JOIN categorias AS c ON (p.categoria_id=c.id)";
        try (Connection connection = getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rst = stmt.executeQuery(SQL)) {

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
        final String SQL = "SELECT p.*, c.nombre AS categoria " +
                "FROM productos AS p " +
                "INNER JOIN categorias AS c ON (p.categoria_id = c.id) " +
                "WHERE p.id = ?";
        try (Connection connection = getConnection();
             PreparedStatement stmt = connection.prepareStatement(SQL)) {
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
            sqlInsertUpdate = "UPDATE productos SET nombre=?, precio=?,categoria_id=? WHERE id=?";
        } else {
            sqlInsertUpdate = "INSERT INTO productos(nombre,precio,categoria_id,fecha_registro) VALUES(?,?,?,?)";
        }
        try (Connection connection = getConnection();
             PreparedStatement stmt = connection.prepareStatement(sqlInsertUpdate)) {
            stmt.setString(1, producto.getNombre());
            stmt.setLong(2, producto.getPrecio());
            stmt.setLong(3, producto.getCategoria().getId());
            if (producto.getId() != null && producto.getId() > 0) {
                stmt.setLong(4, producto.getId());
            } else {
                stmt.setDate(4, new Date(producto.getFechaRegistro().getTime()));
            }
            stmt.executeUpdate();

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    @Override
    public void eliminar(Long id) {
        final String SQL = "DELETE FROM productos WHERE id=?";
        try (Connection connection = getConnection();
             PreparedStatement stmt = connection.prepareStatement(SQL)) {
            stmt.setLong(1, id);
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
        Categoria categoria = new Categoria();
        categoria.setId(rst.getLong("categoria_id"));
        categoria.setNombre(rst.getString("categoria"));
        producto.setCategoria(categoria);
        return producto;
    }
}
