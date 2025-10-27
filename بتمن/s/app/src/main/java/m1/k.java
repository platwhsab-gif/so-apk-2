package m1;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
final class k {

    /* renamed from: a, reason: collision with root package name */
    private int f14537a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f14538b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f14539c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int[] f14540d = new int[16];

    /* renamed from: e, reason: collision with root package name */
    private int f14541e;

    public k() {
        this.f14541e = r0.length - 1;
    }

    private void c() {
        int[] iArr = this.f14540d;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i8 = this.f14537a;
        int i9 = length2 - i8;
        System.arraycopy(iArr, i8, iArr2, 0, i9);
        System.arraycopy(this.f14540d, 0, iArr2, i9, i8);
        this.f14537a = 0;
        this.f14538b = this.f14539c - 1;
        this.f14540d = iArr2;
        this.f14541e = iArr2.length - 1;
    }

    public void a(int i8) {
        if (this.f14539c == this.f14540d.length) {
            c();
        }
        int i9 = (this.f14538b + 1) & this.f14541e;
        this.f14538b = i9;
        this.f14540d[i9] = i8;
        this.f14539c++;
    }

    public void b() {
        this.f14537a = 0;
        this.f14538b = -1;
        this.f14539c = 0;
    }

    public boolean d() {
        return this.f14539c == 0;
    }

    public int e() {
        int i8 = this.f14539c;
        if (i8 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f14540d;
        int i9 = this.f14537a;
        int i10 = iArr[i9];
        this.f14537a = (i9 + 1) & this.f14541e;
        this.f14539c = i8 - 1;
        return i10;
    }
}
