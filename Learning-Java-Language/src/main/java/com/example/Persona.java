/* La clase Persona es una plantilla a partir de la cual podremos crear o
 * instanciar objetos Persona, que tambien se le llama objetos de tipo
 * Persona, porque la clase es tanto una plantilla como un tipo de dato */

package com.example;

public class Persona {
   
	/* Propiedades, variables miembros de la clase, campos de la clase y
	 * atributos de la clase, es todo LO MISMO, es lo que caracteriza al 
	 * futuro objeto que vamos a crear a partir de esta plantilla */
	
	String nombre;
	String primerApellido;
	String segundoApellido;
	double estatura;
	
	/* Los constructores: Son Metodos que tienen el mismo nombre que la clase,
	 * y que se diferencian uno de otro por los parametros que recibe.
	 * 
	 *  IMPORTANTE: Cuando se crea una clase, automaticamente se le asigna un 
	 *  constructor sin parametro, que se perderia si creas otro constructor */
	
	/* ¿Como es posible que el constructor sin parametro sea capaz de crear o 
	 * instanciar un objeto cuando en el cuerpo del metodo, del constructor, no 
	 * hay ninguna sentencia?
	 * 
	 * Rspta: Todas las clases heredan de la clase Object que si sabe como crear un
	 * objeto
	 * 
	 * */
	
  Persona() {
	  
  }


  
  
  
  
  
  
  
  
}