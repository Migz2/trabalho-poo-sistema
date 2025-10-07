package PKSistema;
import java.util.List;

public class Cursos {
    private int idCurso;
    private String nome;
    private List<Fases> fases;

    public Cursos(int idCurso, String nome, List<Fases> fases) {
        this.idCurso = idCurso;
        this.nome = nome;
        this.fases = fases;
    }

    // Getters e Setters
    public int getIdCurso() { 
    	return idCurso; 
    	}
    public void setIdCurso(int idCurso) { 
    	this.idCurso = idCurso; 
    	}

    public String getNome() { 
    	return nome; 
    	}
    public void setNome(String nome) { 
    	this.nome = nome; 
    	}

    public List<Fases> getFases() { 
    	return fases; 
    	}
    
    public void setFases(List<Fases> fases) { 
    	this.fases = fases; 
    	}
}

