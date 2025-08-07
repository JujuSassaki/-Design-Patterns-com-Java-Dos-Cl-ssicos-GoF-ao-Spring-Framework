
public class DesignPatternsApp {
    public static void main(String[] args) {
        System.out.println("=== EXPLORANDO PADRÕES DE PROJETO EM JAVA ===\n");
        
        // Demonstração do padrão Singleton
        demonstrarSingleton();
        
        // Demonstração do padrão Strategy
        demonstrarStrategy();
        
        // Demonstração do padrão Facade
        demonstrarFacade();
    }
    
    private static void demonstrarSingleton() {
        System.out.println("🔹 PADRÃO SINGLETON");
        System.out.println("Garante que uma classe tenha apenas uma instância global.\n");
        
        // Configuração da aplicação (Singleton)
        ConfiguracaoApp config1 = ConfiguracaoApp.getInstance();
        ConfiguracaoApp config2 = ConfiguracaoApp.getInstance();
        
        config1.setNomeApp("Sistema de Vendas");
        config1.setVersao("1.0.0");
        
        System.out.println("Config1 - App: " + config1.getNomeApp() + ", Versão: " + config1.getVersao());
        System.out.println("Config2 - App: " + config2.getNomeApp() + ", Versão: " + config2.getVersao());
        System.out.println("São a mesma instância? " + (config1 == config2));
        
        // Logger (Singleton Thread-Safe)
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();
        
        logger1.info("Primeira mensagem de log");
        logger2.warning("Segunda mensagem de log");
        
        System.out.println("Logger - mesma instância? " + (logger1 == logger2));
        System.out.println();
    }
    
    private static void demonstrarStrategy() {
        System.out.println("🔹 PADRÃO STRATEGY");
        System.out.println("Define família de algoritmos e os torna intercambiáveis.\n");
        
        // Calculadora de impostos usando Strategy
        CalculadoraImposto calculadora = new CalculadoraImposto();
        double valor = 1000.0;
        
        // Testando diferentes estratégias de cálculo
        calculadora.setEstrategia(new ImpostoPessoaFisica());
        System.out.printf("Pessoa Física - Valor: R$%.2f, Imposto: R$%.2f\n", 
            valor, calculadora.calcular(valor));
        
        calculadora.setEstrategia(new ImpostoPessoaJuridica());
        System.out.printf("Pessoa Jurídica - Valor: R$%.2f, Imposto: R$%.2f\n", 
            valor, calculadora.calcular(valor));
        
        calculadora.setEstrategia(new ImpostoMicroempresa());
        System.out.printf("Microempresa - Valor: R$%.2f, Imposto: R$%.2f\n", 
            valor, calculadora.calcular(valor));
        
        // Sistema de notificações usando Strategy
        System.out.println("\n--- Sistema de Notificações ---");
        GerenciadorNotificacao gerenciador = new GerenciadorNotificacao();
        
        gerenciador.setEstrategia(new NotificacaoEmail());
        gerenciador.enviarNotificacao("Bem-vindo ao sistema!", "usuario@email.com");
        
        gerenciador.setEstrategia(new NotificacaoSMS());
        gerenciador.enviarNotificacao("Código de verificação: 12345", "+5511999999999");
        
        gerenciador.setEstrategia(new NotificacaoPush());
        gerenciador.enviarNotificacao("Nova mensagem recebida!", "device123");
        
        System.out.println();
    }
    
    private static void demonstrarFacade() {
        System.out.println("🔹 PADRÃO FACADE");
        System.out.println("Fornece interface simplificada para um subsistema complexo.\n");
        
        // Sistema de e-commerce usando Facade
        EcommerceFacade ecommerce = new EcommerceFacade();
        
        // Operação complexa simplificada em uma única chamada
        boolean sucessoCompra = ecommerce.processarCompra(
            12345, // ID do produto
            2,     // quantidade
            "4111111111111111", // cartão
            "João Silva",       // nome
            "12345-678"        // CEP
        );
        
        if (sucessoCompra) {
            System.out.println("✅ Compra processada com sucesso!");
        } else {
            System.out.println("❌ Erro no processamento da compra.");
        }
        
        // Sistema bancário usando Facade
        System.out.println("\n--- Sistema Bancário ---");
        SistemaBancarioFacade banco = new SistemaBancarioFacade();
        
        banco.criarConta("12345", "Maria Silva", 1000.0);
        banco.depositar("12345", 500.0);
        banco.sacar("12345", 200.0);
        banco.consultarSaldo("12345");
        
        System.out.println();
    }
}

}

