package ordinamentopersona;



import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdinamentoPersona {

    public static void main(String[] args) {
        // Creazione di una lista di studenti dalla classe 4C
        List<Studente> studenti = new ArrayList<>();
        studenti.add(new Studente("ARCALENI DANIELE", LocalDate.of(2008, 3, 9)));
        studenti.add(new Studente("BERNICCHI DAVIDE MARIA", LocalDate.of(2008, 8, 15)));
        studenti.add(new Studente("BIANCONI YURI NABIL", LocalDate.of(2009, 1, 11)));
        studenti.add(new Studente("BRACCALENTI LEONARDO", LocalDate.of(2008, 4, 24)));
        studenti.add(new Studente("CAIBUGATTI RUBEN", LocalDate.of(2009, 1, 21)));
        studenti.add(new Studente("CASTELLARI LORENZO", LocalDate.of(2008, 8, 21)));
        studenti.add(new Studente("CUCCHIARINI CESARE", LocalDate.of(2008, 9, 26)));
        studenti.add(new Studente("FICARRA GABRIELE", LocalDate.of(2008, 11, 22)));
        studenti.add(new Studente("GROTTELLI GABRIELE", LocalDate.of(2008, 8, 29)));
        studenti.add(new Studente("LLESHI ALESSANDRO", LocalDate.of(2008, 11, 8)));
        studenti.add(new Studente("LIN ELENA", LocalDate.of(2007, 10, 16)));
        studenti.add(new Studente("MIRICA DANIEL", LocalDate.of(2008, 1, 16)));
        studenti.add(new Studente("MONTEDORI RICCARDO", LocalDate.of(2008, 10, 24)));
        studenti.add(new Studente("NARDI EDOARDO", LocalDate.of(2008, 3, 17)));
        studenti.add(new Studente("ONORATI NICOLO'", LocalDate.of(2008, 7, 16)));
        studenti.add(new Studente("PASQUI FILIPPO", LocalDate.of(2008, 5, 24)));
        studenti.add(new Studente("PAOLUCCI SARA", LocalDate.of(2008, 7, 1)));
        studenti.add(new Studente("PECORELLI DAVIDE", LocalDate.of(2008, 12, 11)));
        studenti.add(new Studente("POLENZANI PIETRO", LocalDate.of(2008, 2, 23)));
        studenti.add(new Studente("RICCI DAVIDE", LocalDate.of(2008, 3, 16)));
        studenti.add(new Studente("TRIVELLA AUGUSTO", LocalDate.of(2008, 5, 6)));

        // Ordinamento della lista
        Collections.sort(studenti);

        // Stampa della lista ordinata
        System.out.println("Studenti ordinati per giorno del mese di nascita:");
        for (Studente studente : studenti) {
            System.out.println(studente);
        }
    }
    
}
