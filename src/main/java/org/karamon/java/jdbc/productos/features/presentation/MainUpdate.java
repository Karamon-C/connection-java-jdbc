package org.karamon.java.jdbc.productos.features.presentation;

import org.karamon.java.jdbc.productos.features.domain.modelo.Producto;
import org.karamon.java.jdbc.productos.features.domain.repositorio.ProductoRepositorioImpl;
import org.karamon.java.jdbc.productos.features.domain.repositorio.Repositorio;
import org.karamon.java.jdbc.productos.features.util.ConnectionDataBase;

import java.sql.Connection;
import java.sql.SQLException;

public class MainUpdate {
    public static void main(String[] args) {
        try(Connection connection = ConnectionDataBase.getInstance()) {
            Repositorio<Producto> productoRepositorio = new ProductoRepositorioImpl();
            System.out.println("=========== LISTADO COMPLETO ===========");
            productoRepositorio.listar().forEach(System.out::println);
            System.out.println("=========== LISTAR POR ID ===========");
            System.out.println( productoRepositorio.porId(2L));
            Producto producto = new Producto();
            producto.setNombre("Teclado mecánico");
            producto.setId(5L);
            producto.setPrecio(800);
            productoRepositorio.guardar(producto);
            System.out.println("=========== LISTAR TRAS ACTUALIZAR ===========");
            productoRepositorio.listar().forEach(System.out::println);
        }catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
    }
}
