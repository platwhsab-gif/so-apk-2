package com.parse.signpost.commonshttp;

import com.parse.signpost.http.HttpResponse;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class HttpResponseAdapter implements HttpResponse {
    private org.apache.http.HttpResponse response;

    public HttpResponseAdapter(org.apache.http.HttpResponse response) {
        this.response = response;
    }

    @Override // com.parse.signpost.http.HttpResponse
    public InputStream getContent() throws IOException {
        return this.response.getEntity().getContent();
    }

    @Override // com.parse.signpost.http.HttpResponse
    public int getStatusCode() throws IOException {
        return this.response.getStatusLine().getStatusCode();
    }

    @Override // com.parse.signpost.http.HttpResponse
    public String getReasonPhrase() throws Exception {
        return this.response.getStatusLine().getReasonPhrase();
    }

    @Override // com.parse.signpost.http.HttpResponse
    public Object unwrap() {
        return this.response;
    }
}
