package Modelo;

public class Reservacion {
    //Atributos
    private String fechaEntrada;
    private int cantDias;
    
    //Relaciones
    private Cliente clientes;
    private Habitacion habitaciones;
    private int cantReservaciones = 0;
    
    //Metodos
    //Metodo Constructor
    public Reservacion(String fecEntrada, int cDias, Cliente cliente, Habitacion habitacion) {
        this.fechaEntrada = fecEntrada;
        this.cantDias = cDias;
        this.clientes = cliente;
        this.habitaciones = habitacion;
        cantReservaciones++;
    }
    
    //Metodos get y set
    
    //Metodo get
    public String getFechaEntrada() {
        return fechaEntrada;
    }

    public int getCantDias() {
        return cantDias;
    }

    public Cliente getClientes() {
        return clientes;
    }

    public Habitacion getHabitaciones() {
        return habitaciones;
    }

    public int getCantReservaciones() {
        return cantReservaciones;
    }
    
    //Metodo set
    public void setFechaEntrada(String fecEntrada) {
        this.fechaEntrada = fecEntrada;
    }

    public void setCantDias(int cDias) {
        this.cantDias = cDias;
    }

    public void setClientes(Cliente cliente) {
        this.clientes = cliente;
    }

    public void setHabitaciones(Habitacion habitacion) {
        this.habitaciones = habitacion;
    }

    public void setCantReservaciones(int cantReservaciones) {
        this.cantReservaciones = cantReservaciones;
    }
    
    //Metodos Clave
    public void mostrarInfoReservacion(){
        System.out.println("Fecha de Entrada: " + getFechaEntrada());
        System.out.println("Cantidad de Dias: " + getCantDias());
        clientes.mostrarInfoCliente();
        habitaciones.mostrarInfoHabitacion();
    }
}
