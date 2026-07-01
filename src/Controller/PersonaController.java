package Controller;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import modelo.Persona;

public class PersonaController {
    
    public Set<Persona> filtrarYOrdenar(List<Persona> personas ,int edad){
        // en esta le hace la funcion
    Set<Persona> personasFiltradas = new TreeSet<>(p1,p2)->{
        int compEdad = Integer.compare(p2.getEdad(),p1.getEdad());
        if (compEdad!=0) {
            return compEdad;
        }
        return p2.getNombre().compareToIgnoreCase(p1.getNombre());
    } 
    
   
     for(Persona persona: personas){
        if (persona.getEdad()>= edad) {
             personasFiltradas.add(persona);
        }
     }
     return personasFiltradas;
    
    }

    public Map<String, Set<Persona>> agruparPorRangoEdad(List<Persona> personas){
        Map<String, Set<String>> personasAgrupadas = new TreeMap<>();
//.split("");[0]
//.trim();-> elimina espacios del inicio y final de un string

       
        personasAgrupadas.put("Joven", new LinkedHashSet<String>());

        for (Persona persona : personas) {
            //obtener el listado 
            if (persona.getEdad()<30) {
                String primerNombre = persona.getNombre().split(" ")[0];
        
        }
        else if (persona.getEdad()>59) {
            agruparPorRangoEdad.
        } else {
            
        }
        return personasAgrupadas;
    }
}