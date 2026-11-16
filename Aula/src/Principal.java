public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();

        meuFilme.nome = "Tartarugas ninjas";
        meuFilme.anoDeLancamento = 2017;
        meuFilme.somaDasAvaliacoes = 0;
        meuFilme.duracaoEmMinutos = 120;
        meuFilme.incluidoNoPlano = true;

        meuFilme.exibiFichaTecnica();

        meuFilme.avalia(8);
        meuFilme.avalia(8);
        meuFilme.avalia(8);
        System.out.println(meuFilme.somaDasAvaliacoes);
        System.out.println(meuFilme.totalDeAvaliacoes);
        System.out.println(meuFilme.pegaMedia());
    }
}
