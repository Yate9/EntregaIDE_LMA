package model;

import java.util.ArrayList;
import java.util.List;

public class Repartidor extends Usuario {
    private String zonaReparto;
    private EstadoRepartidor estado;
    private List<Pedido> pedidos;

    public Repartidor(String nombre, String email, String telefono, String zonaReparto, EstadoRepartidor estado) {
        super(nombre, email, telefono);
        this.zonaReparto = zonaReparto;
        this.estado = EstadoRepartidor.DISPONIBLE;
        this.pedidos = new ArrayList<>();
    }

    public boolean isDisponible() {
        return estado == EstadoRepartidor.DISPONIBLE;
    }

    public void setOcupado() { 
    	this.estado = EstadoRepartidor.OCUPADO; 
    	}
    public void setDisponible() { 
    	this.estado = EstadoRepartidor.DISPONIBLE; 
    }

    public String getZonaReparto() { 
    	return zonaReparto; 
    }
    public void setZonaReparto(String zonaReparto) { 
    	this.zonaReparto = zonaReparto; 
    }

    public EstadoRepartidor getEstado() {
    	return estado; 
    }

    public List<Pedido> getPedidos() { 
    	return pedidos; 
    }
    public void addPedido(Pedido pedido) { 
    	pedidos.add(pedido); 
    }

    @Override
    public String toString() {
        return super.toString() + "La Zona: " + zonaReparto + " tiene de estado" + estado;
    }
}
