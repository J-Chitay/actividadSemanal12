package com.tiendaonline;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.tiendaonline.models.*;
import com.tiendaonline.decorators.*;
import com.tiendaonline.facade.CheckoutFacade;
import com.tiendaonline.observers.Observer;

import java.util.Scanner;

@SpringBootApplication
public class TiendaonlineApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(TiendaonlineApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Cart cart = new Cart();
        Inventory inventory = new Inventory();

        // Observers
        Observer cartObserver = message -> System.out.println("[NOTIFICACION] " + message);
        Observer stockObserver = message -> System.out.println("[ALERTA STOCK] " + message);
        cart.addObserver(cartObserver);
        inventory.addObserver(stockObserver);

        // Productos
        Product p1 = new BasicProduct("Camiseta", 50);
        Product p2 = new BasicProduct("Pantalón", 80);
        Product p3 = new BasicProduct("Gorra", 30);

        inventory.addStock(p1, 10);
        inventory.addStock(p2, 5);
        inventory.addStock(p3, 8);

        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== TIENDA ONLINE =====");
            System.out.println("1. Listar productos");
            System.out.println("2. Agregar producto al carrito");
            System.out.println("3. Quitar producto del carrito");
            System.out.println("4. Aplicar decorador a producto del carrito");
            System.out.println("5. Ver total del carrito");
            System.out.println("6. Checkout");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("Productos disponibles:");
                    for (Product p : new Product[]{p1, p2, p3}) {
                        System.out.println("- " + p.getDescription() + " | Precio: Q" + p.getCost() +
                                " | Stock: " + inventory.getStock(p));
                    }
                    break;

                case 2:
                    System.out.print("Nombre del producto a agregar: ");
                    String nombreAgregar = sc.nextLine();
                    Product prodAgregar = buscarProducto(nombreAgregar, p1, p2, p3);
                    if (prodAgregar != null && inventory.getStock(prodAgregar) > 0) {
                        System.out.print("Cantidad: ");
                        int cantidad = sc.nextInt();
                        sc.nextLine();
                        cart.addProduct(prodAgregar, cantidad);
                        inventory.reduceStock(prodAgregar, cantidad);
                    } else {
                        System.out.println("Producto no encontrado o sin stock.");
                    }
                    break;

                case 3:
                    System.out.print("Nombre del producto a quitar: ");
                    String nombreQuitar = sc.nextLine();
                    Product prodQuitar = buscarProducto(nombreQuitar, p1, p2, p3);
                    if (prodQuitar != null) {
                        cart.removeProduct(prodQuitar);
                    } else {
                        System.out.println("Producto no encontrado en el carrito.");
                    }
                    break;

                case 4:
                    System.out.print("Nombre del producto a decorar: ");
                    String nombreDeco = sc.nextLine();
                    Product prodDeco = buscarProducto(nombreDeco, p1, p2, p3);
                    if (prodDeco != null) {
                        System.out.println("1. Para Regalo(+Q5.00)\n2. Garantia (+10%)\n3. Descuento (-15%)");
                        System.out.print("Selecciona decorador: ");
                        int deco = sc.nextInt();
                        sc.nextLine();
                        Product decorado = prodDeco;
                        switch (deco) {
                            case 1: decorado = new GiftWrapDecorator(prodDeco); break;
                            case 2: decorado = new WarrantyDecorator(prodDeco); break;
                            case 3: decorado = new DiscountDecorator(prodDeco, 15); break;
                            default: System.out.println("Opción inválida"); continue;
                        }
                        cart.addProduct(decorado, 1);
                        inventory.reduceStock(prodDeco, 1);
                    } else {
                        System.out.println("Producto no encontrado en el carrito.");
                    }
                    break;

                case 5:
                    System.out.println("Total del carrito: Q" + cart.getTotal());
                    break;

                case 6:
                    CheckoutFacade checkout = new CheckoutFacade(cart);
                    checkout.checkout();
                    break;

                case 0:
                    exit = true;
                    System.out.println("¡Gracias por visitar la tienda!");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }

    private Product buscarProducto(String nombre, Product... productos) {
        for (Product p : productos) {
            if (p.getDescription().equalsIgnoreCase(nombre)) return p;
        }
        return null;
    }
}
