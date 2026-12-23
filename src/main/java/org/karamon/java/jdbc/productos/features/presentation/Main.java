package org.karamon.java.jdbc.productos.features.presentation;

import org.karamon.java.jdbc.productos.features.domain.modelo.Categoria;
import org.karamon.java.jdbc.productos.features.domain.modelo.Producto;
import org.karamon.java.jdbc.productos.features.domain.repositorio.ProductoRepositorioImpl;
import org.karamon.java.jdbc.productos.features.domain.repositorio.Repositorio;

import java.sql.*;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

            Repositorio<Producto> productoRepositorio = new ProductoRepositorioImpl();
            System.out.println("=========== LISTADO COMPLETO ===========");
            productoRepositorio.listar().forEach(System.out::println);
            System.out.println("=========== LISTAR POR ID ===========");
            System.out.println( productoRepositorio.porId(2L));

            Producto producto = new Producto();
            producto.setNombre("Notebook Asus ROG");
            producto.setPrecio(2550);
            producto.setFechaRegistro(new Date());
            Categoria categoria = new Categoria();
            categoria.setId(3L);
            producto.setCategoria(categoria);
            productoRepositorio.guardar(producto);
            System.out.println("=========== LISTAR TRAS INSERTAR ===========");
            productoRepositorio.listar().forEach(System.out::println);

    }
}
