/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padre;

/**
 *
 * @author USUARIO
 */
public class Vehiculo {
   /* declaramos los parametros o atributos que va tener vehiculo */
    private String fecha_fabricacion;
    private String vin_chasis;
    private String vin_motor;


/* creamos el costructor y validamos las atributos o parametros que declaramos*/
public Vehiculo(String fecha_fabricacion, String vin_chasis, String vin_motor){
    this.fecha_fabricacion = fecha_fabricacion;
    this.vin_chasis = vin_chasis;
    this.vin_motor = vin_motor;
     
}

/*aqui creamos el metodo de los atributos y retornamos y mostramos los atributos */
public String mostrarfecha(){
    return fecha_fabricacion;
}

public String mostrar_vin_chasis(){
    return vin_chasis;
}

public String mostrar_vin_motor(){
    return vin_motor;
}

}

