package PKSistema;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args) {
        System.out.println("========== SISTEMA DE GESTÃO ESCOLAR ==========");
        System.out.println("Demonstração das 8 Regras de Negócio\n");
        
    
        System.out.println("=== Cadastrando Professor ===");
        Professores professor = new Professores(1, "Curvello");
        System.out.println("Professor cadastrado: " + professor.toString());
        
    
        System.out.println("\n=== REGRA 3: Disciplina com Professor ===");
        List<Professores> professorDisciplina = new ArrayList<>();
        professorDisciplina.add(professor);
        Disciplinas disciplina = new Disciplinas(1, "POO-1", 80, professorDisciplina);
        System.out.println("Disciplina cadastrada: " + disciplina.getNome() + " (" + disciplina.getCargaHoraria() + "h)");
        System.out.println("Professores: " + professor.getNome());
        
        
        System.out.println("\n=== REGRA 2: Fase com Disciplinas ===");
        List<Disciplinas> disciplinasFase = new ArrayList<>();
        disciplinasFase.add(disciplina);
        Fases fase = new Fases(1, 1, null, disciplinasFase); 
        System.out.println("Fase 1 cadastrada");
        System.out.println("Disciplinas da fase: " + disciplina.getNome());
        
        System.out.println("\n=== REGRA 1: Curso com Fases ===");
        List<Fases> fasesCurso = new ArrayList<>();
        fasesCurso.add(fase);
        Cursos curso = new Cursos(1, "Ciência da Computação", fasesCurso);
        fase.setCurso(curso); 
        System.out.println("Curso cadastrado: " + curso.getNome());
        System.out.println("Total de fases: " + curso.getFases().size());
        
   
        System.out.println("\n=== REGRA 1: Aluno vinculado ao Curso ===");
        Alunos aluno = new Alunos(101, "Mariano", "2024001", curso);
        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Curso: " + aluno.getCurso().getNome());
        
    
        System.out.println("\n=== REGRA 6: Disciplina Ofertada ===");
        List<Professores> professoresOferta = new ArrayList<>();
        professoresOferta.add(professor);
        OfertaDisciplinas oferta = new OfertaDisciplinas(1, "2024/1", disciplina, professoresOferta);
        System.out.println("Oferta: " + oferta.getDisciplina().getNome());
        System.out.println("Semestre: " + oferta.getSemestre());
        System.out.println("Professores da oferta: " + oferta.getProfessores().get(0).getNome());
       
        System.out.println("\n=== REGRA 7: Matrícula em Disciplina ===");
        MatriculasDisciplina matricula = new MatriculasDisciplina(1, aluno, oferta, SituacaoDisciplinas.APROVADO);
        System.out.println("Aluno: " + matricula.getAluno().getNome());
        System.out.println("Disciplina: " + matricula.getOferta().getDisciplina().getNome());
        System.out.println("Situação inicial: " + matricula.getSituacao());
        
 
        System.out.println("\n=== REGRA 4 e 5: Registro de Frequência ===");
        Frequencia frequencia = new Frequencia(1, LocalDate.of(2024, 3, 5), true, professor, matricula);
        System.out.println("Data: " + frequencia.getData());
        System.out.println("Presente: " + (frequencia.isPresente() ? "SIM" : "NÃO"));
        System.out.println("Professor que registrou: " + frequencia.getProfessorResponsavel().getNome());
        System.out.println("Matrícula vinculada: " + frequencia.getMatriculaDisciplina().getAluno().getNome());
        
        
        System.out.println("\n=== REGRA 8: Situações do Aluno na Disciplina ===");
        

        MatriculasDisciplina mat1 = new MatriculasDisciplina(2, aluno, oferta, SituacaoDisciplinas.APROVADO);
        System.out.println("\nExemplo 1 - Aluno: " + mat1.getAluno().getNome());
        System.out.println("Disciplina: " + mat1.getOferta().getDisciplina().getNome());
        System.out.println("Situação: " + mat1.getSituacao());
        
       
        MatriculasDisciplina mat2 = new MatriculasDisciplina(3, aluno, oferta, SituacaoDisciplinas.REPROVADO);
        System.out.println("\nExemplo 2 - Aluno: " + mat2.getAluno().getNome());
        System.out.println("Disciplina: " + mat2.getOferta().getDisciplina().getNome());
        System.out.println("Situação: " + mat2.getSituacao());
        
      
        MatriculasDisciplina mat3 = new MatriculasDisciplina(4, aluno, oferta, SituacaoDisciplinas.REPROVADO_POR_FALTA);
        System.out.println("\nExemplo 3 - Aluno: " + mat3.getAluno().getNome());
        System.out.println("Disciplina: " + mat3.getOferta().getDisciplina().getNome());
        System.out.println("Situação: " + mat3.getSituacao());
        

        System.out.println("\n=== Vinculando Frequências à Matrícula ===");
        List<Frequencia> listaFrequencias = new ArrayList<>();
        listaFrequencias.add(frequencia);
        
        Frequencia freq2 = new Frequencia(2, LocalDate.of(2024, 3, 12), true, professor, matricula);
        listaFrequencias.add(freq2);
        
        Frequencia freq3 = new Frequencia(3, LocalDate.of(2024, 3, 19), false, professor, matricula);
        listaFrequencias.add(freq3);
        
        matricula.setFrequencias(listaFrequencias);
        
        System.out.println("Total de registros de frequência: " + matricula.getFrequencias().size());
        System.out.println("\nDetalhamento das frequências:");
        for (Frequencia f : matricula.getFrequencias()) {
            System.out.println("  - Data: " + f.getData() + 
                             " | Presente: " + (f.isPresente() ? "SIM" : "NÃO") + 
                             " | Prof: " + f.getProfessorResponsavel().getNome());
        }
        

        System.out.println("\n========== RESUMO DO SISTEMA ==========");
        System.out.println("✓ 1 Curso cadastrado: " + curso.getNome());
        System.out.println("✓ 1 Fase cadastrada: Fase " + fase.getNumero());
        System.out.println("✓ 1 Disciplina cadastrada: " + disciplina.getNome());
        System.out.println("✓ 1 Professor cadastrado: " + professor.getNome());
        System.out.println("✓ 1 Aluno cadastrado: " + aluno.getNome());
        System.out.println("✓ 1 Oferta de disciplina: " + oferta.getSemestre());
        System.out.println("✓ 4 Matrículas em disciplina criadas");
        System.out.println("✓ 3 Frequências registradas");
        
        System.out.println("\n========== FIM DO SISTEMA ==========");
    }
}
