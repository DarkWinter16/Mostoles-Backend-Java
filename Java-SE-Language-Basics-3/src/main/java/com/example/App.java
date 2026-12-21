void main () {
	
	/* El Tipo String es inmutable
	 * 
	 *  INMUTABLE  quiere decir que una vez construido no se puede modificar,
	 *  como el tipo RECORD, por ejemplo
	 *  
	 *  En la mayoria de las ocasiones utilizar un tipo de String es correcto, pero
	 *  si vamos a realizar allgun tipo de operacion de concatenacion de cadenas de
	 *  caracteres , utilizar un tipo de String daria como resultado la generacion de 
	 *  una gran cantidad de variables temporales que te podria consumir mucha
	 *  memoria en cuyo caso en lugar de utillicar un tipo String de debe utilizar un
	 *  StringBuilder que si es MUTABLE y no genera variables temporales que agotarian la 
	 *  memoria del equipo */
	
	
	// Utilizamos el JSHELL para ejemplificar
	
	// Utilizar el tipo StringBuilder
	
	StringBuilder s = new StringBuilder("Victor");
	
	s.append("Rafael");
	s.append("Machado");
	
	IO.println(s.toString());
	
	/* Para entender el ejemplo del uso de StringBuilder para concatenar vamos a 
	 * utilizar una sentencia que explicaremos en profundidad en breve que es la 
	 * sentencia de control de flujo , FOR que se utiliza para ejecutar un conjunto de
	 * sentencias que se conoce, a priori, la cantidad de veces que se va a ejecutar el 
	 * grupo de sentencias */
	
	
	/*A modo de ejemplo, para entender la sentencia for, vamos a pedir por consola
	 que se suministre una palabra y dicha palabra la vamos a ir concatenando
	 en una variable de Tipo String hasta que se llegue al valor de 10 o la palabra
	 recibida sea EXIT */
	
	
	
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
