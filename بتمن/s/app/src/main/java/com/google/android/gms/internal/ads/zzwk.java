package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzwk {

    /* renamed from: a, reason: collision with root package name */
    private static final Charset f9887a = Charset.forName("UTF-8");

    /* renamed from: b, reason: collision with root package name */
    public static final zzwj<JSONObject> f9888b = new uk();

    /* renamed from: c, reason: collision with root package name */
    private static final zzwh<InputStream> f9889c = tk.f7173a;

    static final /* synthetic */ InputStream a(JSONObject jSONObject) throws JSONException {
        return new ByteArrayInputStream(jSONObject.toString().getBytes(f9887a));
    }
}
