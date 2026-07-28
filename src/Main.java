
class Servico {
    String titulo;
    String descricao;
    Double preco;
    Boolean estaAtivo;

    public Servico(String novoTitulo,String novodescricao,Double novopreco,Boolean novoestaAtivo){
        this.titulo=novoTitulo;
        this.descricao=novodescricao;
        this.preco=novopreco;
        this.estaAtivo=novoestaAtivo;
    }
}

class Pessoa {
    String nome;
    String morada;
    int idade;

    public Pessoa( String novoNome, String novaMorada, int novaidade){
      this.nome = novoNome;
      this.morada = novaMorada;
      this.idade = novaidade;
    }

}

public class Main {
    public static void main(String[] args) {

        Servico servico01 = new Servico("Formação em Java","nivel avançado",49.99, true);

        Servico servico02 = new Servico("Criação de Logótipo","nivel basico",49.99, false);

         Pessoa ismar = new Pessoa("ismar","São pedro",21);
        // String name = "stiven";
        //   int eidge = 21 ;
        // System.out.print("Nome: "+name + " Idade:  " + eidge +" " +ismar.nome);

        System.out.println("-------------servico01----------");
        System.out.println("Titulo: "+ servico01.titulo);
        System.out.println("descricao : "+ servico01.descricao);
        System.out.println("preco  : "+ servico01.preco);
        System.out.println("estaAtivo estaAtivo  : "+ servico01.estaAtivo);
        System.out.println("++++++++++++++++++++++++");
        System.out.println("-------------servico01----------");
        System.out.println("Titulo: "+ servico02.titulo);
        System.out.println("descricao : "+ servico02.descricao);
        System.out.println("preco  : "+ servico02.preco);
        System.out.println("estaAtivo estaAtivo  : "+ servico02.estaAtivo);
        System.out.println("++++++++++++++++++++++++");
        System.out.println("-----------Desafio Bónus------------");
        System.out.println("O "+ismar.nome+" comprou o serviço "+servico01.titulo+" por "+servico01.preco+" CVE");
        System.out.println("++++++++++++++++++++++++");


        
    }
}