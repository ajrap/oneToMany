package com.prf.onetomany.exception;

// CLASSE RESPONSÁVEL POR LANÇAR UMA EXCEÇÃO CASO O MORADOR NÃO SEJA ENCONTRADO
public class MoradorNotFoundException extends RuntimeException {
    public MoradorNotFoundException(String s) {
    }
}
