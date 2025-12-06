package br.com.alura.buscaCEP.main;

import java.util.Scanner;

public class Menu {

    public String mostraMenu(){
        Scanner leitura = new Scanner(System.in);
        System.out.print("Digite o CEP que deseja buscar: ");
        do{
            String cep = leitura.nextLine();
            return cep;
        } while (!leitura.hasNextLine());
    }
}
