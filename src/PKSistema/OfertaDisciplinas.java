package PKSistema;
import java.util.List;

public class OfertaDisciplinas {
    private int idOferta;
    private String semestre;
    private Disciplinas disciplina;
    private List<Professores> professores;

    public OfertaDisciplinas(int idOferta, String semestre, Disciplinas disciplina, List<Professores> professores) {
        this.idOferta = idOferta;
        this.semestre = semestre;
        this.disciplina = disciplina;
        this.professores = professores;
    }

    // Getters e Setters
    public int getIdOferta() { 
        return idOferta; 
    }
    public void setIdOferta(int idOferta) { 
        this.idOferta = idOferta; 
    }

    public String getSemestre() { 
        return semestre; 
    }
    public void setSemestre(String semestre) { 
        this.semestre = semestre; 
    }

    public Disciplinas getDisciplina() { 
        return disciplina; 
    }
    public void setDisciplina(Disciplinas disciplina) { 
        this.disciplina = disciplina; 
    }

    public List<Professores> getProfessores() { 
        return professores; 
    }
    public void setProfessores(List<Professores> professores) { 
        this.professores = professores; 
    }
}
