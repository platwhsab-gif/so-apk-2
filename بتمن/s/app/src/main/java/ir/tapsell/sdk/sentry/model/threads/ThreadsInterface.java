package ir.tapsell.sdk.sentry.model.threads;

import e3.c;
import ir.tapsell.sdk.sentry.model.stacktrace.StackTraceInterface;

/* loaded from: classes.dex */
public class ThreadsInterface {

    @c("crashed")
    private boolean crashed;

    @c("current")
    private boolean current;

    @c("id")
    private String id;

    @c("name")
    private String name;

    @c("stacktrace")
    private StackTraceInterface stacktrace;

    public static class Builder {
        private boolean crashed;
        private boolean current;
        private String id;
        private String name;
        private StackTraceInterface stacktrace;

        public ThreadsInterface build() {
            return new ThreadsInterface(this);
        }

        public Builder setCrashed(boolean z8) {
            this.crashed = z8;
            return this;
        }

        public Builder setCurrent(boolean z8) {
            this.current = z8;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setName(String str) {
            this.name = str;
            return this;
        }

        public Builder setStacktrace(StackTraceInterface stackTraceInterface) {
            this.stacktrace = stackTraceInterface;
            return this;
        }
    }

    private ThreadsInterface(Builder builder) {
        this.id = builder.id;
        this.crashed = builder.crashed;
        this.current = builder.current;
        this.name = builder.name;
        this.stacktrace = builder.stacktrace;
    }
}
