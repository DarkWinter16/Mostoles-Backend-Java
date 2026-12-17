import java.time.Month;

void main() {
	
	Persona persona1 = Persona.builder()
			.nombre("Belen")
			.fechaNacimiento (LocalDate .of (1991, Month.FEBRUARY, 11))
			.build();
	
}
