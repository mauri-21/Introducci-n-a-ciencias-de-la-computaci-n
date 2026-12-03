public class Departamento {
    private String[] departamentos;

    // Constructor
    public Departamento() {
        departamentos = new String[] {
            "Ropa",
            "Electrónica y tecnología",
            "Higiene y cuidado personal",
            "Alimentos"
        };
    }

    public String obtenerDepartamento(int indice) {
        if (indice >= 0 && indice < departamentos.length) {
            return departamentos[indice];
        }
        return "Departamento desconocido";
    }
}