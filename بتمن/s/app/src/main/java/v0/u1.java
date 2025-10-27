package v0;

import android.os.Bundle;
import v0.i;

/* loaded from: classes.dex */
public final class u1 extends b3 {

    /* renamed from: j, reason: collision with root package name */
    public static final i.a<u1> f17669j = new i.a() { // from class: v0.t1
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return u1.e(bundle);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final boolean f17670h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f17671i;

    public u1() {
        this.f17670h = false;
        this.f17671i = false;
    }

    public u1(boolean z8) {
        this.f17670h = true;
        this.f17671i = z8;
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u1 e(Bundle bundle) {
        p2.a.a(bundle.getInt(c(0), -1) == 0);
        return bundle.getBoolean(c(1), false) ? new u1(bundle.getBoolean(c(2), false)) : new u1();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return this.f17671i == u1Var.f17671i && this.f17670h == u1Var.f17670h;
    }

    public int hashCode() {
        return s2.i.b(Boolean.valueOf(this.f17670h), Boolean.valueOf(this.f17671i));
    }
}
