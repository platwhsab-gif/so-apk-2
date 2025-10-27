package ir.tapsell.sdk.i;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    @e3.c("mItemType")
    String f13292a;

    /* renamed from: b, reason: collision with root package name */
    @e3.c("mSku")
    String f13293b;

    /* renamed from: c, reason: collision with root package name */
    @e3.c("mType")
    String f13294c;

    /* renamed from: d, reason: collision with root package name */
    @e3.c("mPrice")
    String f13295d;

    /* renamed from: e, reason: collision with root package name */
    @e3.c("mTitle")
    String f13296e;

    /* renamed from: f, reason: collision with root package name */
    @e3.c("mDescription")
    String f13297f;

    /* renamed from: g, reason: collision with root package name */
    @e3.c("mJson")
    String f13298g;

    public i(String str, String str2) {
        this.f13292a = str;
        this.f13298g = str2;
        JSONObject jSONObject = new JSONObject(this.f13298g);
        this.f13293b = jSONObject.optString("productId");
        this.f13294c = jSONObject.optString("type");
        this.f13295d = jSONObject.optString("price");
        this.f13296e = jSONObject.optString("title");
        this.f13297f = jSONObject.optString("description");
    }

    public String a() {
        return this.f13293b;
    }

    public String toString() {
        return "TapsellSkuDetails:" + this.f13298g;
    }
}
