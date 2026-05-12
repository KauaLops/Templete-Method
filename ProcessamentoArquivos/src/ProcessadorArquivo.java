// ProcessadorArquivo.java
public abstract class ProcessadorArquivo {

    // Template Method - final para não ser sobrescrito
    public final void processarArquivo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("INICIANDO PROCESSAMENTO: " + getTipoArquivo());
        System.out.println("=".repeat(60));

        abrirArquivo();
        validarEstrutura();
        lerDados();
        processarDados();
        salvarResultado();
        fecharArquivo();

        System.out.println("=".repeat(60));
        System.out.println("PROCESSAMENTO FINALIZADO: " + getTipoArquivo());
        System.out.println("=".repeat(60));
    }

    // Etapas comuns (implementadas na classe base)
    protected void abrirArquivo() {
        System.out.println("[COMUM] Abrindo arquivo: " + getNomeArquivo());
    }

    protected void salvarResultado() {
        System.out.println("[COMUM] Salvando resultado do processamento em banco de dados/sistema");
    }

    protected void fecharArquivo() {
        System.out.println("[COMUM] Fechando arquivo: " + getNomeArquivo());
    }

    // Etapas variáveis (a serem implementadas pelas subclasses)
    protected abstract void validarEstrutura();
    protected abstract void lerDados();
    protected abstract void processarDados();

    // Métodos auxiliares para personalização
    protected abstract String getTipoArquivo();
    protected abstract String getNomeArquivo();
}