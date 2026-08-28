package modelo;

public class Reservacion {

    //La variable cliente para relacionarla la hago como un objeto
    private String fechaEntrada;
    private int cantidadDias;
    private Cliente cliente;
    private Habitacion habitacion;

    //Para llevar un control de las reservaciones
    private int cantidadReservaciones = 0;

    //CONSTRUCTOR
    public Reservacion(String fechaEntrada, int cantidadDias, Cliente cliente, Habitacion habitacion) {
        this.fechaEntrada = fechaEntrada;
        this.cantidadDias = cantidadDias;
        this.cliente = cliente;
        this.habitacion = habitacion;
        cantidadReservaciones++;
    }

    //Metodo GET
    public String getfechaEntrada() {
        return fechaEntrada;
    }

    public int getcantidadDias() {
        return cantidadDias;
    }

    public Cliente getcliente() {
        return cliente;
    }

    public Habitacion gethabitacion() {
        return habitacion;
    }

    public int getcantidadReservaciones() {
        return cantidadReservaciones;
    }

    //Metodo SET
    public void setfechaEntrada(String fechaEntrada) {
       if (fechaEntrada ==null){
           System.out.println("Error: La fecha de entrada no puede estar vacia");
       } else{ 
           this.fechaEntrada = fechaEntrada;
           System.out.println("Se ha registrado satisfactoriamente!");
       }
    }
      

    public void setcantidadDias(int cantidadDias) {
        if (cantidadDias <= 0) {
            System.out.println("Error: Los dias deben ser mayor a 0 ");
        } else {
            this.cantidadDias = cantidadDias;
            System.out.println("Registro satisfactorio!");
        }
    }

    public void setcliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void sethabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    public void setcantidadReservaciones(int cantidadReservaciones) {
        if (cantidadReservaciones <=0){
            System.out.println("Error: La cantidad de reservaciones debe ser mayor a 0 ");
        } else{ 
            this.cantidadReservaciones = cantidadReservaciones; 
            System.out.println("Registro satisfactorio!");
        }
    }

    //Metodo para mostrar la informacion de las reservaciones
    public void mostrarInformacion() {
        System.out.println("Fecha:" + fechaEntrada);
        System.out.println("Cantidad de dias:" + cantidadDias);
        cliente.mostrarInformacion();
        habitacion.mostrarInformacion();
    }
}
