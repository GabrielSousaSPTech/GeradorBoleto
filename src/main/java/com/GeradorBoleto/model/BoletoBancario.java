package com.GeradorBoleto.model;

import com.GeradorBoleto.dto.BoletoBancarioDTO;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class BoletoBancario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String banco;
    private String agencia;
    private String conta;
    @Column(unique = true, nullable = false)
    private String codigoBarra;
    private Double valor;
    private LocalDate dataVencimento;
    private String nomePagador;
    private String email;
    private String cpf;

    public BoletoBancario(BoletoBancarioDTO boleto) {
        this.banco = boleto.banco();
        this.agencia = boleto.agencia();
        this.conta = boleto.conta();
        this.codigoBarra = boleto.codigoBarra();
        this.valor = boleto.valor();
        this.dataVencimento = boleto.dataVencimento();
        this.nomePagador = boleto.nomePagador();
        this.email = boleto.email();
        this.cpf = boleto.cpf();
    }

    public BoletoBancario() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getConta() {
        return conta;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public String getCodigoBarra() {
        return codigoBarra;
    }

    public void setCodigoBarra(String codigoBarra) {
        this.codigoBarra = codigoBarra;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getNomePagador() {
        return nomePagador;
    }

    public void setNomePagador(String nomePagador) {
        this.nomePagador = nomePagador;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
