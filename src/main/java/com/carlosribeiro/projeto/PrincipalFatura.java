package com.carlosribeiro.projeto;

import com.carlosribeiro.projeto.annotation.Autowired;
import com.carlosribeiro.projeto.exception.EntidadeNaoEncontradaException;
import com.carlosribeiro.projeto.exception.HospedagemComFaturaException;
import com.carlosribeiro.projeto.model.Fatura;
import com.carlosribeiro.projeto.model.Hospedagem;
import com.carlosribeiro.projeto.service.FaturaService;
import com.carlosribeiro.projeto.service.HospedagemService;
import com.carlosribeiro.projeto.util.Util;
import corejava.Console;

import java.time.LocalDate;

public class PrincipalFatura {

    @Autowired
    private HospedagemService hospedagemService;
    @Autowired
    private FaturaService faturaService;

    public void principal() {

        Hospedagem hospedagem;
        Fatura umaFatura;

        boolean continua = true;
        while (continua) {
            System.out.println('\n' + "========================================================");
            System.out.println('\n' + "O que você deseja fazer?");
            System.out.println('\n' + "1. Emitir uma fatura");
            System.out.println("2. Remover uma fatura");
            System.out.println("3. Listar relação de faturas");
            System.out.println("4. Voltar");

            int opcao = Console.readInt('\n' + "Digite um número entre 1 e 4:");

            switch (opcao) {
                case 1 -> {
                    int idHospedagem = Console.readInt("Digite o id da hospedagem: ");

                    try {
                        hospedagem = hospedagemService.recuperar(idHospedagem);
                        Fatura fatura = new Fatura(LocalDate.now(), hospedagem);
                        umaFatura = faturaService.cadastrar(fatura);
                        System.out.println("Fatura com id = " + umaFatura.getId() +
                            " emitida com sucesso! Valor pago = " + Util.formatarMoeda(umaFatura.getValorPago()));
                    }
                    catch(EntidadeNaoEncontradaException | HospedagemComFaturaException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 2 ->
                {
                    int id = Console.readInt('\n' +
                            "Digite o id da fatura que você deseja remover: ");

                    try {
                        faturaService.remover(id);
                        System.out.println("Fatura removida com sucesso");
                    } catch (EntidadeNaoEncontradaException e){
                        System.out.println(e.getMessage());
                    }
                }
                case 3 -> {
                    if (faturaService.vazio())
                        System.out.println('\n' + "Não há faturas emitidas.");
                    else {
                        for (Fatura fatura : faturaService.recuperarTodos()) {
                            System.out.println(fatura);
                        }
                    }
                }
                case 4 ->
                    continua = false;
                default -> System.out.println('\n' + "Opção inválida!");
            }
        }
    }

}
