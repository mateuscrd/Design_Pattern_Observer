package com.pattern.observer;

import com.pattern.observer.model.Estoque;
import com.pattern.observer.model.Gerente;

import java.math.BigDecimal;

@@SpringBootApplication
public class ObserverApplication {
    public static void main(String[] args) {
        SpringApplication.run(ObserverApplication.class, args);

        BigDecimal valorIncial = new BigDecimal("1100.00");
        BigDecimal desconto = new BigDecimal("10.00");
        Gerente gerente = new Gerente("João");
        Estoque estoque = new Estoque("Camiseta", valorIncial, desconto);
        estoque.attach(gerente);
        estoque.setValor(valorIncial);
    }
}