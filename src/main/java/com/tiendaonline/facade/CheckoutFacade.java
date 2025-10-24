package com.tiendaonline.facade;
import com.tiendaonline.models.Cart;
import com.tiendaonline.singleton.AppLogger;

public class CheckoutFacade {
    private Cart cart;
    private AppLogger logger;

    public CheckoutFacade(Cart cart) {
        this.cart = cart;
        this.logger = AppLogger.getInstance();
    }

    public void checkout() {
        reviewCart();
        applyDiscounts();
        chargePayment();
        generateOrder();
        sendReceipt();
    }

    private void reviewCart() {
        System.out.println("Revisando carrito: Total Q" + cart.getTotal());
    }

    private void applyDiscounts() {
        System.out.println("Aplicando descuentos si aplica...");
    }

    private void chargePayment() {
        System.out.println("Cobro realizado exitosamente.");
    }

    private void generateOrder() {
        System.out.println("Orden generada correctamente.");
    }

    private void sendReceipt() {
        System.out.println("Recibo enviado al correo.");
        logger.log("Compra realizada. Total: Q" + cart.getTotal());
    }
}
