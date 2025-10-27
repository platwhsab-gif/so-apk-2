package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolVersion;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;

/* loaded from: classes.dex */
public abstract class zzai implements zzar {
    @Override // com.google.android.gms.internal.ads.zzar
    @Deprecated
    public final HttpResponse a(zzr<?> zzrVar, Map<String, String> map) throws zza, IOException {
        zzaq zzaqVarB = b(zzrVar, map);
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(new BasicStatusLine(new ProtocolVersion("HTTP", 1, 1), zzaqVarB.c(), ""));
        ArrayList arrayList = new ArrayList();
        for (zzl zzlVar : zzaqVarB.d()) {
            arrayList.add(new BasicHeader(zzlVar.a(), zzlVar.b()));
        }
        basicHttpResponse.setHeaders((Header[]) arrayList.toArray(new Header[arrayList.size()]));
        InputStream inputStreamA = zzaqVarB.a();
        if (inputStreamA != null) {
            BasicHttpEntity basicHttpEntity = new BasicHttpEntity();
            basicHttpEntity.setContent(inputStreamA);
            basicHttpEntity.setContentLength(zzaqVarB.b());
            basicHttpResponse.setEntity(basicHttpEntity);
        }
        return basicHttpResponse;
    }

    public abstract zzaq b(zzr<?> zzrVar, Map<String, String> map) throws zza, IOException;
}
