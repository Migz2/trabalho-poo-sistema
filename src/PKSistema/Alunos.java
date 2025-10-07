package PKSistema;

public class Alunos {
    private int idAluno;
    private String nome;
    private String matricula;
    private Cursos curso;

    public Alunos(int idAluno, String nome, String matricula, Cursos curso) {
        this.idAluno = idAluno;
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
    }

    // Getters e Setters
    public int getIdAluno() { 
    	return idAluno; 
    	}
    
    public void setIdAluno(int idAluno) { 
    	this.idAluno = idAluno; 
    	}

    public String getNome() { 
    	return nome; 
    	}
    
    public void setNome(String nome) { 
    	this.nome = nome; 
    	}

    public String getMatricula() { 
    	return matricula; 
    	}
    
    public void setMatricula(String matricula) { 
    	this.matricula = matricula; 
    	}

    public Cursos getCurso() { 
    	return curso; 
    	}
    
    public void setCurso(Cursos curso) { 
    	this.curso = curso; 
    	}
}
