package br.com.dio.desafio.dominio;

import javax.swing.*;

public class ClientePf extends Cliente implements RegraInterface {

    public void regraNegocio() {

        if (getAge() >= 18 && getIncome() >= 2000.0 && getIncome() <= 3999.9) {
            System.out.println("Cartão Gold aprovado.");
        } else if (getAge() >= 18 && getIncome() >= 4000.0 && getIncome() <= 6999.9) {
            System.out.println("Cartão Platinum aprovado.");
        } else if (getAge() >= 18 && getIncome() >= 7000.0) {
            System.out.println("Cartão ultravioleta aprovado.");
        } else {
            System.out.println("Cartão não aprovado :(");
        }

    }
}
