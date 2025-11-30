public class Tienda {
   private String producto;
   private double precio;
   private double iva;
   private double descuento;

   private static int descuentoGlobal;

    public Tienda(String producto, double precio, double iva, double descuento) {
        this.producto = producto;
        this.precio = precio;
        this.iva = iva;
        this.descuento = descuento;
    }

    public Tienda(String producto) {
        this(producto, 10, 21, 0);
    }

    public static void descuentoGlobal(int i) {
        descuentoGlobal=i;
    }

    public double calcularPrecio(){ //Porque si esto lo meto donde tengo las otras varibles, me da error
        double mejorDescuento = Math.max(descuento, descuentoGlobal);
        double precioConDescuento = precio * (1 - mejorDescuento/100);
        double precioFinal = precioConDescuento * (1 + iva / 100);
        return precioFinal;
    }

    public String getProducto() {
        return producto;
    }

    public double getPrecio() {
        return precio;
    }

    public double getIva() {
        return iva;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setIva(double iva) {
        this.iva = iva;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }


    @Override
    public String toString() {
        return "Producto " + producto + " cuesta " + String.format("%.2f", calcularPrecio()) + "€";
    }

    public void setprecio(int i) {
        precio = i;
    }
}
