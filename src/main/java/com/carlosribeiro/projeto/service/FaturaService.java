package com.carlosribeiro.projeto.service;

import com.carlosribeiro.projeto.annotation.Autowired;
import com.carlosribeiro.projeto.dao.FaturaDao;
import com.carlosribeiro.projeto.exception.EntidadeNaoEncontradaException;
import com.carlosribeiro.projeto.exception.HospedagemComFaturaException;
import com.carlosribeiro.projeto.model.Consumo;
import com.carlosribeiro.projeto.model.Fatura;
import com.carlosribeiro.projeto.model.Hospedagem;

import java.time.temporal.ChronoUnit;
import java.util.List;

public class FaturaService {

    @Autowired
    private FaturaDao faturaDao;

    public Fatura cadastrar(Fatura fatura) {
        Hospedagem hospedagem = fatura.getHospedagem();
        if (hospedagem.getFatura() != null) {
            throw new HospedagemComFaturaException(
                "Esta hospedagem já possui fatura.");
        }
        long quantidadeDeDiarias = Math.max(1, ChronoUnit.DAYS.between(
            hospedagem.getDataHoraEntradaPrevista().toLocalDate(),
            hospedagem.getDataHoraSaidaPrevista().toLocalDate()));
        double valorPago = quantidadeDeDiarias * hospedagem.getPrecoDaDiaria();
        for (Consumo consumo : hospedagem.getConsumos()) {
            valorPago = valorPago + consumo.getQuantidade() * consumo.getPreco();
        }
        fatura.setValorPago(valorPago);
        hospedagem.setFatura(fatura);
        return faturaDao.cadastrar(fatura);
    }

     public Fatura remover(int id) {
        Fatura fatura = recuperar(id);
        fatura.getHospedagem().setFatura(null);
        faturaDao.remover(fatura.getId());
        return fatura;
     }

     public Fatura recuperar(int id) {
         return faturaDao.recuperar(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Fatura com id = " + id + " não encontrada."));
     }

    public boolean vazio() {
        return faturaDao.vazio();
    }

    public List<Fatura> recuperarTodos() {
        return faturaDao.recuperarTodos();
    }

}
