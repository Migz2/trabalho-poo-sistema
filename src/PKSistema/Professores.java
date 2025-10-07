package PKSistema;

public class Professores {
    private int idProfessor;
    private String nome;

    public Professores(int idProfessor, String nome) {
        this.idProfessor = idProfessor;
        this.nome = nome;
    }

    // Getters e Setters
    public int getIdProfessor() { return idProfessor; }
    public void setIdProfessor(int idProfessor) { this.idProfessor = idProfessor; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    @Override
    public String toString() {
        return nome + " (ID: " + idProfessor + ")";
    }
}
