// ProcessadorVendas.java
public class ProcessadorVendas extends ProcessadorArquivo {

    private String nomeArquivo = "vendas_2024.xml";

    @Override
    protected void validarEstrutura() {
        System.out.println("[VENDAS] Validando estrutura do arquivo de vendas");
        System.out.println("   -> Verificando colunas: data, produto, quantidade, valor total");
        System.out.println("   -> Validando formato da data (DD/MM/AAAA)");
        System.out.println("   -> Verificando produto existente no catálogo");
        System.out.println("   -> Validando quantidade > 0");
        System.out.println("   -> Verificando se valor total = preço unitário * quantidade");
    }

    @Override
    protected void lerDados() {
        System.out.println("[VENDAS] Lendo dados do arquivo de vendas");
        System.out.println("   -> 15/10/2024 | Notebook Dell | 2 | R$ 9.000,00");
        System.out.println("   -> 15/10/2024 | Mouse Gamer | 5 | R$ 1.250,00");
        System.out.println("   -> 16/10/2024 | Teclado Mecânico | 3 | R$ 1.050,00");
        System.out.println("   -> 16/10/2024 | Notebook Dell | 1 | R$ 4.500,00");
        System.out.println("   -> Total de 4 registros lidos");
    }

    @Override
    protected void processarDados() {
        System.out.println("[VENDAS] Processando dados das vendas");
        System.out.println("   -> Calculando faturamento total: R$ 15.800,00");
        System.out.println("   -> Identificando produtos mais vendidos");
        System.out.println("   -> Calculando ticket médio");
        System.out.println("   -> Gerando relatório de vendas por período");
        System.out.println("   -> 4 vendas processadas com sucesso");
    }

    @Override
    protected String getTipoArquivo() {
        return "ARQUIVO DE VENDAS";
    }

    @Override
    protected String getNomeArquivo() {
        return nomeArquivo;
    }
}