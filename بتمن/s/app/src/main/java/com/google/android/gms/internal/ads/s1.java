package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectTimeoutException;

/* loaded from: classes.dex */
final class s1 extends zzai {

    /* renamed from: a, reason: collision with root package name */
    private final zzar f7090a;

    s1(zzar zzarVar) {
        this.f7090a = zzarVar;
    }

    @Override // com.google.android.gms.internal.ads.zzai
    public final zzaq b(zzr<?> zzrVar, Map<String, String> map) throws zza, IOException {
        try {
            HttpResponse httpResponseA = this.f7090a.a(zzrVar, map);
            int statusCode = httpResponseA.getStatusLine().getStatusCode();
            Header[] allHeaders = httpResponseA.getAllHeaders();
            ArrayList arrayList = new ArrayList(allHeaders.length);
            for (Header header : allHeaders) {
                arrayList.add(new zzl(header.getName(), header.getValue()));
            }
            if (httpResponseA.getEntity() == null) {
                return new zzaq(statusCode, arrayList);
            }
            long contentLength = httpResponseA.getEntity().getContentLength();
            if (((int) contentLength) == contentLength) {
                return new zzaq(statusCode, arrayList, (int) httpResponseA.getEntity().getContentLength(), httpResponseA.getEntity().getContent());
            }
            StringBuilder sb = new StringBuilder(40);
            sb.append("Response too large: ");
            sb.append(contentLength);
            throw new IOException(sb.toString());
        } catch (ConnectTimeoutException e8) {
            throw new SocketTimeoutException(e8.getMessage());
        }
    }
}
