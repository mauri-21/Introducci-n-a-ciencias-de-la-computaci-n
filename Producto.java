public class Producto {
    private String nombre;
    private String departamento;
    private double precio;
    private static final int OPCION_ROPA = 1;
    private static final int OPCION_ELECTRONICA = 2;
    private static final int OPCION_HIGIENE = 3;
    private static final int OPCION_ALIMENTOS = 4;
    private static final int OPCION_DESCONOCIDA = 5;
    
    public Producto(String nombre, int dep, double precio) {
        this.nombre = validarNombre(nombre);
        this.departamento = determinaDepartamento(dep);
        this.precio = validarPrecio(precio);
    }
    
    // Métodos de acceso
    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public double getPrecio() {
        return precio;
    }

    // Métodos mutantes
    public void setNombre(String nombre) {
        this.nombre = validarNombre(nombre);
    }

    public void setDepartamento(int dep) {
        this.departamento = determinaDepartamento(dep);
    }

    public void setPrecio(double precio) {
        this.precio = validarPrecio(precio);
    }

    // Métodos auxiliares
    private String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().equals("")) {
                nombre = "Producto desconocido";
            }

        return nombre;
    }

    private double validarPrecio(double precio) {
        if (precio<=0) {
            return 100.0;
        }
        else {
            return precio;
        }
    }

    private String determinaDepartamento(int dep) {
        switch(dep) {
            case OPCION_ROPA : 
                return "Ropa";
            case OPCION_ELECTRONICA : 
                return "Electrónica y tecnología";
            case OPCION_HIGIENE :
                return "Higiene y cuidado personal";
            case OPCION_ALIMENTOS : 
                return "Alimentos";
            case OPCION_DESCONOCIDA :
                return "Departamento desconocido";
            default :
                return "Departamento desconocido";
        }
    }

    @Override
    public String toString() {
        return "Nombre del producto: " + nombre + "\n" +
                "Departamento: " + departamento + "\n" +
                "Precio: $" + precio + "\n";
    }
}