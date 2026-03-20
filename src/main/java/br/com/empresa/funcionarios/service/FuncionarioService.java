package br.com.empresa.funcionarios.service;

import java.util.List;

// @Service é do pacote stereotype — importação correta
import org.springframework.stereotype.Service;

// Importa a classe base Funcionario (abstrata)
// O Service trabalha sempre com o tipo pai — polimorfismo
import br.com.empresa.funcionarios.model.Funcionario;

// Importa a interface do Repository
// O Service depende do Repository para acessar o banco
import br.com.empresa.funcionarios.repository.FuncionarioRepository;

// @Service → indica ao Spring que esta classe contém
// as regras de negócio da aplicação.
// O Spring registra esta classe no contexto e a injeta
// automaticamente onde for necessária (ex: no Controller)
@Service
public class FuncionarioService {

    // Atributo que representa a dependência do Repository
    // "final" → não pode ser reatribuído após o construtor
    // Boa prática: dependências imutáveis são mais seguras
    private final FuncionarioRepository repository;

    // Injeção de dependência via construtor
    // O Spring detecta este construtor e injeta
    // o FuncionarioRepository automaticamente em tempo de execução
    // Você nunca escreve: new FuncionarioRepository() — o Spring faz isso
    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    // Retorna todos os funcionários cadastrados no banco
    // Chama repository.findAll() que executa:
    // SELECT * FROM funcionarios JOIN desenvolvedores/gerentes
    // Retorna List<Funcionario> com objetos polimórficos
    // (cada elemento pode ser Desenvolvedor ou Gerente)
    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }

    // Salva um funcionário no banco de dados
    // O JPA verifica automaticamente:
    // → Se id == null: executa INSERT (novo registro)
    // → Se id != null: executa UPDATE (atualiza existente)
    // Aceita qualquer subtipo de Funcionario — polimorfismo
    // Tanto Desenvolvedor quanto Gerente passam por aqui
    public void salvar(Funcionario funcionario) {
        repository.save(funcionario);
        // JPA executa dois INSERTs na estratégia JOINED:
        // INSERT INTO funcionarios (nome, matricula) VALUES (?, ?)
        // INSERT INTO desenvolvedores (nivel_salario, linguagem, id) VALUES (?, ?, ?)
    }

    // Busca um funcionário específico pelo ID
    // findById() retorna um Optional<Funcionario>
    // Optional é um container que pode ou não ter um valor
    // orElseThrow() → se não encontrar, lança NoSuchElementException
    public Funcionario buscarPorId(Long id) {
        return repository.findById(id)
                         .orElseThrow();
        // Equivalente a:
        // Optional<Funcionario> opt = repository.findById(id);
        // if (opt.isEmpty()) throw new NoSuchElementException();
        // return opt.get();
    }

    // Remove um funcionário do banco pelo ID
    // Na estratégia JOINED, o JPA exclui automaticamente
    // das duas tabelas: funcionarios E desenvolvedores/gerentes
    // DELETE FROM desenvolvedores WHERE id = ?
    // DELETE FROM funcionarios WHERE id = ?
    public void excluir(Long id) {
        repository.deleteById(id);
    }

    // Calcula o total da folha de pagamento
    // -----------------------------------------------
    // POLIMORFISMO em ação — ponto mais importante!
    // -----------------------------------------------
    // repository.findAll() → busca todos os funcionários
    // .stream()            → transforma a lista em fluxo de dados
    // .mapToDouble(...)    → para cada funcionário, obtém o salário
    // Funcionario::calcularSalario → referência ao método abstrato
    //   → Se o objeto é Desenvolvedor: retorna nivelSalario
    //   → Se o objeto é Gerente: retorna salarioBase + bonus
    //   → O Java decide qual versão chamar em TEMPO DE EXECUÇÃO
    // .sum()               → soma todos os salários
    public double calcularFolhaPagamento() {
        return repository.findAll()
                         .stream()
                         .mapToDouble(Funcionario::calcularSalario)
                         .sum();
    }
}