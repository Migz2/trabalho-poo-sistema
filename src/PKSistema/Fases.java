package PKSistema;
import java.util.List;

public class Fases {
    private int idFase;
    private int numero;
    private Cursos curso;
    private List<Disciplinas> disciplinas;

    public Fases(int idFase, int numero, Cursos curso, List<Disciplinas> disciplinas) {
        this.idFase = idFase;
        this.numero = numero;
        this.curso = curso;
        this.disciplinas = disciplinas;
    }

    // Getters e Setters
    public int getIdFase() { 
    	return idFase; 
    	}
    
    public void setIdFase(int idFase) { 
    	this.idFase = idFase; 
    	}

    public int getNumero() { 
    	return numero; 
    	}
    
    public void setNumero(int numero) { 
    	this.numero = numero; 
    	}

    public Cursos getCurso() { 
    	return curso; 
    	}
    
    public void setCurso(Cursos curso) { 
    	this.curso = curso; 
    	}

    public List<Disciplinas> getDisciplinas() { 
    	return disciplinas; 
    	}
    
    public void setDisciplinas(List<Disciplinas> disciplinas) { 
    	this.disciplinas = disciplinas; 
    	}
}
