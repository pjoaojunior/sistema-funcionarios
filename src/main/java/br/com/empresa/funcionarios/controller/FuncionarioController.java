package br.com.empresa.funcionarios.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.empresa.funcionarios.model.Desenvolvedor;
import br.com.empresa.funcionarios.model.Gerente;
import br.com.empresa.funcionarios.service.FuncionarioService;

//@Controller -> indica ao Spring que esta classe
//recebe requisições HTTP do navegador
@Controller

//@RequestMapping -> todas as URLs desta classe 
//começam com /funcionarios
@RequestMapping("/funcionarios")
public class FuncionarioController {

	//Dependencia do service - regras de negócio
	private final FuncionarioService service;
	
	//Injenção de dependencia via construtor
	public FuncionarioController(FuncionarioService service) {
		this.service = service;
	}
	
	//GET /funcionarios, lista todos os funcionários,
	// e exibe na tela principal.
	//Model -> objeto que carrega dados do Java para o HTML
	@GetMapping
	public String listar(Model model) {
		// envia a lista de funcionarios para o HTML
		model.addAttribute("funcionarios", service.listarTodos());
		//envia o total da folha pra o HTML
		model.addAttribute("folha", service.calcularFolhaPagamento());
		//retorna o nome do template HTML a ser exibido
		return "funcionarios/lista";
	}
	
	//GET /funcionarios/novo-dev
	// Abre o formulário para cadastrar um Desenvolvedor
	@GetMapping("/novo-dev")
	public String formDev(Model model) {
		//envia um objeto vazio para o formulário preencher
		model.addAttribute("dev", new Desenvolvedor());
		
		return "funcionarios/form-dev";
	}
	
	// POST /funcionarios/salvar-dev — salva desenvolvedor
    @PostMapping("/salvar-dev")
    public String salvarDev(Desenvolvedor dev) {
        service.salvar(dev);
        return "redirect:/funcionarios";
    }
		
	 // GET /funcionarios/novo-gerente
    // Abre o formulário para cadastrar um Gerente
	@GetMapping("/novo-gerente")
	public String formGeString(Model model) {
		model.addAttribute("gerente", new Gerente());
		
		return "funcionarios/form-gerente";
	}
	
	// POST /funcionarios/salvar-gerente — salva gerente
    @PostMapping("/salvar-gerente")
    public String salvarGerente(Gerente gerente) {
        service.salvar(gerente);
        return "redirect:/funcionarios";
    }
	
	//Get /funcionarios/excluir/{id}
	//{id} -> variável na URL, ex: /funcionarios/excluir/3
	//@PathVariable -> captura o {id} da URL
	@GetMapping("/excluir/{id}")
	public String excluir (@PathVariable Long id) {
		service.excluir(id);
		return "redirect:/funcionarios";
	}
}
