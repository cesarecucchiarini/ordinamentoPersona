package ordinamentopersona;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Studente implements Comparable<Studente> {
    private String nome;
    private LocalDate dataDiNascita;
    private DateTimeFormatter dataFormattata = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Studente(String nome, LocalDate dataDiNascita) {
        this.nome = nome;
        this.dataDiNascita = dataDiNascita;
    }

    @Override
    public int compareTo(Studente s) {
        int cmp = Integer.compare(this.dataDiNascita.getDayOfMonth(), s.dataDiNascita.getDayOfMonth());
        if (cmp != 0) {
            return cmp;
        }
        cmp = Integer.compare(this.dataDiNascita.getMonthValue(), s.dataDiNascita.getMonthValue());
        if(cmp != 0) {
            return cmp;
        }
        return this.nome.toUpperCase().compareTo(s.nome.toUpperCase());
    }

    @Override
    public String toString() {
        return "Studente{"+nome + ", " + dataDiNascita.format(dataFormattata)+"}";
    }
}
