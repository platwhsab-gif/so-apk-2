package o;

import android.graphics.Insets;
import android.graphics.Rect;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f15100e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f15101a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15102b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15103c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15104d;

    private b(int i8, int i9, int i10, int i11) {
        this.f15101a = i8;
        this.f15102b = i9;
        this.f15103c = i10;
        this.f15104d = i11;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f15101a, bVar2.f15101a), Math.max(bVar.f15102b, bVar2.f15102b), Math.max(bVar.f15103c, bVar2.f15103c), Math.max(bVar.f15104d, bVar2.f15104d));
    }

    public static b b(int i8, int i9, int i10, int i11) {
        return (i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) ? f15100e : new b(i8, i9, i10, i11);
    }

    public static b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b d(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets e() {
        return Insets.of(this.f15101a, this.f15102b, this.f15103c, this.f15104d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f15104d == bVar.f15104d && this.f15101a == bVar.f15101a && this.f15103c == bVar.f15103c && this.f15102b == bVar.f15102b;
    }

    public int hashCode() {
        return (((((this.f15101a * 31) + this.f15102b) * 31) + this.f15103c) * 31) + this.f15104d;
    }

    public String toString() {
        return "Insets{left=" + this.f15101a + ", top=" + this.f15102b + ", right=" + this.f15103c + ", bottom=" + this.f15104d + '}';
    }
}
