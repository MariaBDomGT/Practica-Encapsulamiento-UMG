package app;
import Modelo.*;

public class SistemaHotelReservaciones {
    public static void main(String[] args) {
        //Creando Objetos (Hotel y Habitacion)
        Hotel hotel1 = new Hotel("Hotel Mirador Colonial", 4);
        Habitacion habitacion1 = new Habitacion(301, 300, "Habitacion301.jpg");
        Habitacion habitacion2 = new Habitacion(302, 350, "Habitacion302.jpg");
        
        //Agregando Habitaciones al Hotel
        hotel1.agregarHabitacion(habitacion1);
        hotel1.agregarHabitacion(habitacion2);
        
        //Creando Objetos (Cliente y Reservacion)
        Cliente cliente1 = new Cliente("Carlos Merida", "San Marcos", "556859587");
        Reservacion reservacion1 = new Reservacion("08/08/2026", 2, cliente1, habitacion1);
        
        //Mostrando informacion 
        System.out.println("INFORMACION DEL HOTEL");
        System.out.println("---------------------");
        hotel1.mostrarInfoHotel();
        reservacion1.mostrarInfoReservacion();
    }
}
