package main;
import model.*;
public class Main {
	public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Cristiano Ronaldo", "ElBicho@gmail.com", "981293045");
        Cliente cliente2 = new Cliente("Lukas Podolski", "Podolski@gmail.com", "777666555");

        Repartidor repartidor1 = new Repartidor("Rodrigo Via", "RodriVia@gmail.com", "888777666", "Centro",EstadoRepartidor.DISPONIBLE);
        Repartidor repartidor2 = new Repartidor("Guillermo Gonzalez", "Guille@gmail.com", "222111999", "Rosales",EstadoRepartidor.OCUPADO);
        Repartidor repartidor3 = new Repartidor("Sergio Pallin","Pallin@gmail.com","333344666","Labañou",EstadoRepartidor.OCUPADO);
        
        Producto lentejas = new Producto("Lentejas", 6.00, CategoriaProducto.COMIDA);
        Producto agua = new Producto("Agua", 1.00, CategoriaProducto.BEBIDA);
        Producto coulant = new Producto("Coulant", 4.50, CategoriaProducto.POSTRE);
        Producto utensilios = new Producto("Utensilios", 1.00, CategoriaProducto.OTRO);
        Producto arroz= new Producto("Arroz",2.00, CategoriaProducto.COMIDA);

        System.out.println("Ahí va el Pedido1");
        Pedido pedido1 = cliente1.crearPedido();
        pedido1.agregarProducto(lentejas);
        pedido1.agregarProducto(agua);
        pedido1.agregarProducto(coulant);
        pedido1.agregarProducto(arroz);
        pedido1.agregarProducto(arroz);
        pedido1.agregarProducto(lentejas);

        System.out.println(pedido1);
        pedido1.asignarRepartidor(repartidor1);
        System.out.println(pedido1);
        System.out.println("Estado del repartidor1: " + repartidor1.getEstado());

        pedido1.entregarPedido();
        System.out.println(pedido1);
        System.out.println("Estado repartidor1 tras la entrega: " + repartidor1.getEstado());

        System.out.println("Ahí va el pedido 2");
        Pedido pedido2 = cliente2.crearPedido();
        pedido2.asignarRepartidor(repartidor3);

        System.out.println("Ahí va el pedido3");
        Pedido pedido3 = cliente2.crearPedido();
        pedido3.agregarProducto(utensilios);
        pedido3.asignarRepartidor(repartidor3);

        System.out.println("Ahí va el pedido 4");
        Pedido pedido4 = cliente1.crearPedido();
        pedido4.agregarProducto(agua);
        pedido4.agregarProducto(arroz);
        pedido4.entregarPedido();

        System.out.println("Resumen de los clientes");
        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println("Resumen de los repartidores");
        System.out.println(repartidor1);
        System.out.println(repartidor2);
        System.out.println(repartidor3);
    }
}
