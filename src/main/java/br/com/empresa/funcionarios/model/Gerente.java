package br.com.empresa.funcionarios.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;


//@Entity -> esta classe também vira uma tabela no banco
//O JPA vai criar a tabela "gerentes" ligada
//à taela "funcionários" pelo ID (estratégia JOINED)

@Entity
@Table(name = "gerentes")
public class Gerente extends Funcionario {
	
	//Atributo especifíco do Gerente
	//Salário fixo base do gerente
	private double salarioBase;
	
	//Bônus adcional sobre o salário base
	private double bonus;
	
	//Construtor vazio - obrigatário para o JPA
		public Gerente() {
		super();
	}

		// Construtor completo — usado no nosso código
	    // super() inicializa nome e matricula que estão em Funcionario
		public Gerente(String nome, String matricula, double salarioBase, double bonus) {
			super(nome, matricula); //inicializa atributos do pai
			this.salarioBase = salarioBase;
			this.bonus = bonus;
		}

		public double getSalarioBase() {
			return salarioBase;
		}

		public void setSalarioBase(double salarioBase) {
			this.salarioBase = salarioBase;
		}

		public double getBonus() {
			return bonus;
		}

		public void setBonus(double bonus) {
			this.bonus = bonus;
		}
		
		// Implementação do contrato definido em Funcionario
	    // @Override → sobrescrevendo o método abstrato do pai
	    // Regra de negócio: salário do gerente = base + bônus
		@Override
		public double calcularSalario() {
			// TODO Auto-generated method stub
			return salarioBase + bonus;
		}
}
