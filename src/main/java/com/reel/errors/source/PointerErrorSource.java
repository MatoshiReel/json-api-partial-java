package com.reel.errors.source;

public class PointerErrorSource implements ErrorSource {
    private static final String POINTER_TEMPLATE = "/data/attributes/%s";
    public String pointer;

    public PointerErrorSource(String pointer) {
        this.pointer = String.format(POINTER_TEMPLATE, pointer);
    }
}