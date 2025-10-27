package v0;

import android.os.Bundle;
import v0.i;

/* loaded from: classes.dex */
public final class o2 extends b3 {

    /* renamed from: i, reason: collision with root package name */
    public static final i.a<o2> f17497i = new i.a() { // from class: v0.n2
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return o2.e(bundle);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final float f17498h;

    public o2() {
        this.f17498h = -1.0f;
    }

    public o2(float f8) {
        p2.a.b(f8 >= 0.0f && f8 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f17498h = f8;
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static o2 e(Bundle bundle) {
        p2.a.a(bundle.getInt(c(0), -1) == 1);
        float f8 = bundle.getFloat(c(1), -1.0f);
        return f8 == -1.0f ? new o2() : new o2(f8);
    }

    public boolean equals(Object obj) {
        return (obj instanceof o2) && this.f17498h == ((o2) obj).f17498h;
    }

    public int hashCode() {
        return s2.i.b(Float.valueOf(this.f17498h));
    }
}
