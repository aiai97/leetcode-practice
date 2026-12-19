package org.fulfillrouter.algomasterio.lld.designpatterns.creational;

import java.util.ArrayList;
import java.util.List;

public class Email {
    private final String to;
    private final String subject;
    private final List<String> cc;

    Email(EmailBuilder builder) { // here
        this.to = builder.to;
        this.subject = builder.subject;
        this.cc = new ArrayList<>(builder.cc);

    }
}

class EmailBuilder {
    String to;
    String subject;
    List<String> cc = new ArrayList<>();

    public EmailBuilder to(String to) {
        this.to = to;
        return this;
    }

    public EmailBuilder subject(String subject) {
        this.subject = subject;
        return this;
    }

    public EmailBuilder cc(String ccAddress) {
        this.cc.add(ccAddress);
        return this;
    }

    public Email build() {
        return new Email(this);
    }
}