package Modelo;


public class Hotel {
    //atributos (variables para crear los objetos, estos son privados)
    private String nombreHotel;
    private int estrellasHotel;
    
    //relacion entre clases
    private Habitacion[] habitaciones;//haciendo referencia a la clase Habitacion
    private int cantHabitacion;
    
    //metodos (acciones o caracteristicas que realizan un objeto)
    //metodo constructor (lleva el mismo nombre de la clase)
    public Hotel (String nomHotel, int estrellasH){
        this.nombreHotel = nomHotel;//el atributo recibe lo que le envia el metodo
        this.estrellasHotel = estrellasH;
        
        this.habitaciones = new Habitacion[20];
        this.cantHabitacion = 0;
    }
    
    //Metodos get y set
    /*(Los metodos get y set son parte del encapsulamiento, el cual sirve para controlar y restringir
    el acceso al estado interno de un objeto)*/
    
    //Metodo get (permite obtener/consultar el valor actual de un atributo)
    public String getNombreHotel() {
        return nombreHotel;
    }

    public int getEstrellasHotel() {
        return estrellasHotel;
    }

    public Habitacion[] getHabitaciones() {
        return habitaciones;
    }

    public int getCantHabitacion() {
        return cantHabitacion;
    }
    
    //Metodo set (permite modificar/asignar un nuevo valor al atributo)
    public void setNombreHotel(String nomHotel) {
        this.nombreHotel = nomHotel;
    }

    public void setEstrellasHotel(int estrellasH) {
        this.estrellasHotel = estrellasH;
    }

    public void setHabitaciones(Habitacion[] habitacion) {
        this.habitaciones = habitacion;
    }

    public void setCantHabitacion(int cantHabitaciones) {
        this.cantHabitacion = cantHabitaciones;
    }
    
    //metodos clave (realizan acciones determinadas)
    public void agregarHabitacion(Habitacion habitacion){//agrendando una habitacion al hotel
        if(cantHabitacion < habitaciones.length){//si la cantidad de habitaciones es menor a las habitaciones ya existentes
            habitaciones[cantHabitacion] = habitacion;//se agrega la habitacion 
            cantHabitacion++;
        }
        else{
            System.out.println("No puede agregar mas habitaciones");
        }
    }
    
    public void mostrarInfoHotel(){//mostrando la informacion del hotels
        //System.out.println("Nombre del Hotel: " + nombreHotel); //sin encapsulamiento
        System.out.println("Nombre del Hotel: " + getNombreHotel());//con encapsulamientos
        
        System.out.println("Numero de Estrellas: " + getEstrellasHotel());
        System.out.println("Habitaciones Disponibles: " + getHabitaciones());
    }
}