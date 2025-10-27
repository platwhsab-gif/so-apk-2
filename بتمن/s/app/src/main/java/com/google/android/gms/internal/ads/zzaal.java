package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public class zzaal {

    /* renamed from: a, reason: collision with root package name */
    private final zzaqw f7464a;

    /* renamed from: b, reason: collision with root package name */
    private final String f7465b;

    public zzaal(zzaqw zzaqwVar) {
        this(zzaqwVar, "");
    }

    public zzaal(zzaqw zzaqwVar, String str) {
        this.f7464a = zzaqwVar;
        this.f7465b = str;
    }

    public final void a(int i8, int i9, int i10, int i11, float f8, int i12) {
        try {
            this.f7464a.P("onScreenInfoChanged", new JSONObject().put("width", i8).put("height", i9).put("maxSizeWidth", i10).put("maxSizeHeight", i11).put("density", f8).put("rotation", i12));
        } catch (JSONException e8) {
            zzane.d("Error occured while obtaining screen information.", e8);
        }
    }

    public final void b(int i8, int i9, int i10, int i11) {
        try {
            this.f7464a.P("onSizeChanged", new JSONObject().put("x", i8).put("y", i9).put("width", i10).put("height", i11));
        } catch (JSONException e8) {
            zzane.d("Error occured while dispatching size change.", e8);
        }
    }

    public final void c(String str) {
        try {
            this.f7464a.P("onError", new JSONObject().put("message", str).put("action", this.f7465b));
        } catch (JSONException e8) {
            zzane.d("Error occurred while dispatching error event.", e8);
        }
    }

    public final void d(String str) {
        try {
            this.f7464a.P("onReadyEventReceived", new JSONObject().put("js", str));
        } catch (JSONException e8) {
            zzane.d("Error occured while dispatching ready Event.", e8);
        }
    }

    public final void e(String str) {
        try {
            this.f7464a.P("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e8) {
            zzane.d("Error occured while dispatching state change.", e8);
        }
    }

    public final void f(int i8, int i9, int i10, int i11) {
        try {
            this.f7464a.P("onDefaultPositionReceived", new JSONObject().put("x", i8).put("y", i9).put("width", i10).put("height", i11));
        } catch (JSONException e8) {
            zzane.d("Error occured while dispatching default position.", e8);
        }
    }
}
