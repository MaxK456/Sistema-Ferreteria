package observer;

import java.util.ArrayList;
import java.util.List;

public class ProductoObservable {
    private static final List<ProductoObserver> observers = new ArrayList<>();

    public static void registrarObserver(ProductoObserver observer) {
        observers.add(observer);
    }

    public static void notificarObservers() {
        for (ProductoObserver obs : observers) {
            obs.onProductosActualizados();
        }
    }
}
