package com.reel.errors;

import com.reel.errors.code.ErrorCode;
import com.reel.errors.detail.ErrorObjectDetailsFactory;
import com.reel.errors.source.ErrorSource;

public class ErrorObject {
    public String code;
    public String detail;
    public ErrorSource source;

    public ErrorObject(ErrorObject.ErrorObjectBuilder<?, ?> builder) {
        this.code = builder.code;
        this.detail = builder.detail;
        this.source = builder.source;
    }

    public static ErrorObject.ErrorObjectBuilder<?, ?> code(ErrorCode code) {
        return new ErrorObject.ErrorObjectBuilderImpl(code);
    }

    public static ErrorObject.ErrorObjectBuilder<?, ?> code(String code) {
        return new ErrorObject.ErrorObjectBuilderImpl(code);
    }

    public abstract static class ErrorObjectBuilder<C extends ErrorObject, B extends ErrorObject.ErrorObjectBuilder<C, B>> {
        protected String code;
        protected String detail;
        protected ErrorSource source;

        /**
         * @see ErrorObjectDetailsFactory
         */
        public B detail(ErrorCode code) {
            this.detail = ErrorObjectDetailsFactory.get(code);
            return self();
        }

        /**
         * @see ErrorObjectDetailsFactory
         */
        public B detail(ErrorCode code, String... params) {
            this.detail = ErrorObjectDetailsFactory.get(code, params);
            return self();
        }

        /**
         * @see ErrorObjectDetailsFactory
         */
        public B detail() {
            this.detail = ErrorObjectDetailsFactory.get(ErrorCode.valueOf(this.code));
            return self();
        }

        /**
         * @see ErrorObjectDetailsFactory
         */
        public B detail(String... params) {
            this.detail = ErrorObjectDetailsFactory.get(ErrorCode.valueOf(this.code), params);
            return self();
        }

        public B customDetail(String detail) {
            this.detail = detail;
            return self();
        }

        public B source(ErrorSource source) {
            this.source = source;
            return self();
        }

        protected abstract B self();
        public abstract C build();
    }

    private static class ErrorObjectBuilderImpl extends ErrorObject.ErrorObjectBuilder<ErrorObject, ErrorObject.ErrorObjectBuilderImpl> {
        public ErrorObjectBuilderImpl(ErrorCode code) {
            this.code = code.name();
        }

        public ErrorObjectBuilderImpl(String code) {
            this.code = code;
        }

        protected ErrorObject.ErrorObjectBuilderImpl self() {
            return this;
        }

        public ErrorObject build() {
            return new ErrorObject(this);
        }
    }
}