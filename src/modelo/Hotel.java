package modelo;

public class Hotel {

    private String nombre;
    private int estrellas;
    //RELACION 
    private Habitacion[] habitaciones;
    private int cantidadHabitaciones;

    //MÉTODOS
    public Hotel(String nombre, int estrellas) {
        this.nombre = nombre;
        this.estrellas = estrellas;

        //crear Objeto
        this.habitaciones = new Habitacion[20];
        this.cantidadHabitaciones = 0;
    }

    //para que habitaciones se agreguen al array
    public void agregarHabitacion(Habitacion habitacion) {
        if (cantidadHabitaciones < habitaciones.length) {
            habitaciones[cantidadHabitaciones] = habitacion;
            cantidadHabitaciones++;

        } else {
            System.out.println("no puede agregar más habitaciones");
        }
    }

    //Metodo GET
    public String getnombre() {
        return nombre;
    }

    public int getestrellas() {
        return estrellas;
    }

    public Habitacion[] gethabitaciones() {
        return habitaciones;
    }

    public int getcantidadHabitaciones() {
        return cantidadHabitaciones;
    }

    //Metodo SET
    public void setnombre(String nombre) {
        this.nombre = nombre;
    }

    public void setestrellas(int estrellas) {
        this.estrellas = estrellas;
    }

    public void sethabitaciones(Habitacion[] habitaciones) {
        this.habitaciones = habitaciones;
    }

    public void setcantidadHabitaciones(int cantidadHabitaciones) {
        if (cantidadHabitaciones <= 0) {
            System.out.println("Error: La cantidad de habitaciones debe ser mayor a 0");
        }else{
            this.cantidadHabitaciones = cantidadHabitaciones;
        }
    }

    //Metodo para mostrar la informacion del Hotel
    public void mostrarInformacion() {
        System.out.println("Hotel:" + nombre);
        System.out.println("Numero de estrellas:" + estrellas);
        System.out.println("Habitaciones disponibles:" + cantidadHabitaciones);
    }

}
