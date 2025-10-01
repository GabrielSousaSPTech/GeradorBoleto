package com.GeradorBoleto.exception;

public class CodigoBarraDuplicadoException extends RuntimeException {
    public CodigoBarraDuplicadoException() {

        super("Código de Barras já está atribuido a um boleto");
    }
}
