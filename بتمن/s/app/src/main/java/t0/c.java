package t0;

import com.google.android.gms.ads.AdSize;

@Deprecated
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f16494b = new c(-1, -2, "mb");

    /* renamed from: c, reason: collision with root package name */
    public static final c f16495c = new c(320, 50, "mb");

    /* renamed from: d, reason: collision with root package name */
    public static final c f16496d = new c(300, 250, "as");

    /* renamed from: e, reason: collision with root package name */
    public static final c f16497e = new c(468, 60, "as");

    /* renamed from: f, reason: collision with root package name */
    public static final c f16498f = new c(728, 90, "as");

    /* renamed from: g, reason: collision with root package name */
    public static final c f16499g = new c(160, 600, "as");

    /* renamed from: a, reason: collision with root package name */
    private final AdSize f16500a;

    private c(int i8, int i9, String str) {
        this(new AdSize(i8, i9));
    }

    public c(AdSize adSize) {
        this.f16500a = adSize;
    }

    public final int a() {
        return this.f16500a.a();
    }

    public final int b() {
        return this.f16500a.c();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f16500a.equals(((c) obj).f16500a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16500a.hashCode();
    }

    public final String toString() {
        return this.f16500a.toString();
    }
}
