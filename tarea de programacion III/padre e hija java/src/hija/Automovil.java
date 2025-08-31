/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hija;
/* conectamos el padre con su hija*/
import padre.Vehiculo;
/**
 *
 * @author USUARIO
 */
/* aqui creamos una clase hija y extends indica que es una herencia*/
public class Automovil extends Vehiculo{
    private String marca;
    private String modelo;
    private String precio;

    /* aqui validamos los atributos hija y lo del atributo padre */ 
    public Automovil(String fecha_fabricacion, String vin_chasis, String vin_motor,
    String marca, String modelo, String precio) {
        super(fecha_fabricacion, vin_chasis, vin_motor);
        /* aqui los atributos almacenen o esperen los datos*/
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }

  public String mostrar_marca(){
      return marca;
  }
  
  public String mostrar_modelo (){
      return modelo;
}
      public String mostrar_precio(){
          return precio;
      }
      
  }
  

    

