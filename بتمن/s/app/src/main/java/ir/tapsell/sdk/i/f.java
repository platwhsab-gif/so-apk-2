package ir.tapsell.sdk.i;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    int f13278a;

    /* renamed from: b, reason: collision with root package name */
    String f13279b;

    public f(int i8, String str) {
        String strE;
        this.f13278a = i8;
        if (str == null || str.trim().length() == 0) {
            strE = c.e(i8);
        } else {
            strE = str + " (response: " + c.e(i8) + ")";
        }
        this.f13279b = strE;
    }

    public String a() {
        return this.f13279b;
    }

    public String toString() {
        return "TapsellIabResult: " + a();
    }
}
