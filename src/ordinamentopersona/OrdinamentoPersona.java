package ordinamentopersona;



import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdinamentoPersona {

    public static void main(String[] args) {
        // Creazione di una lista di persone dalla classe 4C
        List<Persona> persone = new ArrayList<>();
        persone.add(new Persona("BOSCHI SAMUELE", LocalDate.of(2007, 3, 26)));
        persone.add(new Persona("BOSI DAMIANO", LocalDate.of(2007, 8, 6)));
        persone.add(new Persona("CAMILLI CRISTIANO", LocalDate.of(2007, 1, 5)));
        persone.add(new Persona("CROCIANI LORENZO", LocalDate.of(2007, 9, 11)));
        persone.add(new Persona("EL HAOUZI BILAL", LocalDate.of(2007, 9, 15)));
        persone.add(new Persona("GENNAIOLI FRANCESCO", LocalDate.of(2007, 9, 18)));
        persone.add(new Persona("MARCELLINI ELIA", LocalDate.of(2007, 3, 6)));
        persone.add(new Persona("MASSI FRANCESCO", LocalDate.of(2007, 11, 12)));
        persone.add(new Persona("MERENDELLI SIMONE", LocalDate.of(2007, 10, 12)));
        persone.add(new Persona("MOSCI CHRISTIAN", LocalDate.of(2007, 11, 11)));
        persone.add(new Persona("ROSSI LEONARDO", LocalDate.of(2007, 2, 8)));
        persone.add(new Persona("SHABANI GERTI", LocalDate.of(2007, 6, 6)));
        persone.add(new Persona("SHABANI RIGON", LocalDate.of(2007, 5, 14)));
        persone.add(new Persona("SORINI DAMIANO", LocalDate.of(2007, 11, 3)));
        persone.add(new Persona("VALENTI EDOARDO", LocalDate.of(2006, 1, 3))); // Maggiorenne

        // Ordinamento della lista
        Collections.sort(persone);

        // Stampa della lista ordinata
        System.out.println("Persone ordinate per giorno del mese di nascita:");
        for (Persona persona : persone) {
            System.out.println(persona);
        }
    }
    
}
