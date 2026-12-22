package org.karamon.java.jdbc.productos.features.presentation;

import org.karamon.java.jdbc.productos.features.domain.modelo.Producto;
import org.karamon.java.jdbc.productos.features.domain.repositorio.ProductoRepositorioImpl;
import org.karamon.java.jdbc.productos.features.domain.repositorio.Repositorio;
import org.karamon.java.jdbc.productos.features.util.ConnectionDataBase;

import java.sql.*;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        try(Connection connection = ConnectionDataBase.getInstance()) {
            Repositorio<Producto> productoRepositorio = new ProductoRepositorioImpl();
            System.out.println("=========== LISTADO COMPLETO ===========");
            productoRepositorio.listar().forEach(System.out::println);
            System.out.println("=========== LISTAR POR ID ===========");
            System.out.println( productoRepositorio.porId(2L));

            Producto producto = new Producto();
            producto.setNombre("Teclado mecánico");
            producto.setPrecio(500);
            producto.setFechaRegistro(new Date());
            //productoRepositorio.guardar(producto);
            System.out.println("=========== LISTAR TRAS INSERTAR ===========");
            productoRepositorio.listar().forEach(System.out::println);
        }catch (SQLException sqlException){
            sqlException.printStackTrace();
        }
    }
}
