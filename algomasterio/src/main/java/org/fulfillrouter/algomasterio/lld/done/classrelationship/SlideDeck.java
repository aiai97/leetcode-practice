package org.fulfillrouter.algomasterio.lld.done.classrelationship;

import java.util.ArrayList;
import java.util.List;


class Slide {
    private final String heading;
    private final String notes = "";

    public Slide(String heading) {
        this.heading = heading;
    }
}
public class SlideDeck {
    private final List<Slide> slides = new ArrayList<>();

    public SlideDeck() {
    }
}