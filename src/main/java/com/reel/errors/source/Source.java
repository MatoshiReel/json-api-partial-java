package com.reel.errors.source;

public class Source {
    public static HeaderErrorSource header(String headerName) {
        return new HeaderErrorSource(headerName);
    }

    public static ParameterErrorSource parameter(String queryParam) {
        return new ParameterErrorSource(queryParam);
    }

    public static PointerErrorSource pointer(String jsonAttribute) {
        return new PointerErrorSource(jsonAttribute);
    }
}
