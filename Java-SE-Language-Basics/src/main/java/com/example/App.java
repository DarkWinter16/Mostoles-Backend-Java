//void main() {                          // esto es el motodo main 
//   IO.println("Hola mundo!!!");
//   
//   //esta es una variable 
//              int x =  3;
//              double y = 3.4;
//              String nombre = "Miguel";
//              
//           // Clase  //variable     //constructor es NEW
//                    //Tipo persona    // se vuelve objeto por referencia a la variable
//             Persona persona1 =  new Persona();
//             
//             persona1.setNombre("Susana");
//             
//             var persona2 = new Persona();
//             
//             persona2.setNombre("Susana");
//             
//             boolean cmpPersona = persona1.equals(persona2);
//             
//}	
//memoria ram

// new persona()  persona1
// new persona()  persona2


// if persona








void main() {
	IO.println("Hola mundo!!!");
	
	int x = 3;
	double y = 3.4;
	String nombre = "Mario";
	
    var persona1 = new Persona();
    
    persona1.setNombre("Susana");
    
    var persona2 = new Persona();
    
    persona2.setNombre("Susana");
    
    boolean cmpPersona = persona1.equals(persona2);
    
    if (cmpPersona) 
    	IO.println("El contenido de persona1 y persona2 es el mismo");
    else
    	IO.println("El contenido es diferente");
}





























