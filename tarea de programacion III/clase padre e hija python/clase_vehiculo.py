#aqui creeamos la clase vehiculo y le damos sus atributos con el costructor y el self seria el que ajunta la clase con los atributos entonces self esta diciendo chasis del veiculo etc con los demas#
class Vehiculo:
    def __init__(self, fecha_fabricacion, vin_chasis, vin_motor ):
        self.fecha_fabricacion = fecha_fabricacion
        self.vin_chasis = vin_chasis
        self.vin_motor = vin_motor

#aqui lo que hicimos fue creear las acciones en este caso metodos que van a tener los atributos del  (vehiculo(self)) que serian metodos y devolvimos en pocas palabras lo que hacemos es mostrar buscar los datos guardados en los que hicimos en el constructor.
    def mostrar_fecha(self):
        return self.fecha_fabricacion
    def mostrar_vin_chasis(self):
        return self.vin_chasis
    def mostrar_vin_motor(self):
        return self.vin_motor
    


# aqui heredamos los datos del padre a hija, primero la clase despues creamos el costructor de hija y despues pasamos los datos padre y tambien pasamos los de la hija despues llamamos al costructor padre para inicializar los atributos heredados y despues definimos los atributos de la hija.#
class Automovil(Vehiculo):
        def __init__(self,fecha_fabricacion, vin_chasis, vin_motor,marca, modelo,precio):
            super().__init__(fecha_fabricacion,vin_chasis,vin_motor)
            self.marca = marca
            self.modelo = modelo
            self.precio = precio

#aqui lo que hacemos es definir es definir el metodo que va hacer automovil
# estamos mostrando creando una accion y devolvemos para mostrar la marca etc.  
        def mostrar_marca(self):
                return self.marca
        def mostrar_modelo(self):
                return self.modelo
        def mostrar_precio(self):
                return self.precio

#aqui lo que hicimos fue una variable que tiene el vlaor de la clase y estan todos lo datos que automovil 
auto1 = Automovil(
    "2025-05-30", "CHS7542212", "MTR6543212111",
    "BMW" , "AUDI R8" , "100K"

) 

#aqui presentamos todo atributos del vehiculo y todo lo de automovil con la variable auto y con referencia a pedida se muestre cada uno.
print("informacion completa del automovil")
print("La fecha de fabricacion del auto:" , auto1.mostrar_fecha())
print("El vin del chasis:" , auto1.mostrar_vin_chasis())
print("El Vin del motor:" , auto1.mostrar_vin_motor())
print("la marca del auto:" , auto1.mostrar_marca())
print("El modelo del auto:" , auto1.mostrar_modelo())
print("precio del auto:" , auto1.mostrar_precio())













    
