package v0;

import android.os.Bundle;
import v0.i;

/* loaded from: classes.dex */
public final class p implements i {

    /* renamed from: j, reason: collision with root package name */
    public static final p f17500j = new p(0, 0, 0);

    /* renamed from: k, reason: collision with root package name */
    public static final i.a<p> f17501k = new i.a() { // from class: v0.o
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return p.c(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final int f17502g;

    /* renamed from: h, reason: collision with root package name */
    public final int f17503h;

    /* renamed from: i, reason: collision with root package name */
    public final int f17504i;

    public p(int i8, int i9, int i10) {
        this.f17502g = i8;
        this.f17503h = i9;
        this.f17504i = i10;
    }

    private static String b(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p c(Bundle bundle) {
        return new p(bundle.getInt(b(0), 0), bundle.getInt(b(1), 0), bundle.getInt(b(2), 0));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f17502g == pVar.f17502g && this.f17503h == pVar.f17503h && this.f17504i == pVar.f17504i;
    }

    public int hashCode() {
        return ((((527 + this.f17502g) * 31) + this.f17503h) * 31) + this.f17504i;
    }
}
