package q2;

import android.os.Bundle;
import v0.i;

/* loaded from: classes.dex */
public final class y implements v0.i {

    /* renamed from: k, reason: collision with root package name */
    public static final y f16102k = new y(0, 0);

    /* renamed from: l, reason: collision with root package name */
    public static final i.a<y> f16103l = new i.a() { // from class: q2.x
        @Override // v0.i.a
        public final v0.i a(Bundle bundle) {
            return y.c(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final int f16104g;

    /* renamed from: h, reason: collision with root package name */
    public final int f16105h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16106i;

    /* renamed from: j, reason: collision with root package name */
    public final float f16107j;

    public y(int i8, int i9) {
        this(i8, i9, 0, 1.0f);
    }

    public y(int i8, int i9, int i10, float f8) {
        this.f16104g = i8;
        this.f16105h = i9;
        this.f16106i = i10;
        this.f16107j = f8;
    }

    private static String b(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y c(Bundle bundle) {
        return new y(bundle.getInt(b(0), 0), bundle.getInt(b(1), 0), bundle.getInt(b(2), 0), bundle.getFloat(b(3), 1.0f));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f16104g == yVar.f16104g && this.f16105h == yVar.f16105h && this.f16106i == yVar.f16106i && this.f16107j == yVar.f16107j;
    }

    public int hashCode() {
        return ((((((217 + this.f16104g) * 31) + this.f16105h) * 31) + this.f16106i) * 31) + Float.floatToRawIntBits(this.f16107j);
    }
}
