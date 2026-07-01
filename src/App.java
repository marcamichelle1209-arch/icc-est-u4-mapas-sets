import java.util.ArrayList;
import java.util.List;

import Controller.PersonaController;
import modelo.Persona;

public class App {
    public static void main(String[] args) {
        //aqui estamos instanciando
        PersonaController controller = new PersonaController();
        // creamos la lista
        List<Persona> personas = new ArrayList<>();

    personas.add(new Persona("Juan Pérez", 20));
    personas.add(new Persona("Ana López", 35));
    personas.add(new Persona("Carlos Ruiz", 60));
    personas.add(new Persona("María Torres", 18));
    personas.add(new Persona("Pedro Gómez", 45));
    personas.add(new Persona("Luis Herrera", 28));
    personas.add(new Persona("Sofía Mendoza", 32));
    personas.add(new Persona("Jorge Castro", 70));
    personas.add(new Persona("Carmen Díaz", 55));
    personas.add(new Persona("Miguel Flores", 62));
    personas.add(new Persona("Juan Morales", 25));
    personas.add(new Persona("Ana Sánchez", 41));
    personas.add(new Persona("Carlos Vega", 60));
    personas.add(new Persona("Lucía Romero", 19));
    personas.add(new Persona("Pedro Silva", 67));
    personas.add(new Persona("Elena Paredes", 30));
    personas.add(new Persona("Diego Molina", 59));
    personas.add(new Persona("Valeria Ortiz", 24));
    personas.add(new Persona("Fernando León", 75));
    personas.add(new Persona("María Castillo", 35));
    
       System.out.println("Metodo 1");
       for(Persona persona :controller.filtrarYOrdenar(personas, 30)){
        System.out.println(persona);
       }

       System.out.println("Metodo 2");
       System.out.println(controller.agruparPorRangoEdad(personas));
    }
   
}
