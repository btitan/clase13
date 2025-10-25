public class Cart extends Observable { // o tu propio Subject
    private final List<Product> items = new ArrayList<>();
    private double total;

    public void add(Product p) { items.add(p); recalc(); }
    public void remove(Product p) { items.remove(p); recalc(); }
    private void recalc() {
        total = items.stream().mapToDouble(Product::price).sum();
        setChanged(); notifyObservers(total);
    }
    public double getTotal() { return total; }
}

public class CheckoutService {
    private final ProductRepository repo;
    private final PaymentGateway gateway; // p. ej. fachada a tu SDK de pagos
    public CheckoutService(ProductRepository repo, PaymentGateway gateway) {
        this.repo = repo; this.gateway = gateway;
    }
    public Confirmation checkout(Cart cart, PaymentData data) {
        // 1) Calcular total (ya observable)
        double total = cart.getTotal();
        // 2) Cobrar
        PaymentResult pr = gateway.charge(total, data);
        // 3) Confirmar/registrar orden vía repo (Facade a REST)
        Order order = repo.createOrder(cart, pr);
        return new Confirmation(order.getId(), pr.getAuthCode());
    }
}

