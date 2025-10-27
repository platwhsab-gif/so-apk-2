package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.internal.zzbv;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzok implements View.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final zzacm f9647g;

    /* renamed from: h, reason: collision with root package name */
    private zzro f9648h;

    /* renamed from: i, reason: collision with root package name */
    private com.google.android.gms.ads.internal.gmsg.zzv f9649i;

    /* renamed from: j, reason: collision with root package name */
    String f9650j;

    /* renamed from: k, reason: collision with root package name */
    Long f9651k;

    /* renamed from: l, reason: collision with root package name */
    WeakReference<View> f9652l;

    public zzok(zzacm zzacmVar) {
        this.f9647g = zzacmVar;
    }

    private final void e() {
        this.f9650j = null;
        this.f9651k = null;
        WeakReference<View> weakReference = this.f9652l;
        if (weakReference == null) {
            return;
        }
        View view = weakReference.get();
        this.f9652l = null;
        if (view == null) {
            return;
        }
        view.setClickable(false);
        view.setOnClickListener(null);
    }

    public final void a() {
        if (this.f9648h == null || this.f9651k == null) {
            return;
        }
        e();
        try {
            this.f9648h.V0();
        } catch (RemoteException e8) {
            zzane.g("#007 Could not call remote method.", e8);
        }
    }

    public final void c(zzro zzroVar) {
        this.f9648h = zzroVar;
        com.google.android.gms.ads.internal.gmsg.zzv zzvVar = this.f9649i;
        if (zzvVar != null) {
            this.f9647g.O("/unconfirmedClick", zzvVar);
        }
        gh ghVar = new gh(this);
        this.f9649i = ghVar;
        this.f9647g.T("/unconfirmedClick", ghVar);
    }

    public final zzro d() {
        return this.f9648h;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeakReference<View> weakReference = this.f9652l;
        if (weakReference == null || weakReference.get() != view) {
            return;
        }
        if (this.f9650j != null && this.f9651k != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.f9650j);
                jSONObject.put("time_interval", zzbv.m().b() - this.f9651k.longValue());
                jSONObject.put("messageType", "onePointFiveClick");
                this.f9647g.P("sendMessageToNativeJs", jSONObject);
            } catch (JSONException e8) {
                zzane.d("Unable to dispatch sendMessageToNativeJs event", e8);
            }
        }
        e();
    }
}
