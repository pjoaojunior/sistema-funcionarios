package br.com.empresa.funcionarios.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

//@Entity → diz ao JPA que esta classe representa uma tabela no banco de dados
@Entity

//@Inheritance(Herança) → define como a herança será mapeada no banco
//JOINED = cada subclasse terá sua própria tabela, ligada à tabela pai
@Inheritance(strategy = InheritanceType.JOINED)

//@Table → define o nome da tabela no banco (será criada como "funcionarios")
@Table(name = "funcionarios ")

//"abstract" → esta classe NÃO pode ser instanciada diretamente
//Ela serve apenas como modelo base para Desenvolvedor e Gerente
public abstract class Funcionario {
//@Id -> este campo é a chave primária da Tabela
	@Id

	// @GeneratedValue -> o banco gera o ID automaticamente (auto incremento)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Atributos comuns a todos os funcionários
	// "private" → só acessíveis dentro desta classe (encapsulamento)
	private String nome;
	private String matricula;

	// Construtor vazio — obrigatório para o JPA funcionar
	// "protected" → só subclasses e classes do mesmo pacote podem usar
	protected Funcionario() {
	}

	// Construtor que usaremos no nosso código para criar funcionários
	// Recebe nome e matricula e atribui aos campos privados
	public Funcionario(String nome, String matricula) {
		this.nome = nome; // "this" refere-se ao atributo da classe
		this.matricula = matricula; // distingue do parâmetro de mesmo nome
	}

	// Método abstrato — NÃO tem corpo aqui (sem chaves {})
	// Obriga TODA subclasse concreta a implementar sua própria versão
	// É o "contrato" que garante que todo funcionário sabe calcular seu salário
	public abstract double calcularSalario();

	// -------------------------
	// GETTERS E SETTERS
	// -------------------------
	// Permitem acesso controlado aos atributos privados
	// Getter → retorna o valor do atributo
	// Setter → permite alterar o valor do atributo

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	// @Override → sobrescreve o método toString() padrão do Java
	// Chamado automaticamente quando imprimimos o objeto (ex: System.out.println)
	// String.format → formata o texto com os valores dos atributos
	// %.2f → formata o número com 2 casas decimais
	@Override
	public String toString() {
		return String.format("[%s] %s - R$ %.2f", nome, matricula, calcularSalario());
	}
}
