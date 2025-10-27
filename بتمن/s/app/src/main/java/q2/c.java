package q2;

import android.os.Bundle;
import java.util.Arrays;
import v0.i;

/* loaded from: classes.dex */
public final class c implements v0.i {

    /* renamed from: l, reason: collision with root package name */
    public static final i.a<c> f15986l = new i.a() { // from class: q2.b
        @Override // v0.i.a
        public final v0.i a(Bundle bundle) {
            return c.e(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final int f15987g;

    /* renamed from: h, reason: collision with root package name */
    public final int f15988h;

    /* renamed from: i, reason: collision with root package name */
    public final int f15989i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f15990j;

    /* renamed from: k, reason: collision with root package name */
    private int f15991k;

    public c(int i8, int i9, int i10, byte[] bArr) {
        this.f15987g = i8;
        this.f15988h = i9;
        this.f15989i = i10;
        this.f15990j = bArr;
    }

    public static int b(int i8) {
        if (i8 == 1) {
            return 1;
        }
        if (i8 != 9) {
            return (i8 == 4 || i8 == 5 || i8 == 6 || i8 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int c(int i8) {
        if (i8 == 1) {
            return 3;
        }
        if (i8 == 16) {
            return 6;
        }
        if (i8 != 18) {
            return (i8 == 6 || i8 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String d(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c e(Bundle bundle) {
        return new c(bundle.getInt(d(0), -1), bundle.getInt(d(1), -1), bundle.getInt(d(2), -1), bundle.getByteArray(d(3)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f15987g == cVar.f15987g && this.f15988h == cVar.f15988h && this.f15989i == cVar.f15989i && Arrays.equals(this.f15990j, cVar.f15990j);
    }

    public int hashCode() {
        if (this.f15991k == 0) {
            this.f15991k = ((((((527 + this.f15987g) * 31) + this.f15988h) * 31) + this.f15989i) * 31) + Arrays.hashCode(this.f15990j);
        }
        return this.f15991k;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f15987g);
        sb.append(", ");
        sb.append(this.f15988h);
        sb.append(", ");
        sb.append(this.f15989i);
        sb.append(", ");
        sb.append(this.f15990j != null);
        sb.append(")");
        return sb.toString();
    }
}
