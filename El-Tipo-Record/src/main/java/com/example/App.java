import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

void main() {

	/* EJEMPLO DEL TIPO BIGDECIMAL, especialmente creado para almacenar 
	 * currency (Moneda) */

	BigDecimal salario;

	salario = new BigDecimal(3500.34);

	//  Imprimir el salario como en Java 25, io.println("Salario: " + salario);
	IO.println("Salario: " + salario);

	// Creacion o Instanciacion de objetos de tipo record Estudiante,
	// Sin el patron Builder de Lombok
	Estudiante estudiante1 = new Estudiante(
			"Juan",
			"Garcia",
			"Lopez",
			Genero.HOMBRE,
			5,
			LocalDate.of(2024, 9, 1),
			LocalDate.of(2003, 4, 12),
			Facultad.INFORMATICA,
			new BigDecimal("1200.50"));

	Estudiante estudiante2 = new Estudiante(
			"Carlos",
			"Martinez",
			"Sanchez",
			Genero.HOMBRE,
			6,
			LocalDate.of(2023, 9, 15),
			LocalDate.of(2002, 11, 3),
			Facultad.MEDICINA,
			new BigDecimal("800.00"));

	Estudiante estudiante3 = new Estudiante(
			"Ana",
			"Fernandez",
			"Ruiz",
			Genero.MUJER,
			4,
			LocalDate.of(2025, 9, 10),
			LocalDate.of(2004, 6, 25),
			Facultad.DERECHO,
			new BigDecimal("1500.75"));

	List<Estudiante> estudiantes = List.of(estudiante1, estudiante2, estudiante3);

	for (Estudiante estudiante : estudiantes) {
		IO.println(estudiante);
	}
}
