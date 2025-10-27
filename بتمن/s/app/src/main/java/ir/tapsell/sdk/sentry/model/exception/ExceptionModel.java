package ir.tapsell.sdk.sentry.model.exception;

import e3.c;
import ir.tapsell.sdk.sentry.model.stacktrace.StackTraceInterface;

/* loaded from: classes.dex */
public class ExceptionModel {

    @c("mechanism")
    private MechanismModel mechanism;

    @c("module")
    private String module;

    @c("stacktrace")
    private StackTraceInterface stacktrace;

    @c("thread_id")
    private String threadId;

    @c("type")
    private String type;

    @c("value")
    private String value;

    public static class Builder {
        private MechanismModel mechanism;
        private String module;
        private StackTraceInterface stacktrace;
        private String threadId;
        private String type;
        private String value;

        public ExceptionModel build() {
            return new ExceptionModel(this);
        }

        public Builder setMechanism(MechanismModel mechanismModel) {
            this.mechanism = mechanismModel;
            return this;
        }

        public Builder setModule(String str) {
            this.module = str;
            return this;
        }

        public Builder setStacktrace(StackTraceInterface stackTraceInterface) {
            this.stacktrace = stackTraceInterface;
            return this;
        }

        public Builder setThreadId(String str) {
            this.threadId = str;
            return this;
        }

        public Builder setType(String str) {
            this.type = str;
            return this;
        }

        public Builder setValue(String str) {
            this.value = str;
            return this;
        }
    }

    private ExceptionModel(Builder builder) {
        this.type = builder.type;
        this.value = builder.value;
        this.module = builder.module;
        this.threadId = builder.threadId;
        this.mechanism = builder.mechanism;
        this.stacktrace = builder.stacktrace;
    }
}
