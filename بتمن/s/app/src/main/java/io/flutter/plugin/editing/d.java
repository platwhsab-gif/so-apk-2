package io.flutter.plugin.editing;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private CharSequence f12640a;

    /* renamed from: b, reason: collision with root package name */
    private CharSequence f12641b;

    /* renamed from: c, reason: collision with root package name */
    private int f12642c;

    /* renamed from: d, reason: collision with root package name */
    private int f12643d;

    /* renamed from: e, reason: collision with root package name */
    private int f12644e;

    /* renamed from: f, reason: collision with root package name */
    private int f12645f;

    /* renamed from: g, reason: collision with root package name */
    private int f12646g;

    /* renamed from: h, reason: collision with root package name */
    private int f12647h;

    public d(CharSequence charSequence, int i8, int i9, int i10, int i11) {
        this.f12644e = i8;
        this.f12645f = i9;
        this.f12646g = i10;
        this.f12647h = i11;
        a(charSequence, "", -1, -1);
    }

    public d(CharSequence charSequence, int i8, int i9, CharSequence charSequence2, int i10, int i11, int i12, int i13) {
        this.f12644e = i10;
        this.f12645f = i11;
        this.f12646g = i12;
        this.f12647h = i13;
        a(charSequence, charSequence2.toString(), i8, i9);
    }

    private void a(CharSequence charSequence, CharSequence charSequence2, int i8, int i9) {
        this.f12640a = charSequence;
        this.f12641b = charSequence2;
        this.f12642c = i8;
        this.f12643d = i9;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oldText", this.f12640a.toString());
            jSONObject.put("deltaText", this.f12641b.toString());
            jSONObject.put("deltaStart", this.f12642c);
            jSONObject.put("deltaEnd", this.f12643d);
            jSONObject.put("selectionBase", this.f12644e);
            jSONObject.put("selectionExtent", this.f12645f);
            jSONObject.put("composingBase", this.f12646g);
            jSONObject.put("composingExtent", this.f12647h);
        } catch (JSONException e8) {
            u4.b.b("TextEditingDelta", "unable to create JSONObject: " + e8);
        }
        return jSONObject;
    }
}
