
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // Criando a lista de produtos
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Notebook", 3500.00));
        produtos.add(new Produto("Mouse", 80.00));
        produtos.add(new Produto("Teclado", 150.00));
        produtos.add(new Produto("Monitor", 1200.00));
        produtos.add(new Produto("Headset", 95.00));
        produtos.add(new Produto("Celular", 2500.00));
        produtos.add(new Produto("Webcam", 180.00));
        produtos.add(new Produto("Mousepad", 40.00));

        // 1. Exibir todos os produtos
        System.out.println("===== CATÁLOGO DE PRODUTOS =====");

        produtos.forEach(System.out::println);

        // 2. Filtrar produtos acima de R$ 100
        List<Produto> produtosFiltrados = produtos.stream()
                .filter(p -> p.getPreco() > 100)
                .collect(Collectors.toList());

        System.out.println("\n===== PRODUTOS ACIMA DE R$ 100 =====");

        produtosFiltrados.forEach(System.out::println);

        // 3. Ordenar produtos pelo nome
        List<Produto> produtosOrdenados = produtos.stream()
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());

        System.out.println("\n===== PRODUTOS EM ORDEM ALFABÉTICA =====");

        produtosOrdenados.forEach(System.out::println);

        // 4. Buscar produto utilizando Optional e findFirst()
        Optional<Produto> produtoEncontrado = produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase("Notebook"))
                .findFirst();

        System.out.println("\n===== BUSCA DE PRODUTO =====");

        // 5. Tratar resultado com ifPresentOrElse()
        produtoEncontrado.ifPresentOrElse(
                produto -> System.out.println("Produto encontrado: " + produto),
                () -> System.out.println("Produto não encontrado!")
        );
    }
}
