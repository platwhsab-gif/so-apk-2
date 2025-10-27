package v0;

import android.os.Bundle;
import v0.i;

/* loaded from: classes.dex */
public final class l3 extends b3 {

    /* renamed from: j, reason: collision with root package name */
    public static final i.a<l3> f17410j = new i.a() { // from class: v0.k3
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return l3.e(bundle);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final int f17411h;

    /* renamed from: i, reason: collision with root package name */
    private final float f17412i;

    public l3(int i8) {
        p2.a.b(i8 > 0, "maxStars must be a positive integer");
        this.f17411h = i8;
        this.f17412i = -1.0f;
    }

    public l3(int i8, float f8) {
        p2.a.b(i8 > 0, "maxStars must be a positive integer");
        p2.a.b(f8 >= 0.0f && f8 <= ((float) i8), "starRating is out of range [0, maxStars]");
        this.f17411h = i8;
        this.f17412i = f8;
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l3 e(Bundle bundle) {
        p2.a.a(bundle.getInt(c(0), -1) == 2);
        int i8 = bundle.getInt(c(1), 5);
        float f8 = bundle.getFloat(c(2), -1.0f);
        return f8 == -1.0f ? new l3(i8) : new l3(i8, f8);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l3)) {
            return false;
        }
        l3 l3Var = (l3) obj;
        return this.f17411h == l3Var.f17411h && this.f17412i == l3Var.f17412i;
    }

    public int hashCode() {
        return s2.i.b(Integer.valueOf(this.f17411h), Float.valueOf(this.f17412i));
    }
}
