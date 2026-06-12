package es.dsw.app;

public class Actividad7Application {

	public static void main(String[] args) {

		System.out.println("##################################################");
		System.out.println("########                                 #########");
		System.out.println("########       Actividad Práctica 7      #########");
		System.out.println("########                                 #########");
		System.out.println("########      El control de versiones     #########");
		System.out.println("########                                 #########");
		System.out.println("##################################################");
		
		es.dsw.models.Profesor objProfesor = new es.dsw.models.Profesor("Pepito", "Pérez", "Sanchez", "44332234L");
		System.out.println("El nuevo profesor se llama " + objProfesor.getNombre());


		es.dsw.models.Alumno objAlumno = new es.dsw.models.Alumno ("Pepita", "Sánchez", "Martín", "44332234L");
		System.out.println("El nuevo alumno se llama " + objAlumno.getNombre());

		
	}

}
