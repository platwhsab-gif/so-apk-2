package androidx.media;

import android.text.TextUtils;

/* loaded from: classes.dex */
class h implements f {

    /* renamed from: a, reason: collision with root package name */
    private String f2496a;

    /* renamed from: b, reason: collision with root package name */
    private int f2497b;

    /* renamed from: c, reason: collision with root package name */
    private int f2498c;

    h(String str, int i8, int i9) {
        this.f2496a = str;
        this.f2497b = i8;
        this.f2498c = i9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return (this.f2497b < 0 || hVar.f2497b < 0) ? TextUtils.equals(this.f2496a, hVar.f2496a) && this.f2498c == hVar.f2498c : TextUtils.equals(this.f2496a, hVar.f2496a) && this.f2497b == hVar.f2497b && this.f2498c == hVar.f2498c;
    }

    public int hashCode() {
        return w.c.b(this.f2496a, Integer.valueOf(this.f2498c));
    }
}
