// Observer genérico
public interface Observer<T> {
    void onChanged(T value);
}

// Sujeto (Subject) para stock
public class StockSubject {
    private final List<Observer<Integer>> observers = new ArrayList<>();
    private int stock;

    public void subscribe(Observer<Integer> o) { observers.add(o); }
    public void unsubscribe(Observer<Integer> o) { observers.remove(o); }

    public int getStock() { return stock; }

    public void setStock(int newStock) {
        if (this.stock != newStock) {
            this.stock = newStock;
            notifyAllObservers();
        }
    }

    private void notifyAllObservers() {
        for (Observer<Integer> o : observers) o.onChanged(stock);
    }
}

// Uso en el ViewModel
public class InventoryViewModel extends ViewModel {
    private final StockSubject stockSubject = new StockSubject();
    public StockSubject getStockSubject() { return stockSubject; }

    public void refreshFromServer(int productId) {
        // Llamada a repo -> server -> resultado:
        int serverStock = /* ... */;
        stockSubject.setStock(serverStock);
    }
}
