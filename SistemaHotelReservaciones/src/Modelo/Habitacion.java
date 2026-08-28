package Modelo;
public class Habitacion {
   //atributos
    private int numHabitacion;
    private double tarifaHabitacion;
    private String fotoHabitacion;
    
    //metodos
    //metodo constructor
    public Habitacion(int numHabitacion, double tarHabitacion, String fotHabitacion){
        //nHab, parametro 
        this.numHabitacion = numHabitacion;
        this.tarifaHabitacion = tarHabitacion;
        this.fotoHabitacion = fotHabitacion;
    }
    
    //Metodos get y set
    
    //Metodo get
    public int getNumHabitacion() {
        return numHabitacion;
    }

    public double getTarifaHabitacion() {
        return tarifaHabitacion;
    }

    public String getFotoHabitacion() {
        return fotoHabitacion;
    }
    
    //Metodo set
    public void setNumHabitacion(int numHabitacion) {
        this.numHabitacion = numHabitacion;
    }

    public void setTarifaHabitacion(double tarHabitacion) {
        this.tarifaHabitacion = tarHabitacion;
    }

    public void setFotoHabitacion(String fotHabitacion) {
        this.fotoHabitacion = fotHabitacion;
    }
    
    //metodos clave
    public void mostrarInfoHabitacion(){
        System.out.println("Numero de Habitacion: " + getNumHabitacion());
        System.out.println("Precio por Noche: " + getTarifaHabitacion());
        System.out.println("Fotografía de la Habitacion: " + getFotoHabitacion());
    }
}
