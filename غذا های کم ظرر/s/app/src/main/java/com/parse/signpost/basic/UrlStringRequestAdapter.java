package com.parse.signpost.basic;

import com.parse.signpost.http.HttpRequest;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public class UrlStringRequestAdapter implements HttpRequest {
    private String url;

    public UrlStringRequestAdapter(String url) {
        this.url = url;
    }

    @Override // com.parse.signpost.http.HttpRequest
    public String getMethod() {
        return "GET";
    }

    @Override // com.parse.signpost.http.HttpRequest
    public String getRequestUrl() {
        return this.url;
    }

    @Override // com.parse.signpost.http.HttpRequest
    public void setRequestUrl(String url) {
        this.url = url;
    }

    @Override // com.parse.signpost.http.HttpRequest
    public void setHeader(String name, String value) {
    }

    @Override // com.parse.signpost.http.HttpRequest
    public String getHeader(String name) {
        return null;
    }

    @Override // com.parse.signpost.http.HttpRequest
    public Map<String, String> getAllHeaders() {
        return Collections.emptyMap();
    }

    @Override // com.parse.signpost.http.HttpRequest
    public InputStream getMessagePayload() throws IOException {
        return null;
    }

    @Override // com.parse.signpost.http.HttpRequest
    public String getContentType() {
        return null;
    }

    @Override // com.parse.signpost.http.HttpRequest
    public Object unwrap() {
        return this.url;
    }
}
