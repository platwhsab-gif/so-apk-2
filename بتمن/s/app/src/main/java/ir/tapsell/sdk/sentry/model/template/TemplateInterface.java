package ir.tapsell.sdk.sentry.model.template;

import e3.c;
import java.util.List;

/* loaded from: classes.dex */
public class TemplateInterface {

    @c("abs_path")
    private String abs_path;

    @c("context_line")
    private String contextLine;

    @c("filename")
    private String filename;

    @c("lineno")
    private int lineno;

    @c("post_context")
    private List<String> postContext;

    @c("pre_context")
    private List<String> preContext;

    public static class Builder {
        private String abs_path;
        private String contextLine;
        private String filename;
        private int lineno;
        private List<String> postContext;
        private List<String> preContext;

        public TemplateInterface build() {
            return new TemplateInterface(this);
        }

        public Builder setAbs_path(String str) {
            this.abs_path = str;
            return this;
        }

        public Builder setContextLine(String str) {
            this.contextLine = str;
            return this;
        }

        public Builder setFilename(String str) {
            this.filename = str;
            return this;
        }

        public Builder setLineno(int i8) {
            this.lineno = i8;
            return this;
        }

        public Builder setPostContext(List<String> list) {
            this.postContext = list;
            return this;
        }

        public Builder setPreContext(List<String> list) {
            this.preContext = list;
            return this;
        }
    }

    private TemplateInterface(Builder builder) {
        this.lineno = builder.lineno;
        this.abs_path = builder.abs_path;
        this.filename = builder.filename;
        this.contextLine = builder.contextLine;
        this.preContext = builder.preContext;
        this.postContext = builder.postContext;
    }
}
