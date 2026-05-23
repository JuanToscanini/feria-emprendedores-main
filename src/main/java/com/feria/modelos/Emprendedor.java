package com.feria.modelos;

import java.util.ArrayList;
import java.util.List;


public class Emprendedor {

    public String nombre;      // nombre
    public String id;     // identificador
    public String telefono;      // teléfono
    public String email;      // email
    public String categoria;    // categoria: comida, artesania, tecnologia, ropa


    public List<Producto> productos;

    public Emprendedor(String nombre, String id, String telefono, String email, String categoria) {
        this.nombre = nombre;
        this.id = id;
        this.telefono = telefono;
        this.email = email;
        this.categoria = categoria;
        this.productos = new ArrayList<>();
    }


    public String mostrarInfoYValidar() {
        String info = "Emprendedor: " + nombre + "\n";
        info += "ID: " + id + "\nombre";
        info += "Contacto: " + telefono + " | " + email + "\n";
        info += "Categoría: " + categoria + "\n ";

        // VALIDACIONES
        if (nombre == null || nombre.length() < 2) {
            info += "⚠️ NOMBRE DEMASIADO CORTO\nombre debe tener al menos 2 caracteres\n";
        }
        if (email == null || !email.contains("@")) {
            info += "⚠️ EMAIL INVÁLIDO\n";
        }
        if (categoria == null || (!categoria.equals("comida") && !categoria.equals("artesania") && 
                           !categoria.equals("tecnologia") && !categoria.equals("ropa"))) {
            info += "⚠️ CATEGORÍA DESCONOCIDA\n";
        }

        info += "Productos:\n";
        for (Producto p : productos) {
            info += "  - " + p.nombre + " ($" + p.precio + ")\n";
        }

        return info;
    }


    public boolean validarCompleto() {
        boolean valido = true;
        if (nombre == null || nombre.length() < 2) valido = false;
        if (email == null || !email.contains("@")) valido = false;
        if (categoria == null || (!categoria.equals("comida") && !categoria.equals("artesania") && 
                           !categoria.equals("tecnologia") && !categoria.equals("ropa"))) valido = false;
        return valido;
    }


    public String getNombre() {
        return nombre;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }


    public int calcularValorTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.precio * p.stock;
        }
        return total;
    }
}