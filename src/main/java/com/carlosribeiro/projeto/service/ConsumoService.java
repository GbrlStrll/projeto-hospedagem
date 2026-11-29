package com.carlosribeiro.projeto.service;

import com.carlosribeiro.projeto.annotation.Autowired;
import com.carlosribeiro.projeto.dao.ConsumoDao;
import com.carlosribeiro.projeto.exception.EntidadeNaoEncontradaException;
import com.carlosribeiro.projeto.exception.HospedagemComFaturaException;
import com.carlosribeiro.projeto.exception.QuantidadeDeConsumoInvalidaException;
import com.carlosribeiro.projeto.model.Consumo;
import com.carlosribeiro.projeto.model.Hospedagem;

import java.util.List;

public class ConsumoService {

    @Autowired
    private ConsumoDao consumoDao;
    @Autowired
    private HospedagemService hospedagemService;

    public Consumo cadastrar(Consumo consumo) {
        if (consumo.getQuantidade() <= 0) {
            throw new QuantidadeDeConsumoInvalidaException(
                "A quantidade do consumo deve ser maior do que zero.");
        }
        if (consumo.getHospedagem().getFatura() != null) {
            throw new HospedagemComFaturaException(
                "Esta hospedagem já possui fatura, logo não pode receber consumos.");
        }
        consumo.setPreco(consumo.getProduto().getPreco());
        consumo.getHospedagem().getConsumos().add(consumo);
        consumo.getProduto().getConsumos().add(consumo);
        return consumoDao.cadastrar(consumo);
    }

     public Consumo remover(int id) {
        Consumo consumo = recuperar(id);
        if (consumo.getHospedagem().getFatura() != null) {
            throw new HospedagemComFaturaException(
                "A hospedagem deste consumo já possui fatura, logo ele não pode ser removido.");
        }
        consumo.getHospedagem().getConsumos().remove(consumo);
        consumo.getProduto().getConsumos().remove(consumo);
        consumoDao.remover(consumo.getId());
        return consumo;
     }

     public Consumo recuperar(int id) {
         return consumoDao.recuperar(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Consumo com id = " + id + " não encontrado."));
     }

     public List<Consumo> recuperarTodosOsConsumosDeUmaHospedagem(int id) {
         Hospedagem hospedagem = hospedagemService.recuperar(id);
         return hospedagem.getConsumos();
     }

    public boolean vazio() {
        return consumoDao.vazio();
    }

    public List<Consumo> recuperarTodos() {
        return consumoDao.recuperarTodos();
    }

}
