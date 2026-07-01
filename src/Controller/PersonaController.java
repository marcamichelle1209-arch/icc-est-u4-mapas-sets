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
        
    Set<Persona> personasFiltradas = new TreeSet<>((p1,p2) -> {    // en esta le hace la funcion
        int compEdad = Integer.compare(p2.getEdad(),p1.getEdad());
        if (compEdad!=0) {
            return compEdad;
        }
        return p1.getNombre().compareToIgnoreCase(p2.getNombre());//ignora mayusculas
    });
    
   
     for(Persona persona: personas){
        if (persona.getEdad()>= edad) {
             personasFiltradas.add(persona);
        }
     }
     return personasFiltradas;
 }


     //.split("");[0]
    //.trim();-> elimina espacios del inicio y final de un string
    public Map<String, Set<String>> agruparPorRangoEdad(List<Persona> personas){
        Map<String, Set<String>> personasAgrupadas = new TreeMap<>();
       
        // aqui estoy agregando los tres grupos
        personasAgrupadas.put("JOVEN", new LinkedHashSet<String>());
        personasAgrupadas.put("ADULTO", new LinkedHashSet<String>());
        personasAgrupadas.put("MAYOR", new LinkedHashSet<String>());

        for (Persona persona : personas) {
            //obtener el listado 
                String primerNombre = persona.getNombre().split(" ")[0];
        
                if (persona.getEdad()<30) {
                    personasAgrupadas.get("JOVEN").add(primerNombre);
                }else if (persona.getEdad()<60) {
                    personasAgrupadas.get("ADULTO").add(primerNombre);
                } else {
                    personasAgrupadas.get("MAYOR").add(primerNombre);
                }
        }
        return personasAgrupadas;
    }
    
}