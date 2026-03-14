
package classes;

import java.util.Scanner;


public class Filme {

    //atributos
    private String titulo;
    private String diretor;
    private double duracao;
    private double preco;

    
    //construtores
    public Filme() {
        this.titulo = "";
        this.diretor = "";
        this.duracao = 0.0;
        this.preco = 0.0;
    }
    
    public Filme(String titulo, String diretor, double duracao, double preco) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.duracao = duracao;
        this.preco = preco;
    }
    
    //preencher
    public void preencher(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("preencha os dados do filme");
        
        System.out.println("informe o titulo");
        this.titulo = leitor.nextLine();
        System.out.println("informe o diretor");
        this.diretor = leitor.nextLine();
        System.out.println("informe a duracao");
        this.duracao = leitor.nextDouble();
        System.out.println("informe o preco");
        this.preco = leitor.nextDouble();
        
    }
    
    //tostring
    @Override
    public String toString(){
        return "filme {titulo: " + this.titulo + ", diretor: " + this.diretor + ", duracao: " + this.duracao + ", preco : " + this.preco + "}" ;
    }
    
    //getters e setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
    
    
    
}
