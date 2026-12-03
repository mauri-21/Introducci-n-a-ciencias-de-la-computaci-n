public class Ticket {
    private Producto producto1;
    private Producto producto2;
    private double totalTicket;
    private double dineroRecibido;
    private double cambio;

    public Ticket(Producto producto1, Producto producto2, double dineroRecibido){
        this.producto1 = producto1;
        this.producto2 = producto2;
        this.dineroRecibido = dineroRecibido;
        calcular();
    }

    // Métodos de acceso
    public Producto getProducto1() {
        return producto1;
    }

    public Producto getProducto2() {
        return producto2;
    }
    
    public double getTotalTicket() {
        return totalTicket;
    }
    
    public double getDineroRecibido() {
        return dineroRecibido;
    }
    
    public double getCambio() {
        return cambio;
    }

    // Metodos mutantes
    public void setProducto1(Producto producto1) {
        this.producto1 = producto1;
        calcular();
    }

    public void setProducto2(Producto producto2) {
        this.producto2 = producto2;
        calcular();
    }
    
    public void setDineroRecibido(double dinero) {
        this.dineroRecibido = dinero;
        calcular();
    }

    // Método auxiliar
    public void calcular() {
        this.totalTicket = producto1.getPrecio() + producto2.getPrecio();
        this.cambio = dineroRecibido - totalTicket;
    }

    @Override
    public String toString(){
        return "Ticket de compra" + "\n" +
                "\n" +
                "Productos:" + "\n" +
                "-" + producto1.getNombre() + " $" + producto1.getPrecio() + "\n" +
                "-" + producto2.getNombre() + " $" + producto2.getPrecio() + "\n" +
                "\n" +
                "Total: $" + totalTicket + "\n" +
                "Dinero recibido: $" + dineroRecibido + "\n" +
                "Cambio: $" + cambio + "\n" +
                "\n" +
                "Gracias por visitarnos, vuelva pronto" + "\n";
    }
}
