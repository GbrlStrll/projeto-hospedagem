package com.carlosribeiro.projeto.model;

import com.carlosribeiro.projeto.annotation.Id;
import com.carlosribeiro.projeto.util.Util;

import java.io.Serializable;
import java.time.LocalDate;

public class Fatura implements Serializable {
    @Id
    private int id;
    private double valorPago;
    private LocalDate dataPagamento;
    private Hospedagem hospedagem;

    public Fatura(LocalDate dataPagamento, Hospedagem hospedagem) {
        this.dataPagamento = dataPagamento;
        this.hospedagem = hospedagem;
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
        this.id = id;
    }

    public double getValorPago() {
        return valorPago;
    }

    public void setValorPago(double valorPago) {
        this.valorPago = valorPago;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public Hospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(Hospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public String toString() {
        return "Id = " + id +
        "  Valor pago = " + Util.formatarMoeda(valorPago) +
        "  Data do pagamento = " + Util.formatarData(dataPagamento) +
        "  Hospedagem = " + hospedagem.getId() +
        "  Cliente = " + hospedagem.getCliente().getNome();
    }

}
