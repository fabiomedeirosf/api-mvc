package br.fatec.apimvc.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.fatec.apimvc.entity.Produto;

@RestController
public class ProdutoController {

	private List<Produto> listaProdutos = new ArrayList<Produto>();
	
	@GetMapping(path = "/ping")
	public String getPing() {
		return "pong";
	}
	
	@GetMapping(path = "/produtos")
	public List<Produto> getProdutos() {
		
		return this.listaProdutos;
	}
	
	@PostMapping(path = "/produtos")
	public Produto postProduto(@RequestBody Produto produto) {
		
		int codigo = (int) (Math.random() * 1000);
		produto.setCodigo(codigo);
		
		this.listaProdutos.add(produto);
		
		return produto;
	}
	/**
	 * Lucas
	 * Pedro Henrique
	 * Caio
	 * Gabriel andrade
	 * Joao marcos
	 * iago
	 * Raul
	 * Guilerme araujo
	 * patrica
	 * gabriel ntonio
	 * migel
	 * gustavo
	 */
	
}
