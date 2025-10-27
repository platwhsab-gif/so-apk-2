package a1;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f136a;

    /* renamed from: b, reason: collision with root package name */
    private final int f137b;

    /* renamed from: c, reason: collision with root package name */
    private int f138c;

    /* renamed from: d, reason: collision with root package name */
    private int f139d;

    public g0(byte[] bArr) {
        this.f136a = bArr;
        this.f137b = bArr.length;
    }

    private void a() {
        int i8;
        int i9 = this.f138c;
        p2.a.f(i9 >= 0 && (i9 < (i8 = this.f137b) || (i9 == i8 && this.f139d == 0)));
    }

    public int b() {
        return (this.f138c * 8) + this.f139d;
    }

    public boolean c() {
        boolean z8 = (((this.f136a[this.f138c] & 255) >> this.f139d) & 1) == 1;
        e(1);
        return z8;
    }

    public int d(int i8) {
        int i9 = this.f138c;
        int iMin = Math.min(i8, 8 - this.f139d);
        int i10 = i9 + 1;
        int i11 = ((this.f136a[i9] & 255) >> this.f139d) & (255 >> (8 - iMin));
        while (iMin < i8) {
            i11 |= (this.f136a[i10] & 255) << iMin;
            iMin += 8;
            i10++;
        }
        int i12 = i11 & ((-1) >>> (32 - i8));
        e(i8);
        return i12;
    }

    public void e(int i8) {
        int i9 = i8 / 8;
        int i10 = this.f138c + i9;
        this.f138c = i10;
        int i11 = this.f139d + (i8 - (i9 * 8));
        this.f139d = i11;
        if (i11 > 7) {
            this.f138c = i10 + 1;
            this.f139d = i11 - 8;
        }
        a();
    }
}
