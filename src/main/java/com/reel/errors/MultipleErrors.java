package com.reel.errors;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

public class MultipleErrors {
    public static <T extends ErrorObject> MultipleErrors.MultipleErrorsDto<T> errors(Iterable<T> errors) {
        return new MultipleErrors.MultipleErrorsDto<T>(errors);
    }

    public static <T extends ErrorObject> MultipleErrors.MultipleErrorsDto<T> errors(T errors) {
        return new MultipleErrors.MultipleErrorsDto<T>(errors);
    }

    public static class MultipleErrorsDto<T extends ErrorObject> {
        public final Iterable<T> errors;

        public MultipleErrorsDto(Iterable<T> errors) {
            this.errors = Objects.requireNonNullElseGet(errors, ArrayList::new);
        }

        public MultipleErrorsDto(T errors) {
            this.errors = Collections.singletonList(errors);
        }
    }
}
