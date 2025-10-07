package PKSistema;
import java.time.LocalDate;

public class Frequencia {
    private int idFrequencia;
    private LocalDate data;
    private boolean presente;
    private Professores professorResponsavel;
    private MatriculasDisciplina matriculaDisciplina;

    public Frequencia(int idFrequencia, LocalDate data, boolean presente, 
                      Professores professorResponsavel, MatriculasDisciplina matriculaDisciplina) {
        this.idFrequencia = idFrequencia;
        this.data = data;
        this.presente = presente;
        this.professorResponsavel = professorResponsavel;
        this.matriculaDisciplina = matriculaDisciplina;
    }

    // Getters e Setters
    public int getIdFrequencia() { 
    	return idFrequencia; 
    	}
    public void setIdFrequencia(int idFrequencia) { 
    	this.idFrequencia = idFrequencia; 
    	}

    public LocalDate getData() { 
    	return data; 
    	}
    
    public void setData(LocalDate data) { 
    	this.data = data; 
    	}

    public boolean isPresente() { 
    	return presente; 
    	}
    
    public void setPresente(boolean presente) { 
    	this.presente = presente; 
    	}

    public Professores getProfessorResponsavel() { 
    	return professorResponsavel; 
    	}
    
    public void setProfessorResponsavel(Professores professorResponsavel) { 
    	this.professorResponsavel = professorResponsavel; 
    	}

    public MatriculasDisciplina getMatriculaDisciplina() { 
    	return matriculaDisciplina; 
    	}
    
    public void setMatriculaDisciplina(MatriculasDisciplina matriculaDisciplina) { 
    	this.matriculaDisciplina = matriculaDisciplina; 
    	}
}
