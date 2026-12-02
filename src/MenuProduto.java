import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MenuProduto {
    
    static Scanner teclado = new Scanner(System.in);
    static ProdutoDAO dao = new ProdutoDAO();
    
    public static void main(String[] args) {
        int opcao;
        do{
            System.out.println();
            System.out.println("===PRODUTOS - EMPRESA A ===");
            System.out.println("1-Cadastrar 2-Listar 3-Alterar 4-Excluir 0-Sair");
            opcao = lerInteiro("Opcao: ");

            try {
                switch (opcao) {
                    case 1:
                        cadastrar();
                        break;
                    case 2:
                        listar();
                        break;
                    case 3:
                        alterar();
                        break;
                    case 4: 
                        excluir();
                        break;
                    case 0:
                        System.out.println("Fim do Programa...");
                        break;
                    default:
                        System.out.println("Opcao Inválida!!!");
                }
            }catch (SQLException e) {
                System.out.println("Erro no Banco de Dados!!!!" + e.getMessage());
            }
        } while  (opcao != 0);
    }
    
    static void cadastrar() throws SQLException {
        String codigo = lerTexto("Codigo: ");
        String descricao = lerTexto("Descricao: ");
        double preco = lerDecimal("Preco (R$): ");
        int estoque = lerInteiro("Estoque: ");

        Produto p = new Produto(0, codigo, descricao, preco, estoque);
        dao.inserir(p);
        System.out.println("Produto Cadastrado!");
    }

    static void listar() throws SQLException {
        List<Produto> produtos = dao.listar();
        System.out.printf("%-4s %-9s %-28s %10s %8s%n", 
                        "ID", "Codigo","Descricao","Preco","Estoque");
        for (Produto p : produtos) {
            System.out.printf("%-4s %-9s %-28s %10.2f %8d%n",
                    p.getId(), p.getCodigo(), p.getDescricao(),
                    p.getPreco(), p.getEstoque());
        }
        System.out.println(produtos.size() + "produto(s).");
    }

    static void alterar() throws SQLException {
        int id = lerInteiro("ID do Produto: ");
        String descricao = lerTexto("Nova Descricao: ");
        double preco = lerDecimal("Novo Preco (R$): ");
        int estoque = lerInteiro("Novo Estoque: ");

        Produto p = new Produto(id,"", descricao, preco, estoque);
        if(dao.atualizar(p) >0){
            System.out.println("Prouto Alterado!");
        }else{
            System.out.println("Nenhum produto com o ID " + id + ".");1
        }
    }

    static void excluir() throws SQLException{
        int id = lerInteiro("ID do Produto: ");
        String resposta = lerTexto("Confirma a exclusao (S/N)? ");
        if(resposta.equalsIgnoreCase("S")){
            if(dao.excluir(id) > 0){
                System.out.println("Prosuto Excluido!");
            }else{
                System.out.println("Nenhhum produto com o ID " + id + ".");
            }
        }
    }

    static String lerTexto(String pergunta){
        System.out.println(pergunta);
        return teclado.nextLine().trim();
    }

    static int lerInteiro(String pergunta){
        while (true){
            try{
                return Integer.parseInt(lerTexto(pergunta));
            } catch (NumberFormatException e){
                System.out.println("Digite um Numero Inteiro. ");
            }
        }
    }

    static double lerDecimal(String pergunta){
        while (true) {
            try {
                return Double.parseDouble(lerTexto(pergunta).replace(",", "."));
            }catch (NumberFormatException e) {
                System.out.println("Digite um Numero, por exemplo 37.50.");
            }
        }
    }
}
