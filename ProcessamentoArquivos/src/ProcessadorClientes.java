// ProcessadorClientes.java
public class ProcessadorClientes extends ProcessadorArquivo {

    private String nomeArquivo = "clientes_2024.csv";

    @Override
    protected void validarEstrutura() {
        System.out.println("[CLIENTES] Validando estrutura do arquivo de clientes");
        System.out.println("   -> Verificando colunas: nome, CPF, e-mail, telefone");
        System.out.println("   -> Validando formato do CPF");
        System.out.println("   -> Verificando formato de e-mail");
        System.out.println("   -> Validando telefone (DDD + número)");
    }

    @Override
    protected void lerDados() {
        System.out.println("[CLIENTES] Lendo dados do arquivo de clientes");
        System.out.println("   -> João Silva | 123.456.789-00 | joao@email.com | (11) 99999-1111");
        System.out.println("   -> Maria Santos | 987.654.321-00 | maria@email.com | (11) 99999-2222");
        System.out.println("   -> Total de 2 registros lidos");
    }

    @Override
    protected void processarDados() {
        System.out.println("[CLIENTES] Processando dados dos clientes");
        System.out.println("   -> Validando CPFs duplicados");
        System.out.println("   -> Normalizando formato de telefone");
        System.out.println("   -> Verificando e-mails já cadastrados");
        System.out.println("   -> 2 clientes validados com sucesso");
    }

    @Override
    protected String getTipoArquivo() {
        return "ARQUIVO DE CLIENTES";
    }

    @Override
    protected String getNomeArquivo() {
        return nomeArquivo;
    }
}