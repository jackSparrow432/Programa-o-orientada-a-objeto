package Spring.SistemaDePedidos;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class SistemaDePedidosApplication {

    private List<Produto> produtos = new ArrayList<>();

    public static void main(String[] args) {
        SpringApplication.run(SistemaDePedidosApplication.class, args);
    }

    public SistemaDePedidosApplication() {
        carregarProdutos();
    }

    private void carregarProdutos() {
        try (BufferedReader leitor = new BufferedReader(new FileReader("produtos.csv"))) {
            int contador = 0;
            String linha = leitor.readLine();
            while ((linha = leitor.readLine()) != null) {
                String[] dados = linha.split(",");
                String id = dados[0];
                String nome = dados[1];
                String preco = dados[2];
                String descricao = dados[3];
                produtos.add(new Produto(id, nome, preco, descricao));
                contador++;
            }
        } catch (IOException e) {
            System.out.println("Arquivo não encontrado ou erro ao ler.");
        }
    }

    @GetMapping("/produto")
    public List<Produto> getprodutos() {
        return produtos;
    }
}
