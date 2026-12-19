package org.fulfillrouter.algomasterio.lld.designpatterns.creational;

public class Counter {
    private static final Counter INSTANCE = new Counter();
    private int count = 0;

    private Counter() {
    }

    public static Counter getInstance() {
        return INSTANCE;
    }

    public synchronized int increment() {
        return ++count;
    }
}
