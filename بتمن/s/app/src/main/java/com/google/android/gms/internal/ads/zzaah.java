package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzaah {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f7441a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7442b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f7443c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f7444d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f7445e;

    private zzaah(zzaaj zzaajVar) {
        this.f7441a = zzaajVar.f7446a;
        this.f7442b = zzaajVar.f7447b;
        this.f7443c = zzaajVar.f7448c;
        this.f7444d = zzaajVar.f7449d;
        this.f7445e = zzaajVar.f7450e;
    }

    public final JSONObject a() {
        try {
            return new JSONObject().put("sms", this.f7441a).put("tel", this.f7442b).put("calendar", this.f7443c).put("storePicture", this.f7444d).put("inlineVideo", this.f7445e);
        } catch (JSONException e8) {
            zzane.d("Error occured while obtaining the MRAID capabilities.", e8);
            return null;
        }
    }
}
