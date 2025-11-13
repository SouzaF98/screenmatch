public class Principal {
    public static void main(String[] args) {
        // tipo por referência: atributos são características de um Objeto
        // através do ponto final (.) a gente instancia um objeto.
        //função dentro de uma classe é um método. A maneira de é a chave.
        Filme meuFilme = new Filme();
        meuFilme.nome = "Forest Gump, o contador de História";
        meuFilme.anoDeLancamento = 1994;
        meuFilme.duracaoEmMinutos = 124;

        meuFilme.exibeFichaTecnica();
        meuFilme.avalia(8);
        meuFilme.avalia(10);
        meuFilme.avalia(5);
        System.out.println(meuFilme.somaDasAvaliacoes);
        System.out.println(meuFilme.totalDeAvaliacoes);
        System.out.println(meuFilme.pegaMedia());
        System.out.println(meuFilme);
    }

}
