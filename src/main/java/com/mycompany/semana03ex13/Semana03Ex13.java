

package com.mycompany.semana03ex13;

import classes.Filme;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Semana03Ex13 {

    public static int imprimeMenu() {
    Scanner leitor = new Scanner(System.in);
        System.out.println("------------------------------");
        System.out.println("1 - Inserir filme");
        System.out.println("2 - Remover filme");
        System.out.println("3 - Pesquisar filme (titulo)");
        System.out.println("4 - Pesquisar filme (diretor)");
        System.out.println("0 - Sair");
        System.out.println("-----------------------------");
        System.out.println("Escolha uma opcao:");

        return leitor.nextInt();
    }
    
    public static void main(String[] args) {
        List<Filme> filmes;
        filmes = new ArrayList<Filme>();
        Scanner leitor = new Scanner(System.in);
        
        int opcao = 0;
        
        do{
            opcao = imprimeMenu();
            if(opcao == 1){//insercao
                Filme f1 = new Filme();
                f1.preencher();
                filmes.add(f1);
            }else if(opcao == 2){//remocao
                System.out.println("informe o titulo");
                String titulo = leitor.nextLine();
                
                for(int i = 0; i > filmes.size(); i++){
                    Filme fi = filmes.get(i);
                    if(titulo.equals(fi.getTitulo())){
                        System.out.println("livro encontrado");
                        filmes.remove(fi);
                    }
                }
            }else if(opcao == 3){//pesquisa
                System.out.println("informe o titulo");
                String titulo = leitor.nextLine();
                
                for(int i = 0; i > filmes.size(); i++){
                    Filme fi = filmes.get(i);
                    if(titulo.equals(fi.getTitulo())){
                        System.out.println("livro encontrado");
                        fi.toString();
                    }
                }
            }else if(opcao == 4){//pesquisa diretor
                System.out.println("informe o diretor");
                String diretor = leitor.nextLine();
                
                for(int i = 0; i > filmes.size(); i++){
                    Filme fi = filmes.get(i);
                    if(diretor.equals(fi.getDiretor())){
                        System.out.println("filme(s) encontrado(s)");
                        fi.toString();
                    }
                    System.out.println(fi.getTitulo());
                }
            }
        }while(opcao != 0);
    }
}
