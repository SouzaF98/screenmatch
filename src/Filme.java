public class Filme {
    //Inicio de POO: Um dos pilares é abstração(o que é comum no conteúdo?)
    //Classe específica o conteúdo de um
    //atalhos usados: shift + f6 é para mudar o nome de uma variável em todos os lugares juntos
    String nome;
    int anoDeLancamento;
    boolean incluidoNoPlano;
    double somaDasAvaliacoes;
    int totalDeAvaliacoes;
    int duracaoEmMinutos;

    // criando método sem retorno (void)

    void exibeFichaTecnica(){
        System.out.println("Nome: " + nome);
        System.out.println("Ano de lancamento: " + anoDeLancamento);

    }
    void avalia(double nota){
        somaDasAvaliacoes += nota;
        totalDeAvaliacoes++;
    }

    double pegaMedia(){
        return somaDasAvaliacoes / totalDeAvaliacoes;
    }

}
