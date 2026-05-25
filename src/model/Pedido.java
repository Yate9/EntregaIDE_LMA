package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private LocalDate fechaPedido;
    private EstadoPedido estado;
    private Cliente cliente;
    private Repartidor repartidor;
    private List<Producto> productos;

    public Pedido(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.fechaPedido = LocalDate.now();
        this.estado = EstadoPedido.PENDIENTE;
        this.productos = new ArrayList<>();
    }

    public boolean agregarProducto(Producto producto) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(producto.getNombre())) {
                System.out.println("El producto esta duplicado y no se puede añadir: " + producto.getNombre());
                return false;
            }
        }
        productos.add(producto);
        return true;
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public boolean asignarRepartidor(Repartidor repartidor) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos por lo que no se puede poner un repartidor.");
            return false;
        }
        if (!repartidor.isDisponible()) {
            System.out.println("El repartidor " + repartidor.getNombre() + " no esta disponible.");
            return false;
        }
        this.repartidor = repartidor;
        this.estado = EstadoPedido.EN_REPARTO;
        repartidor.setOcupado();
        repartidor.addPedido(this);
        return true;
    }

    public boolean entregarPedido() {
        if (estado != EstadoPedido.EN_REPARTO) {
            System.out.println("No se puede entregar en este momento el pedido no esta en reparto");
            return false;
        }
        this.estado = EstadoPedido.ENTREGADO;
        if (repartidor != null) {
            repartidor.setDisponible();
        }
        return true;
    }

    public boolean cancelarPedido() {
        if (estado == EstadoPedido.ENTREGADO) {
            System.out.println("No se puede cancelar un pedido que ya esta entregado.");
            return false;
        }
        this.estado = EstadoPedido.CANCELADO;
        if (repartidor != null) {
            repartidor.setDisponible();
        }
        return true;
    }

    public int getId() {
    	return id;
    	}
    public LocalDate getFechaPedido() {
    	return fechaPedido;
    	}
    public EstadoPedido getEstado() { 
    	return estado; 
    	}
    public Cliente getCliente() {
    	return cliente; 
    	}
    public Repartidor getRepartidor() { 
    	return repartidor;
    	}
    public List<Producto> getProductos() { 
    	return productos;
    	}
    

    @Override
    public String toString() {
        String rep = repartidor != null ? repartidor.getNombre() : "Sin poner";
        return "Pedido #" + id + " | " + estado + " | Cliente: " + cliente.getNombre()
                + " | Repartidor: " + rep + " | Total: " + calcularTotal() + "€";
    }
}