/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
import padre.Vehiculo;
import hija.Automovil;

/**
 *
 * @author USUARIO
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Automovil auto1 = new Automovil(
            "2025-05-30", "CHS7542212", "MTR6543212111",
            "BMW", "AUDI R8", "100K"
        );
        
        
        System.out.println("informacion completa del Automovil");
        System.out.println("la fecha de fabricacion:"+ auto1.mostrarfecha());        
        System.out.println("el vin del chasis:"+ auto1.mostrar_vin_chasis());
        System.out.println("el vin del motor:"+ auto1.mostrar_vin_motor());
        System.out.println("la marca del auto:"+auto1.mostrar_marca());
        System.out.println("el modelo del auto:"+auto1.mostrar_modelo());
        System.out.println("el precio del auto:"+auto1.mostrar_precio());

    }
}
