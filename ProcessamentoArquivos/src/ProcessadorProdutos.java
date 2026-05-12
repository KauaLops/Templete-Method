// ProcessadorProdutos.java
public class ProcessadorProdutos extends ProcessadorArquivo {

    private String nomeArquivo = "produtos_2024.json";

    @Override
    protected void validarEstrutura() {
        System.out.println("[PRODUTOS] Validando estrutura do arquivo de produtos");
        System.out.println("   -> Verificando colunas: código, descrição, preço, estoque");
        System.out.println("   -> Validando código do produto (formato ALF-####)");
        System.out.println("   -> Verificando preço > 0");
        System.out.println("   -> Validando quantidade em estoque >= 0");
    }

    @Override
    protected void lerDados() {
        System.out.println("[PRODUTOS] Lendo dados do arquivo de produtos");
        System.out.println("   -> PROD-001 | Notebook Dell | R$ 4.500,00 | 50 unidades");
        System.out.println("   -> PROD-002 | Mouse Gamer | R$ 250,00 | 200 unidades");
        System.out.println("   -> PROD-003 | Teclado Mecânico | R$ 350,00 | 150 unidades");
        System.out.println("   -> Total de 3 registros lidos");
    }

    @Override
    protected void processarDados() {
        System.out.println("[PRODUTOS] Processando dados dos produtos");
        System.out.println("   -> Verificando códigos duplicados");
        System.out.println("   -> Calculando valor total do estoque");
        System.out.println("   -> Aplicando margem de lucro padrão");
        System.out.println("   -> 3 produtos processados com sucesso");
    }

    @Override
    protected String getTipoArquivo() {
        return "ARQUIVO DE PRODUTOS";
    }

    @Override
    protected String getNomeArquivo() {
        return nomeArquivo;
    }
}