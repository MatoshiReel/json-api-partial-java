package com.reel.errors.source;

public class HeaderErrorSource implements ErrorSource {
    public String header;

    public HeaderErrorSource(String header) {
        this.header = header;
    }
}