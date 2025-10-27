package ir.tapsell.sdk.sentry.model.user;

import e3.c;

/* loaded from: classes.dex */
public class UserInterface {

    @c("email")
    private String email;

    @c("id")
    private String id;

    @c("ip_address")
    private String ipAddress;

    @c("username")
    private String username;

    public static class Builder {
        private String email;
        private String id;
        private String ipAddress;
        private String username;

        public UserInterface build() {
            return new UserInterface(this);
        }

        public Builder setEmail(String str) {
            this.email = str;
            return this;
        }

        public Builder setIPAddress(String str) {
            this.ipAddress = str;
            return this;
        }

        public Builder setId(String str) {
            this.id = str;
            return this;
        }

        public Builder setUsername(String str) {
            this.username = str;
            return this;
        }
    }

    private UserInterface(Builder builder) {
        this.id = builder.id;
        this.username = builder.username;
        this.email = builder.email;
        this.ipAddress = builder.ipAddress;
    }
}
