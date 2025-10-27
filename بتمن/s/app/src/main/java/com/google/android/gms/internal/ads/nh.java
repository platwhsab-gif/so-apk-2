package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class nh implements com.google.android.gms.ads.internal.gmsg.zzv<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzacm f6944a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ mh f6945b;

    nh(mh mhVar, zzacm zzacmVar) {
        this.f6945b = mhVar;
        this.f6944a = zzacmVar;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final void zza(Object obj, final Map<String, String> map) {
        zzaqw zzaqwVar = (zzaqw) this.f6945b.f6915a.get();
        if (zzaqwVar == null) {
            this.f6944a.O("/loadHtml", this);
            return;
        }
        zzasc zzascVarY4 = zzaqwVar.y4();
        final zzacm zzacmVar = this.f6944a;
        zzascVarY4.w(new zzasd(this, map, zzacmVar) { // from class: com.google.android.gms.internal.ads.oh

            /* renamed from: a, reason: collision with root package name */
            private final nh f6968a;

            /* renamed from: b, reason: collision with root package name */
            private final Map f6969b;

            /* renamed from: c, reason: collision with root package name */
            private final zzacm f6970c;

            {
                this.f6968a = this;
                this.f6969b = map;
                this.f6970c = zzacmVar;
            }

            @Override // com.google.android.gms.internal.ads.zzasd
            public final void a(boolean z8) {
                nh nhVar = this.f6968a;
                Map map2 = this.f6969b;
                zzacm zzacmVar2 = this.f6970c;
                nhVar.f6945b.f6916b = (String) map2.get("id");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("messageType", "htmlLoaded");
                    jSONObject.put("id", nhVar.f6945b.f6916b);
                    zzacmVar2.P("sendMessageToNativeJs", jSONObject);
                } catch (JSONException e8) {
                    zzane.d("Unable to dispatch sendMessageToNativeJs event", e8);
                }
            }
        });
        String str = map.get("overlayHtml");
        String str2 = map.get("baseUrl");
        if (TextUtils.isEmpty(str2)) {
            zzaqwVar.loadData(str, "text/html", "UTF-8");
        } else {
            zzaqwVar.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
        }
    }
}
