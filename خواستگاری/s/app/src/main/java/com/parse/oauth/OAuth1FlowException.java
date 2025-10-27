package com.parse.oauth;

/* loaded from: classes.dex */
public class OAuth1FlowException extends Exception {
    private static final long serialVersionUID = 4272662026279290823L;
    private final String description;
    private final int errorCode;
    private final String failingUrl;

    public OAuth1FlowException(int errorCode, String description, String failingUrl) {
        super(String.format("OAuth Flow Error %d: Url: %s Description: %s", Integer.valueOf(errorCode), failingUrl, description));
        this.errorCode = errorCode;
        this.description = description;
        this.failingUrl = failingUrl;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFailingUrl() {
        return this.failingUrl;
    }
}
