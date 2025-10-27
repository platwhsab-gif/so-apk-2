package v0;

import android.os.Bundle;
import v0.i;

/* loaded from: classes.dex */
public final class p3 extends b3 {

    /* renamed from: j, reason: collision with root package name */
    public static final i.a<p3> f17508j = new i.a() { // from class: v0.o3
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return p3.e(bundle);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final boolean f17509h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f17510i;

    public p3() {
        this.f17509h = false;
        this.f17510i = false;
    }

    public p3(boolean z8) {
        this.f17509h = true;
        this.f17510i = z8;
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p3 e(Bundle bundle) {
        p2.a.a(bundle.getInt(c(0), -1) == 3);
        return bundle.getBoolean(c(1), false) ? new p3(bundle.getBoolean(c(2), false)) : new p3();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return this.f17510i == p3Var.f17510i && this.f17509h == p3Var.f17509h;
    }

    public int hashCode() {
        return s2.i.b(Boolean.valueOf(this.f17509h), Boolean.valueOf(this.f17510i));
    }
}
