package modelo;

public class Habitacion {

    //atributos
    private int noHabitacion;
    private double tarifa;
    private String foto;

    //MÉTODOS
    public Habitacion(int noHabitacion, double tarifa, String foto) {
        this.noHabitacion = noHabitacion;
        this.tarifa = tarifa;
        this.foto = foto;
    }

    //Metodo GET
    public int getnoHabitacion() {
        return noHabitacion;
    }

    public double getTarifa() {
        return tarifa;
    }

    public String getfoto() {
        return foto;
    }
    
    //Metodo SET
    public void setnoHabitacion(int noHabitacion){
        this.noHabitacion = noHabitacion;
    }
    public void setTarifa(double tarifa){
        this.tarifa = tarifa;
    }
    public void setfoto(String foto){
        this.foto = foto;
    }
    
    //Metodo para mostrar la informacion
    public void mostrarInformacion() {
        System.out.println("Numero de habitacion:" + noHabitacion);
        System.out.println("Tarifa:" + tarifa);
        System.out.println("Foto" + foto);
    }
}