// Interface Strategy para cálculo de impostos
interface EstrategiaImposto {
    double calcular(double valor);
    String getDescricao();
}

// Implementações concretas das estratégias
class ImpostoPessoaFisica implements EstrategiaImposto {
    @Override
    public double calcular(double valor) {
        if (valor <= 1903.98) return 0;
        if (valor <= 2826.65) return valor * 0.075;
        if (valor <= 3751.05) return valor * 0.15;
        if (valor <= 4664.68) return valor * 0.225;
        return valor * 0.275;
    }
    
    @Override
    public String getDescricao() {
        return "Imposto de Renda Pessoa Física";
    }
}

class ImpostoPessoaJuridica implements EstrategiaImposto {
    @Override
    public double calcular(double valor) {
        return valor * 0.25; // 25% para pessoa jurídica
    }
    
    @Override
    public String getDescricao() {
        return "Imposto de Renda Pessoa Jurídica";
    }
}

class ImpostoMicroempresa implements EstrategiaImposto {
    @Override
    public double calcular(double valor) {
        return valor * 0.06; // 6% Simples Nacional
    }
    
    @Override
    public String getDescricao() {
        return "Simples Nacional - Microempresa";
    }
}

// Context para cálculo de impostos
class CalculadoraImposto {
    private EstrategiaImposto estrategia;
    
    public void setEstrategia(EstrategiaImposto estrategia) {
        this.estrategia = estrategia;
    }
    
    public double calcular(double valor) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de imposto não definida!");
        }
        return estrategia.calcular(valor);
    }
    
    public String getDescricaoEstrategia() {
        return estrategia != null ? estrategia.getDescricao() : "Nenhuma estratégia definida";
    }
}

// Strategy para notificações
interface EstrategiaNotificacao {
    void enviar(String mensagem, String destinatario);
    String getTipo();
}

class NotificacaoEmail implements EstrategiaNotificacao {
    @Override
    public void enviar(String mensagem, String destinatario) {
        System.out.println("📧 Email enviado para " + destinatario + ": " + mensagem);
    }
    
    @Override
    public String getTipo() {
        return "EMAIL";
    }
}

class NotificacaoSMS implements EstrategiaNotificacao {
    @Override
    public void enviar(String mensagem, String destinatario) {
        System.out.println("📱 SMS enviado para " + destinatario + ": " + mensagem);
    }
    
    @Override
    public String getTipo() {
        return "SMS";
    }
}

class NotificacaoPush implements EstrategiaNotificacao {
    @Override
    public void enviar(String mensagem, String destinatario) {
        System.out.println("🔔 Push enviado para device " + destinatario + ": " + mensagem);
    }
    
    @Override
    public String getTipo() {
        return "PUSH";
    }
}

class GerenciadorNotificacao {
    private EstrategiaNotificacao estrategia;
    
    public void setEstrategia(EstrategiaNotificacao estrategia) {
        this.estrategia = estrategia;
    }
    
    public void enviarNotificacao(String mensagem, String destinatario) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de notificação não definida!");
        }
        estrategia.enviar(mensagem, destinatario);
    }
}

// ========== PADRÃO FACADE ==========

// Subsistemas complexos que serão "escondidos" pelo Facade

// Sistema de Estoque
class SistemaEstoque {
    public boolean verificarDisponibilidade(int produtoId, int quantidade) {
        System.out.println("🏪 Verificando estoque do produto " + produtoId + " (qtd: " + quantidade + ")");
        return true; // Simulação: sempre disponível
    }
    
    public void reservarProduto(int produtoId, int quantidade) {
        System.out.println("📦 Produto " + produtoId + " reservado (qtd: " + quantidade + ")");
    }
}

// Sistema de Pagamento
class SistemaPagamento {
    public boolean processarPagamento(String numeroCartao, double valor) {
        System.out.println("💳 Processando pagamento - Cartão: ****" + numeroCartao.substring(numeroCartao.length() - 4) + 
                          " - Valor: R$" + String.format("%.2f", valor));
        return true; // Simulação: sempre aprovado
    }
}

// Sistema de Entrega
class SistemaEntrega {
    public void calcularFrete(String cep, double peso) {
        System.out.println("🚚 Calculando frete para " + cep + " (peso: " + peso + "kg)");
    }
    
    public void agendarEntrega(String endereco) {
        System.out.println("📅 Entrega agendada para: " + endereco);
    }
}

