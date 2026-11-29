package com.carlosribeiro.projeto;

import com.carlosribeiro.projeto.annotation.Autowired;
import com.carlosribeiro.projeto.exception.EntidadeNaoEncontradaException;
import com.carlosribeiro.projeto.exception.HospedagemComFaturaException;
import com.carlosribeiro.projeto.exception.QuantidadeDeConsumoInvalidaException;
import com.carlosribeiro.projeto.model.Consumo;
import com.carlosribeiro.projeto.model.Hospedagem;
import com.carlosribeiro.projeto.model.Produto;
import com.carlosribeiro.projeto.service.ConsumoService;
import com.carlosribeiro.projeto.service.HospedagemService;
import com.carlosribeiro.projeto.service.ProdutoService;
import corejava.Console;

import java.time.LocalDateTime;
import java.util.List;

public class PrincipalConsumo {

    @Autowired
    private HospedagemService hospedagemService;
    @Autowired
    private ProdutoService produtoService;
    @Autowired
    private ConsumoService consumoService;

    public void principal() {

        int quantidade;
        Hospedagem hospedagem;
        Produto produto;

        boolean continua = true;
        while (continua) {
            System.out.println('\n' + "========================================================");
            System.out.println('\n' + "O que você deseja fazer?");
            System.out.println('\n' + "1. Cadastrar um consumo");
            System.out.println("2. Remover um consumo");
            System.out.println("3. Listar relação de consumos");
            System.out.println("4. Listar consumos de uma hospedagem");
            System.out.println("5. Voltar");

            int opcao = Console.readInt('\n' + "Digite um número entre 1 e 5:");

            switch (opcao) {
                case 1 -> {
                    quantidade = Console.readInt("Digite a quantidade do consumo: ");
                    int idHospedagem = Console.readInt("Digite o id da hospedagem: ");
                    int numeroProduto = Console.readInt("Digite o número do produto: ");

                    try {
                        hospedagem = hospedagemService.recuperar(idHospedagem);
                        produto = produtoService.recuperar(numeroProduto);
                        Consumo consumo = new Consumo(quantidade, LocalDateTime.now(), hospedagem, produto);
                        Consumo umConsumo = consumoService.cadastrar(consumo);
                        System.out.println("Consumo com id = " + umConsumo.getId() +
                            " cadastrado com sucesso!");
                    }
                    catch(EntidadeNaoEncontradaException | QuantidadeDeConsumoInvalidaException | HospedagemComFaturaException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 2 ->
                {
                    int id = Console.readInt('\n' +
                            "Digite o id do consumo que você deseja remover: ");

                    try {
                        consumoService.remover(id);
                        System.out.println("Consumo removido com sucesso");
                    } catch (EntidadeNaoEncontradaException | HospedagemComFaturaException e){
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    if (consumoService.vazio())
                        System.out.println('\n' + "Não há consumos cadastrados.");
                    else {
                        for (Consumo consumo : consumoService.recuperarTodos()) {
                            System.out.println(consumo);
                        }
                    }
                }
                case 4 -> {
                    int idHospedagem = Console.readInt('\n' + "Digite o id da hospedagem: ");
                    try {
                        List<Consumo> consumos = consumoService.recuperarTodosOsConsumosDeUmaHospedagem(idHospedagem);
                        if (consumos.isEmpty())
                            System.out.println('\n' + "Não há consumos cadastrados para esta hospedagem.");
                        else {
                            for (Consumo consumo : consumos) {
                                System.out.println(consumo);
                            }
                        }
                    } catch (EntidadeNaoEncontradaException e){
                        System.out.println(e.getMessage());
                    }
                }
                case 5 ->
                    continua = false;
                default -> System.out.println('\n' + "Opção inválida!");
            }
        }
    }

}
