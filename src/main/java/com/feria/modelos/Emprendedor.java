package com.feria.modelos;

import java.util.ArrayList;
import java.util.List;
import com.feria.utils.Validadores;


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


    public String mostrarInfo() {
        String info = "Emprendedor: " + nombre + "\n";
        info += "ID: " + id + "\n";
        info += "Contacto: " + telefono + " | " + email + "\n";
        info += "Categoría: " + categoria + "\n ";

        if (!Validadores.validarEmprendedorCompleto(this)) {
            info += "⚠️ DATOS INCOMPLETOS O INVÁLIDOS\n";
        }

        info += "Productos:\n";
        for (Producto p : productos) {
            info += "  - " + p.nombre + " ($" + p.precio + ")\n";
        }

        return info;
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