package Modelo;

public class Cliente {
    //Atributos
    private String nombreCliente;
    private String direccionCliente;
    private String telefonoCliente;
    
    //Metodos
    //Metodo Constructor
    public Cliente(String nomCliente, String dirCliente, String telCliente) {
        this.nombreCliente = nomCliente;
        this.direccionCliente = dirCliente;
        this.telefonoCliente = telCliente;
    }
    
    //Metodo get y set
    
    //Metodo get
    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }
    
    //Metodo set
    public void setNombreCliente(String nomCliente) {
        this.nombreCliente = nomCliente;
    }

    public void setDireccionCliente(String dirCliente) {
        this.direccionCliente = dirCliente;
    }

    public void setTelefonoCliente(String telCliente) {
        this.telefonoCliente = telCliente;
    }
    
    //Metodos Clave
    public void mostrarInfoCliente(){
        System.out.println("Nombre del Cliente: " + getNombreCliente());
        System.out.println("Direccion del Cliente: " + getDireccionCliente());
        System.out.println("Telefono del Cliente: " + getTelefonoCliente());
    }
}
