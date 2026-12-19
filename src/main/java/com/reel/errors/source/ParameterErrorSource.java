package com.reel.errors.source;

public class ParameterErrorSource implements ErrorSource {
    public String parameter;

    public ParameterErrorSource(String parameter) {
        this.parameter = parameter;
    }
}