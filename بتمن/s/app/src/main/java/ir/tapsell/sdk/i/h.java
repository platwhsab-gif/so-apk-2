package ir.tapsell.sdk.i;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    @e3.c("mItemType")
    String f13282a;

    /* renamed from: b, reason: collision with root package name */
    @e3.c("mOrderId")
    String f13283b;

    /* renamed from: c, reason: collision with root package name */
    @e3.c("mPackageName")
    String f13284c;

    /* renamed from: d, reason: collision with root package name */
    @e3.c("mSku")
    String f13285d;

    /* renamed from: e, reason: collision with root package name */
    @e3.c("mPurchaseTime")
    long f13286e;

    /* renamed from: f, reason: collision with root package name */
    @e3.c("mPurchaseState")
    int f13287f;

    /* renamed from: g, reason: collision with root package name */
    @e3.c("mDeveloperPayload")
    String f13288g;

    /* renamed from: h, reason: collision with root package name */
    @e3.c("mToken")
    String f13289h;

    /* renamed from: i, reason: collision with root package name */
    @e3.c("mOriginalJson")
    String f13290i;

    /* renamed from: j, reason: collision with root package name */
    @e3.c("mSignature")
    String f13291j;

    public h(String str, String str2, String str3) {
        this.f13282a = str;
        this.f13290i = str2;
        JSONObject jSONObject = new JSONObject(this.f13290i);
        this.f13283b = jSONObject.optString("orderId");
        this.f13284c = jSONObject.optString("packageName");
        this.f13285d = jSONObject.optString("productId");
        this.f13286e = jSONObject.optLong("purchaseTime");
        this.f13287f = jSONObject.optInt("purchaseState");
        this.f13288g = jSONObject.optString("developerPayload");
        this.f13289h = jSONObject.optString("token", jSONObject.optString("purchaseToken"));
        this.f13291j = str3;
    }

    public String a() {
        return this.f13282a;
    }

    public String b() {
        return this.f13285d;
    }

    public String c() {
        return this.f13289h;
    }

    public String toString() {
        return "PurchaseInfo(type:" + this.f13282a + "):" + this.f13290i;
    }
}
