package com.feria.modelos;


public class Producto {


    public String nombre;
    public double precio;
    public int stock;
    public String categoriaProducto;  // duplicado con la categoría del emprendedor
    public String emprendedorId;      // referencia inconsistente

    public Producto(String nombre, double precio, int stock, String categoriaProd, String empId) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoriaProducto = categoriaProd;
        this.emprendedorId = empId;
    }


    public double valorTotal() {
        return precio * stock;
    }


    public String mostrar() {
        return nombre + " - $" + precio + " (stock: " + stock + ")";
    }


    public boolean hayStockBajo() {
        return stock < 5;
    }

    public void reducirStock(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad a reducir no puede ser negativa");
        }
        this.stock -= cantidad;
    }

    public int getStock() {
        return stock;
    }
}