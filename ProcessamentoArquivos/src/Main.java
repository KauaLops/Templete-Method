// Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE PROCESSAMENTO DE ARQUIVOS CORPORATIVO       ║");
        System.out.println("║            Padrão de Projeto: TEMPLATE METHOD              ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        // Processador de Clientes
        System.out.println("\n\n>>> CENÁRIO 1: Processando arquivo de clientes");
        ProcessadorArquivo processadorClientes = new ProcessadorClientes();
        processadorClientes.processarArquivo();

        // Processador de Produtos
        System.out.println("\n\n>>> CENÁRIO 2: Processando arquivo de produtos");
        ProcessadorArquivo processadorProdutos = new ProcessadorProdutos();
        processadorProdutos.processarArquivo();

        // Processador de Vendas
        System.out.println("\n\n>>> CENÁRIO 3: Processando arquivo de vendas");
        ProcessadorArquivo processadorVendas = new ProcessadorVendas();
        processadorVendas.processarArquivo();

        // Demonstração do padrão Template Method
        System.out.println("\n\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              EVIDÊNCIAS DO PADRÃO TEMPLATE METHOD           ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ ✓ Template method 'processarArquivo()' é FINAL              ║");
        System.out.println("║ ✓ Fluxo padronizado definido UMA ÚNICA vez na classe base   ║");
        System.out.println("║ ✓ Etapas comuns implementadas na CLASSE ABSTRATA            ║");
        System.out.println("║ ✓ Etapas variáveis implementadas nas CLASSES CONCRETAS      ║");
        System.out.println("║ ✓ Todas as subclasses seguem a MESMA ORDEM de processamento ║");
        System.out.println("║ ✓ Zero repetição de código do fluxo principal               ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}