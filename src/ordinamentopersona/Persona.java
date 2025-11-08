package ordinamentopersona;
import java.time.LocalDate;

public class Persona implements Comparable<Persona> {
    private String nome;
    private LocalDate dataDiNascita;

    public Persona(String nome, LocalDate dataDiNascita) {
        this.nome = nome;
        this.dataDiNascita = dataDiNascita;
    }

    @Override
    public int compareTo(Persona o) {
        return Integer.compare(this.dataDiNascita.getDayOfMonth(), o.dataDiNascita.getDayOfMonth());
    }

    @Override
    public String toString() {
        return "Persona{"+nome + ", " + dataDiNascita+"}";
    }
}
