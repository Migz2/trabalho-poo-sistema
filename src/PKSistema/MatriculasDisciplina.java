package PKSistema;
import java.util.List;

public class MatriculasDisciplina {
    private int idMatricula;
    private Alunos aluno;
    private OfertaDisciplinas oferta;
    private SituacaoDisciplinas situacao;
    private List<Frequencia> frequencias;

    public MatriculasDisciplina(int idMatricula, Alunos aluno, OfertaDisciplinas oferta, SituacaoDisciplinas situacao) {
        this.idMatricula = idMatricula;
        this.aluno = aluno;
        this.oferta = oferta;
        this.situacao = situacao;
    }

    // Getters e Setters
    public int getIdMatricula() { 
    	return idMatricula; 
    	}
    
    public void setIdMatricula(int idMatricula) { 
    	this.idMatricula = idMatricula; 
    	}

    public Alunos getAluno() { 
    	return aluno; 
    	}
    
    public void setAluno(Alunos aluno) { 
    	this.aluno = aluno; 
    	}

    public OfertaDisciplinas getOferta() { 
    	return oferta; 
    	}
    
    public void setOferta(OfertaDisciplinas oferta) { 
    	this.oferta = oferta; 
    	}

    public SituacaoDisciplinas getSituacao() { 
    	return situacao;
    	}
    
    public void setSituacao(SituacaoDisciplinas situacao) { 
    	this.situacao = situacao; 
    	}

    public List<Frequencia> getFrequencias() { 
    	return frequencias; 
    	}
    
    public void setFrequencias(List<Frequencia> frequencias) { 
    	this.frequencias = frequencias; }
}
