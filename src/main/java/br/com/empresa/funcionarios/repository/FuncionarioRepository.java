package br.com.empresa.funcionarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.empresa.funcionarios.model.Funcionario;

//@Repository -> indica ao Spring que esta interface
//é o responsável pelo acesso ao banco de dados
@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{
	// Não precisa escrever nada aqui!
    // O Spring Data JPA gera automaticamente todos
    // os métodos abaixo só de herdar o JpaRepository:
    //
    // save(funcionario)        → INSERT ou UPDATE no banco
    // findAll()                → SELECT * FROM funcionarios
    // findById(id)             → SELECT * WHERE id = ?
    // deleteById(id)           → DELETE WHERE id = ?
    // count()                  → SELECT COUNT(*) FROM funcionarios
    // existsById(id)           → verifica se o registro existe
}


