package br.com.alura.buscaCEP.main;

import br.com.alura.buscaCEP.models.Endereco;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        String busca = "";
        ConsultaCep consultaCep = new ConsultaCep();

        Menu menu = new Menu();
        var cep = menu.mostraMenu();

        try {
            Endereco endereco = consultaCep.buscaEndereco(cep);
            System.out.println(endereco);
            GerarArq gerarArq = new GerarArq();
            gerarArq.criarArq(endereco);
        } catch (RuntimeException | IOException e){
            System.out.println(e.getMessage());
        }

    }
}

