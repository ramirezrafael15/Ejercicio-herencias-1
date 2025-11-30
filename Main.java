//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int contador = 0;

    Tienda impresora = new Tienda("Impresora HP", 100, 21, 5); contador++;
    Tienda raton = new Tienda("Ratón Logitech"); contador ++;
    Tienda libro = new Tienda("Libro Java", 20, 4, 15); contador++;
    Tienda monitor = new Tienda("Monitor Asus", 200, 21, 30); contador++;


    System.out.println("\n Productos disponibles");
    System.out.println(impresora);
    System.out.println(raton);
    System.out.println(libro);
    System.out.println(monitor);
    System.out.println("Disponemos de " + contador + " productos");
    
    System.out.println("\n Con la llegada del Black Friday obtendrás un 10% de descuento en todos nuestros productos");
    Tienda.descuentoGlobal(10);

    System.out.println(impresora);
    System.out.println(raton);
    System.out.println(libro);
    System.out.println(monitor);

    System.out.println("\n El precio del ratón sube a 12€");
    raton.setprecio(12);
    System.out.println(raton);


}