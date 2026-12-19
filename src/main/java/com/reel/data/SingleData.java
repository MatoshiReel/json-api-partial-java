package com.reel.data;

import com.reel.data.resource.ResourceObject;

public class SingleData {
    public static <T extends ResourceObject> SingleDataDto<T> data(T data) {
        return new SingleDataDto<T>(data);
    }

    public static class SingleDataDto<T extends ResourceObject> {
        public final T data;

        SingleDataDto(T data) {
            this.data = data;
        }
    }
}
