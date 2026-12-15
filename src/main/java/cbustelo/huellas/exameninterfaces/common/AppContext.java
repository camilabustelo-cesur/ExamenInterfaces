package cbustelo.huellas.exameninterfaces.common;

import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;

public class AppContext {

    private static final AppContext INSTANCE = new AppContext();

    private final ObservableMap<String, Object> datos = FXCollections.observableHashMap();

    private AppContext() {
    }

    public static AppContext getInstance() {
        return INSTANCE;
    }

    public Object get(String key) {
        return datos.get(key);
    }

    public void put(String key, Object value) {
        datos.put(key, value);
    }
}
