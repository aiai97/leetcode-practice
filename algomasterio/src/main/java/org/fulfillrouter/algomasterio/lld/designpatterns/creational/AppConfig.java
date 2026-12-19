package org.fulfillrouter.algomasterio.lld.designpatterns.creational;

import java.util.HashMap;
import java.util.Map;

public class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();

    private AppConfig() {}

    public static AppConfig getInstance() {
        return INSTANCE;
    }

    private final Map<String, String> settings = new HashMap<>();

    public synchronized String get(String key) {
        return settings.getOrDefault(key, "MISSING");
    }

    public synchronized boolean set(String key, String value) {
        boolean isNew= !settings.containsKey(key);
        settings.put(key, value);
        return isNew;
    }
}
