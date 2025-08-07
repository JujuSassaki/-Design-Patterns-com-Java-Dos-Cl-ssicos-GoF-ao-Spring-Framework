
class ConfiguracaoApp {
    private static ConfiguracaoApp instancia;
    private String nomeApp;
    private String versao;
    private String ambiente;
    
    private ConfiguracaoApp() {
        // Construtor privado impede instanciação externa
        this.ambiente = "desenvolvimento";
    }
    
    public static ConfiguracaoApp getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracaoApp();
        }
        return instancia;
    }
    
    // Getters e Setters
    public String getNomeApp() { return nomeApp; }
    public void setNomeApp(String nomeApp) { this.nomeApp = nomeApp; }
    
    public String getVersao() { return versao; }
    public void setVersao(String versao) { this.versao = versao; }
    
    public String getAmbiente() { return ambiente; }
    public void setAmbiente(String ambiente) { this.ambiente = ambiente; }