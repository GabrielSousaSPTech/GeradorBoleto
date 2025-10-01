package com.GeradorBoleto.exception;

public class BoletosNaoEncontradosException extends RuntimeException {
    public BoletosNaoEncontradosException() {
        super("Boletos não encontrados.");
    }

    public BoletosNaoEncontradosException(Long id){
        super("Boleto com o id: "+id+", não encontrado");
    }
}
