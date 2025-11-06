import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = List.of(
                new Produto("Monitor", 1200.0),
                new Produto("Mouse", 80.0),
                new Produto("Teclado", 150.0),
                new Produto("Notebook", 4500.0),
                new Produto("Cabo HDMI", 50.0)
        );

        List<Produto> produtosCaros = produtos.stream()
                .filter(p -> p.getPreco() > 100)
                .collect(Collectors.toList());

        System.out.println("Produtos com preço maior que 100:");
        produtosCaros.forEach(System.out::println);

        List<Produto> produtosOrdenados = produtos.stream()
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());

        System.out.println("\nProdutos ordenados por nome:");
        produtosOrdenados.forEach(System.out::println);

        String nomeBusca = "Notebook";
        Optional<Produto> produtoEncontrado = produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nomeBusca))
                .findFirst();

        System.out.println("\nResultado da busca:");
        produtoEncontrado.ifPresentOrElse(
                p -> System.out.println("Produto encontrado: " + p.getNome() + " - R$" + p.getPreco()),
                () -> System.out.println("Produto não encontrado.")
        );
    }
}
