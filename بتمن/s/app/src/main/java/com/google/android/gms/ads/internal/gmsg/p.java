package com.google.android.gms.ads.internal.gmsg;

import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzue;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class p implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Map f4999g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ zzue f5000h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ HttpClient f5001i;

    p(HttpClient httpClient, Map map, zzue zzueVar) {
        this.f5001i = httpClient;
        this.f4999g = map;
        this.f5000h = zzueVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzane.f("Received Http request.");
        try {
            JSONObject jSONObjectSend = this.f5001i.send(new JSONObject((String) this.f4999g.get("http_request")));
            if (jSONObjectSend == null) {
                zzane.a("Response should not be null.");
            } else {
                zzakk.f8052h.post(new q(this, jSONObjectSend));
            }
        } catch (Exception e8) {
            zzane.d("Error converting request to json.", e8);
        }
    }
}
