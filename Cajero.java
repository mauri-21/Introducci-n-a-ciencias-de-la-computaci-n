public class Cajero {
        public static void main(String[] args) {
        Producto p1 = new Producto("leche", 4, 48);
        Producto p2 = new Producto("celular", 2, 30000);

        // Pruebas
        Producto p3 = new Producto("", 1, 99999);
        Producto p4 = new Producto("       ", 1, 99999);
        Producto p5 = new Producto("laptop", 2, -99);
        Producto p6 = new Producto("laptop", 2, 0);
        Producto p7 = new Producto("Playera de manga corta", 1, 499);
        Producto p8 = new Producto("GTA6", 2, 1879);
        Producto p9 = new Producto("Papel higienico", 3, 899);
        Producto p10 = new Producto("100g jamón", 4, 399);
        Producto p11 = new Producto("balón de fútbol", 5, 199);
        
        Ticket ticket1 = new Ticket(p1, p2, 30500);
        
        System.out.println(ticket1);

        System.out.println("Nombre no válido:\n");
        System.out.println(p3.getNombre() + "\n" + p4.getNombre() + "\n");
        System.out.println("Precio menor o igual a 0:\n");
        System.out.println(p5.getPrecio() + "\n" + p6.getPrecio() + "\n");
        System.out.println("Uno de cada departamento:\n");
        System.out.println(p7 + "\n" + p8 + "\n" + p9 + "\n" + p10 + "\n" + p11);
    }
}