package modelo;

public class Cliente {

    private String nombre;
    private String direccion;
    private String telefono;

    //CONSTRUCTOR
    public Cliente(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    //Metodo GET
    public String getnombre() {
        return nombre;
    }

    public String getdireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    //Metodo SET
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setdireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    //Metodo para mostrar informacion
    public void mostrarInformacion() {
        System.out.println("Nombre:" + nombre);
        System.out.println("Direccion:" + direccion);
        System.out.println("Numero de Telefono:" + telefono);
    }

}
