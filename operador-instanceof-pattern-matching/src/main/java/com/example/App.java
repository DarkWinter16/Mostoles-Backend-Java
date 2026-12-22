static void imprimeInfo(Object obj) {

	if (obj instanceof Empleado emp && emp.apellido1().startsWith("A")) {
		// Empleado emp = (Empleado) obj;
		IO.println(emp);
	} else if (obj instanceof Estudiante estudiante) {
		// Estudiante est = (Estudiante) obj;
		IO.println(estudiante);
	} else
		IO.println("El objeto recibido es invalido");
}

void main() {
	Empleado empleado1 = new Empleado("Luis", "Martínez", "Pérez", Genero.HOMBRE, Dpto.RRHH);
	Empleado empleado2 = new Empleado("Ana", "García", "López", Genero.MUJER, Dpto.INFORMATICA);
	Empleado empleado3 = new Empleado("Alex", "Fernández", "Ruiz", Genero.OTRO, Dpto.CONTABILIDAD);

	Estudiante estudiante1 = new Estudiante("Carlos", "Sánchez", "Gómez", Genero.HOMBRE, Facultad.INFORMATICA);
	Estudiante estudiante2 = new Estudiante("María", "Torres", "Díaz", Genero.MUJER, Facultad.MEDICINA);
	Estudiante estudiante3 = new Estudiante("Alex", "Ramírez", "Vega", Genero.OTRO, Facultad.INGENIERIA);

	imprimeInfo(estudiante1);
	imprimeInfo(empleado1);
}