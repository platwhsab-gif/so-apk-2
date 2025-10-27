package ir.tapsell.sdk.sentry.model.stacktrace;

import e3.c;
import java.util.List;

/* loaded from: classes.dex */
public class StackTraceInterface {

    @c("frames")
    private List<StackFrameModel> frames;

    @c("registers")
    private List<RegisterModel> registers;

    public static class Builder {
        private List<StackFrameModel> frames;
        private List<RegisterModel> registers;

        public StackTraceInterface build() {
            return new StackTraceInterface(this);
        }

        public Builder setFrames(List<StackFrameModel> list) {
            this.frames = list;
            return this;
        }

        public Builder setRegisters(List<RegisterModel> list) {
            this.registers = list;
            return this;
        }
    }

    private StackTraceInterface(Builder builder) {
        this.frames = builder.frames;
        this.registers = builder.registers;
    }
}
