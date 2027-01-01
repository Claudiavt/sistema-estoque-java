import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Estoque {

    private List<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo.");

        }
        for(Produto produtoCadastrado:produtos){
            if (produtoCadastrado.getNome().trim().equalsIgnoreCase(produto.getNome().trim())){
                throw new IllegalArgumentException("Este produto já está cadastrado.");
            }
        }
        produtos.add(produto);
    }

    public void removerProduto(Produto produto){
        if (produto == null || !produtos.contains(produto)) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }
        produtos.remove(produto);

    }

    public List<Produto> listarProdutos() {
        return Collections.unmodifiableList(produtos);
    }

    public Produto buscaProduto(int codigo){
        for (Produto produto:produtos){
            if (produto.getCodigo() == codigo) {
                return produto;

            }
        }
        return null;
    }
}
