##PATRONES APLICADOS

1. Observer
    Se utiliza para notificar cambios importantes en el sistema
    por ejemplo: cuando se agrega o elimina algun producto del carrito y se actualiza automaticamente el total

2. Decorator
    Permite agregar dinamicamente caracteristicas adicionales a los productos sin modificar la clase base
    por ejemplo: cuando se prepara como regalo, se agrega garantia o algun descuento

3. Facade 
    Encapsula el proceso de checkout en una interfaz simple:
    por ejemplo las clases: revision del carrito, aplicacion de descuentos, cobro del total, generacion de orden
    y el envio del recivo

4. Singleton
    Se utiliza para registrar eventos globales del sistema.
    y se garantiza que solo exista una instancia de logger durante toda la ejecucion.

##DIAGRAMA DE CLASES

Product 


##COMO EJECUTAR EL PROYECTO

1. Clonamos el repositorio con git clone <link>
2. ingresamos a la carpeta cd tiendaonline
3. compilamos con maven: mvn clean install
4. Ejecutamos: mvn sparing-boot:run

##¿Cuál fue el patrón más difícil de aplicar en este contexto y por qué?

    El Decorator fue el mas complejo, por que producto podia tener multiples caracteristicas adicionales, como
    la envoltura, la garantia o el descuento que se deberia de aplicar de manera dinamica y encadenada, y que nuestro
    calculo sea correcto del precio total.

##¿Cómo se relacionan entre sí los patrones utilizados en tu diseño?
    
    Se relacionan de la siguiente manera:
    Observer: notifica automaticamente los cambios en el carrito o inventario.
    Decorator: permite personalizar productos con caracteristicas adicionales, como el descuento.
    Facade: Simplifica el proceso del checkout, encapsulando la logica del carrito, como los descuentos y
    la generacion de los recivos
    Singleto: registra eventos globales como las compras realizadas o alertas.
