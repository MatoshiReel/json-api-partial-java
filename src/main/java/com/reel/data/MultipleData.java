package com.reel.data;

import com.reel.data.resource.ResourceObject;

import java.util.ArrayList;
import java.util.Objects;

public class MultipleData {
    public static <T extends ResourceObject> MultipleDataDto<T> data(Iterable<T> data) {
        return new MultipleDataDto<T>(data);
    }

    public static class MultipleDataDto<T extends ResourceObject> {
        public final Iterable<T> data;

        MultipleDataDto(Iterable<T> data) {
            this.data = Objects.requireNonNullElseGet(data, ArrayList::new);
        }
    }
}
