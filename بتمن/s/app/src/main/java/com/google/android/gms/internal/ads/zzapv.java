package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzapv {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f8233a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8234b;

    /* renamed from: c, reason: collision with root package name */
    private final int f8235c;

    /* renamed from: d, reason: collision with root package name */
    private final int f8236d;

    /* renamed from: e, reason: collision with root package name */
    private final String f8237e;

    /* renamed from: f, reason: collision with root package name */
    private final int f8238f;

    /* renamed from: g, reason: collision with root package name */
    private final int f8239g;

    /* renamed from: h, reason: collision with root package name */
    private final int f8240h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f8241i;

    public zzapv(String str) {
        JSONObject jSONObject = null;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
            }
        }
        this.f8233a = a(jSONObject, "aggressive_media_codec_release", zznk.L);
        this.f8234b = b(jSONObject, "byte_buffer_precache_limit", zznk.f9568v);
        this.f8235c = b(jSONObject, "exo_cache_buffer_size", zznk.f9592z);
        this.f8236d = b(jSONObject, "exo_connect_timeout_millis", zznk.f9544r);
        this.f8237e = c(jSONObject, "exo_player_version", zznk.f9538q);
        this.f8238f = b(jSONObject, "exo_read_timeout_millis", zznk.f9550s);
        this.f8239g = b(jSONObject, "load_check_interval_bytes", zznk.f9556t);
        this.f8240h = b(jSONObject, "player_precache_limit", zznk.f9562u);
        this.f8241i = a(jSONObject, "use_cache_data_source", zznk.R3);
    }

    private static boolean a(JSONObject jSONObject, String str, zzna<Boolean> zznaVar) {
        if (jSONObject != null) {
            try {
                return jSONObject.getBoolean(str);
            } catch (JSONException unused) {
            }
        }
        return ((Boolean) zzkb.g().c(zznaVar)).booleanValue();
    }

    private static int b(JSONObject jSONObject, String str, zzna<Integer> zznaVar) {
        if (jSONObject != null) {
            try {
                return jSONObject.getInt(str);
            } catch (JSONException unused) {
            }
        }
        return ((Integer) zzkb.g().c(zznaVar)).intValue();
    }

    private static String c(JSONObject jSONObject, String str, zzna<String> zznaVar) {
        if (jSONObject != null) {
            try {
                return jSONObject.getString(str);
            } catch (JSONException unused) {
            }
        }
        return (String) zzkb.g().c(zznaVar);
    }
}
