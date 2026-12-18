/* El tipo Record no lo busques en la documentacion de Java 8 porque es posterior :
 * 
 * Automatiza todo lo que normalmente hacemos con una clase bien diseñada, que :
 * 1- Automaticamente las propiedades les pone modificador de acceso privado, 
 * 2- Genera los metodos de acceso con el mismo nombre que las propiedades del Record,
 * solo los equivalente a los getters
 * 3- Genera los constructores sin parametro yel que incluye todos los campos
 * del Record
 * 4- Genera los metodos toString(), equals and hashCode()
 * 
 *  Entonces ¿Ya no se necesitan las clases?
 *  Rpsta: Si , se siguen necesitando en aquellas situaciones donde sea
 *  necesario modificar el objeto creado, porque el record esn INMUTABLE 
 *  (Una vez creado no se puede modificar)
 *  
 *  El Record tampoco se puede heredar ni el hereda a nadie 
 *  
 *  El Record si se puede implementar interfaces (NO hemos estudiado las interfaces todavia)
 *  
 *  El Record es especialmente util para los DTOs (Data Transfer Objects) que 
 *  tampoco hemos estudiado todavia
 *  
 *  ¿Para que el Record necesita de Lombok?
 *  
 *  En principio para NADA, pero si utilizas el Patron Builder del Lombok
 *  te facilita la creacion o Instanciacion */

package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;   // esta linea aparece luego que se importa el LocalDate

public record Estudiante(
		String nombre,
		String apeliido1,
		String apellido2,
		Genero genero, // se tiene que crear un enum
		int totalAsignaturas,
		LocalDate fechaAlta,    // se tiene que importar el LocalDate
		LocalDate fechaNacimiento,
		Facultad facultad,    // se tiene que crear enum
		BigDecimal beca //se tiene que importar BigDecimal
		) {

	
}
