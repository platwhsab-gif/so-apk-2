package k1;

import java.util.Arrays;

/* loaded from: classes.dex */
final class u {

    /* renamed from: a, reason: collision with root package name */
    private final int f13899a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f13900b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13901c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f13902d;

    /* renamed from: e, reason: collision with root package name */
    public int f13903e;

    public u(int i8, int i9) {
        this.f13899a = i8;
        byte[] bArr = new byte[i9 + 3];
        this.f13902d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i8, int i9) {
        if (this.f13900b) {
            int i10 = i9 - i8;
            byte[] bArr2 = this.f13902d;
            int length = bArr2.length;
            int i11 = this.f13903e;
            if (length < i11 + i10) {
                this.f13902d = Arrays.copyOf(bArr2, (i11 + i10) * 2);
            }
            System.arraycopy(bArr, i8, this.f13902d, this.f13903e, i10);
            this.f13903e += i10;
        }
    }

    public boolean b(int i8) {
        if (!this.f13900b) {
            return false;
        }
        this.f13903e -= i8;
        this.f13900b = false;
        this.f13901c = true;
        return true;
    }

    public boolean c() {
        return this.f13901c;
    }

    public void d() {
        this.f13900b = false;
        this.f13901c = false;
    }

    public void e(int i8) {
        p2.a.f(!this.f13900b);
        boolean z8 = i8 == this.f13899a;
        this.f13900b = z8;
        if (z8) {
            this.f13903e = 3;
            this.f13901c = false;
        }
    }
}
