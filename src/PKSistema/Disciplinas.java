package PKSistema;

import java.util.ArrayList;
import java.util.List;

public class Disciplinas {
    private int idDisciplina;
    private String nome;
    private int cargaHoraria;
    private List<Professores> professores; // lista de professores (1 a 4)

    public Disciplinas(int idDisciplina, String nome, int cargaHoraria, List<Professores> professores) {
        this.idDisciplina = idDisciplina;
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;

        if (professores == null || professores.size() < 1 || professores.size() > 4) {
            throw new IllegalArgumentException("Cada disciplina deve ter entre 1 e 4 professores.");
        }

        this.professores = new ArrayList<>(professores);
    }

    // Getters e Setters
    public int getIdDisciplina() { return idDisciplina; }
    public void setIdDisciplina(int idDisciplina) { 
    	this.idDisciplina = idDisciplina; 
    	}

    public String getNome() { 
    	return nome; 
    	}
    
    public void setNome(String nome) { 
    	this.nome = nome; 
    	}

    public int getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(int cargaHoraria) { 
    	this.cargaHoraria = cargaHoraria;
    	}

    public List<Professores> getProfessores() { 
    	return professores; 
    	}

    // Métodos de controle
    public void adicionarProfessor(Professores professor) {
        if (professores.size() >= 4) {
            throw new IllegalStateException("Uma disciplina não pode ter mais que 4 professores.");
        }
        professores.add(professor);
    }

    public void removerProfessor(Professores professor) {
        if (professores.size() <= 1) {
            throw new IllegalStateException("Uma disciplina deve ter pelo menos 1 professor.");
        }
        professores.remove(professor);
    }

    @Override
    public String toString() {
        return "Disciplina: " + nome + " | Professores: " + professores;
    }
}
