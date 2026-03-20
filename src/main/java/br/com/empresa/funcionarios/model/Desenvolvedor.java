package br.com.empresa.funcionarios.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

//@Entidy -> esta classe também vira tabela no banco
// Como herda de Funcionario, o JPA vai criar a tabela
// "desenvolvedores" ligada à tabela "funcionarios" pelo ID

@Entity
@Table(name = "desenvolvedores")

public class Desenvolvedor extends Funcionario {

	// Atributo específico do Desenvolvedor
	// Não existe na tabela "fucnionario"
	private double nivelSalario;

	// Linguagem de programação que o Dev trabalha
	private String linguagem;

	// Construtor vazio - obrigatório para o JPA
	
	public Desenvolvedor() {
	}

	// Construtor completo - usando no nosso código
	// Chama super() para inicializar nome e matricula
	// que estão na classe pai Funcionario
	public Desenvolvedor(String nome, String matricula, double nivleSalario, String linguagem) {
		super(nome, matricula); // inicializa atributos do pai
		this.nivelSalario = nivleSalario;
		this.linguagem = linguagem;
	}

	public double getNivelSalario() {
		return nivelSalario;
	}

	public void setNivelSalario(double nivelSalario) {
		this.nivelSalario = nivelSalario;
	}

	public String getLinguagem() {
		return linguagem;
	}

	public void setLinguagem(String linguagem) {
		this.linguagem = linguagem;
	}

	// Implementação do contrato definido em Funcionario
	// @Override -> estamos sobrescrevendo o método abstrato do pai
	// Regra de negócio: salário do dev é o nivelSalario
	@Override
	public double calcularSalario() {
		// TODO Auto-generated method stub
		return nivelSalario;
	}
}
