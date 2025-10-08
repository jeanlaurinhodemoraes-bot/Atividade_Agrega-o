package Questão7;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    public class ItemPedido {
        private String nomeProduto;
        private int quantidade;
        private double precoUnitario;

        public ItemPedido(String nomeProduto, int quantidade, double precoUnitario) {
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        public double subtotal() {
            return quantidade * precoUnitario;
        }

        @Override
        public String toString() {
            return nomeProduto + " - Qtd: " + quantidade + ", Preço: R$" + precoUnitario +
                   ", Subtotal: R$" + subtotal();
        }
    }

    private List<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(String nome, int quantidade, double preco) {
        ItemPedido item = new ItemPedido(nome, quantidade, preco);
        itens.add(item);
    }

    public double valorTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.subtotal();
        }
        return total;
    }

    public void listarItens() {
        for (ItemPedido item : itens) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        pedido.adicionarItem("Teclado", 2, 150.0);
        pedido.adicionarItem("Mouse", 1, 80.0);

        System.out.println("Itens do Pedido:");
        pedido.listarItens();

        System.out.println("\nValor Total: R$" + pedido.valorTotal());
    }
}
