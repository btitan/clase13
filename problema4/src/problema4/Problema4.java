public interface Product {
    String description();
    double price();
}

// Concreto
public class BaseProduct implements Product {
    private final String name;
    private final double basePrice;
    public BaseProduct(String name, double basePrice) {
        this.name = name; this.basePrice = basePrice;
    }
    public String description() { return name; }
    public double price() { return basePrice; }
}

// Decorador base
public abstract class ProductDecorator implements Product {
    protected final Product wrappee;
    protected ProductDecorator(Product wrappee) { this.wrappee = wrappee; }
    public String description() { return wrappee.description(); }
    public double price() { return wrappee.price(); }
}

// Decoradores concretos
public class WarrantyDecorator extends ProductDecorator {
    public WarrantyDecorator(Product wrappee) { super(wrappee); }
    @Override public String description() { return wrappee.description() + " + Garantía extendida"; }
    @Override public double price() { return wrappee.price() * 1.10; } // +10%
}

public class GiftWrapDecorator extends ProductDecorator {
    public GiftWrapDecorator(Product wrappee) { super(wrappee); }
    @Override public String description() { return wrappee.description() + " + Envoltura de regalo"; }
    @Override public double price() { return wrappee.price() + 5.00; } // +Q5.00
}

// Ejemplo de uso
Product p = new BaseProduct("Audífonos", 200.00);
p = new WarrantyDecorator(p);
p = new GiftWrapDecorator(p);
System.out.println(p.description() + " => Q" + p.price());

