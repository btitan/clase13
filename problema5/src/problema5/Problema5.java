// Singleton
public final class AppConfig {
    private static volatile AppConfig INSTANCE;
    private String currency = "GTQ";
    private double taxRate = 0.12; // 12%

    private AppConfig() {}

    public static AppConfig getInstance() {
        if (INSTANCE == null) {
            synchronized (AppConfig.class) {
                if (INSTANCE == null) INSTANCE = new AppConfig();
            }
        }
        return INSTANCE;
    }

    public String getCurrency() { return currency; }
    public void setCurrency(String c) { this.currency = c; }
    public double getTaxRate() { return taxRate; }
    public void setTaxRate(double t) { this.taxRate = t; }
}

// Consumo desde otro servicio
public class PaymentService {
    public String formatTotal(double subtotal) {
        AppConfig cfg = AppConfig.getInstance();
        double total = subtotal * (1 + cfg.getTaxRate());
        return cfg.getCurrency() + " " + String.format("%.2f", total);
    }
}

