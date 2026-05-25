package model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario {
    private List<Pedido> pedidos;
    private static int contadorId = 1;

    public Cliente(String nombre, String email, String telefono) {
        super(nombre, email, telefono);
        this.pedidos = new ArrayList<>();
    }

    public Pedido crearPedido() {
        Pedido pedido = new Pedido(contadorId++, this);
        pedidos.add(pedido);
        return pedido;
    }

    public List<Pedido> getPedidos() {
    	return pedidos; 
    	}

    @Override
    public String toString() {
        return super.toString() + "Numero de pedidos: " + pedidos.size();
    }
}