// Sistema de Notificação de Pedidos
class SistemaNotificacaoPedido {
    public void enviarConfirmacao(String cliente, int pedidoId) {
        System.out.println("📧 Confirmação enviada para " + cliente + " - Pedido #" + pedidoId);
    }
}

// FACADE - Simplifica as operações complexas
class EcommerceFacade {
    private SistemaEstoque estoque;
    private SistemaPagamento pagamento;
    private SistemaEntrega entrega;
    private SistemaNotificacaoPedido notificacao;
    
    public EcommerceFacade() {
        this.estoque = new SistemaEstoque();
        this.pagamento = new SistemaPagamento();
        this.entrega = new SistemaEntrega();
        this.notificacao = new SistemaNotificacaoPedido();
    }
    
    public boolean processarCompra(int produtoId, int quantidade, String numeroCartao, 
                                 String nomeCliente, String cep) {
        System.out.println("🛒 Iniciando processamento da compra...");
        
        try {
            // 1. Verificar estoque
            if (!estoque.verificarDisponibilidade(produtoId, quantidade)) {
                System.out.println("❌ Produto indisponível!");
                return false;
            }
            
            // 2. Reservar produto
            estoque.reservarProduto(produtoId, quantidade);
            
            // 3. Calcular valor (simulado)
            double valorTotal = quantidade * 99.99; // Preço fixo para simulação
            
            // 4. Processar pagamento
            if (!pagamento.processarPagamento(numeroCartao, valorTotal)) {
                System.out.println("❌ Pagamento rejeitado!");
                return false;
            }
            
            // 5. Calcular frete e agendar entrega
            entrega.calcularFrete(cep, quantidade * 0.5);
            entrega.agendarEntrega("Endereço correspondente ao CEP: " + cep);
            
            // 6. Enviar confirmação
            int pedidoId = (int) (Math.random() * 10000);
            notificacao.enviarConfirmacao(nomeCliente, pedidoId);
            
            return true;
            
        } catch (Exception e) {
            System.out.println("❌ Erro no processamento: " + e.getMessage());
            return false;
        }
    }
}

// Exemplo adicional de Facade - Sistema Bancário
class SistemaAutenticacao {
    public boolean autenticar(String conta, String senha) {
        System.out.println("🔐 Autenticando conta: " + conta);
        return true; // Simulação
    }
}

class SistemaConta {
    public void criarConta(String numero, String titular, double saldoInicial) {
        System.out.println("👤 Conta criada - Número: " + numero + ", Titular: " + titular + 
                          ", Saldo inicial: R$" + String.format("%.2f", saldoInicial));
    }
    
    public double consultarSaldo(String conta) {
        double saldo = 1300.0; // Simulação
        System.out.println("💰 Saldo da conta " + conta + ": R$" + String.format("%.2f", saldo));
        return saldo;
    }
}

class SistemaTransacao {
    public boolean depositar(String conta, double valor) {
        System.out.println("⬆️ Depósito realizado - Conta: " + conta + ", Valor: R$" + String.format("%.2f", valor));
        return true;
    }
    
    public boolean sacar(String conta, double valor) {
        System.out.println("⬇️ Saque realizado - Conta: " + conta + ", Valor: R$" + String.format("%.2f", valor));
        return true;
    }
}

class SistemaBancarioFacade {
    private SistemaAutenticacao autenticacao;
    private SistemaConta conta;
    private SistemaTransacao transacao;
    
    public SistemaBancarioFacade() {
        this.autenticacao = new SistemaAutenticacao();
        this.conta = new SistemaConta();
        this.transacao = new SistemaTransacao();
    }
    
    public void criarConta(String numero, String titular, double saldoInicial) {
        System.out.println("🏦 Iniciando criação de conta...");
        conta.criarConta(numero, titular, saldoInicial);
    }
    
    public void depositar(String numeroConta, double valor) {
        if (autenticacao.autenticar(numeroConta, "senha123")) {
            transacao.depositar(numeroConta, valor);
        }
    }
    
    public void sacar(String numeroConta, double valor) {
        if (autenticacao.autenticar(numeroConta, "senha123")) {
            transacao.sacar(numeroConta, valor);
        }
    }
    
    public void consultarSaldo(String numeroConta) {
        if (autenticacao.autenticar(numeroConta, "senha123")) {
            conta.consultarSaldo(numeroConta);
        }
    }
}

// ========== CLASSE UTILITÁRIA ==========
class PatternUtils {
    public static void separador() {
        System.out.println("─".repeat(50));
    }
    
    public static void titulo(String titulo) {
        System.out.println("=== " + titulo.toUpperCase() + " ===");
    }
}