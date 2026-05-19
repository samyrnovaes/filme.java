public class Main {

    public static void main(String[] args) {
        
        Filme filme1 = new Filme();
        filme1.titulo = "Duna: Parte Dois";
        filme1.diretor = "Denis Villeneuve";
        filme1.anoLancamento = 2024;
        filme1.duracao = 166;        
        filme1.nota = 8.8;
        
        
        Filme filme2 = new Filme();
        filme2.titulo = "Barbie";
        filme2.diretor = "Greta Gerwig";
        filme2.anoLancamento = 2023;
        filme2.duracao = 114;
        filme2.nota = 6.9;

        filme1.exibirDetalhes();
        filme2.exibirDetalhes();

        
        System.out.println("O filme '" + filme1.titulo + "' é recomendado? " + filme1.recomendado());
        System.out.println("O filme '" + filme2.titulo + "' é recomendado? " + filme2.recomendado());
    }
}