class Logger {
    private static volatile Logger instancia;
    
    private Logger() {}
    
    // Double-checked locking pattern
    public static Logger getInstance() {
        if (instancia == null) {
            synchronized (Logger.class) {
                if (instancia == null) {
                    instancia = new Logger();
                }
            }
        }
        return instancia;
    }
    
    public void info(String mensagem) {
        System.out.println("[INFO] " + java.time.LocalDateTime.now() + " - " + mensagem);
    }
    
    public void warning(String mensagem) {
        System.out.println("[WARNING] " + java.time.LocalDateTime.now() + " - " + mensagem);
    }
    
    public void error(String mensagem) {
        System.out.println("[ERROR] " + java.time.LocalDateTime.now() + " - " + mensagem);
    }
}
