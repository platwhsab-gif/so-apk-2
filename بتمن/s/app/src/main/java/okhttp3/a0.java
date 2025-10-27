package okhttp3;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class a0 {

    class a extends a0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f15458a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ v7.f f15459b;

        a(u uVar, v7.f fVar) {
            this.f15458a = uVar;
            this.f15459b = fVar;
        }

        @Override // okhttp3.a0
        public long a() throws IOException {
            return this.f15459b.u();
        }

        @Override // okhttp3.a0
        public u b() {
            return this.f15458a;
        }

        @Override // okhttp3.a0
        public void f(v7.d dVar) throws IOException {
            dVar.J(this.f15459b);
        }
    }

    class b extends a0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f15460a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f15461b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ byte[] f15462c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f15463d;

        b(u uVar, int i8, byte[] bArr, int i9) {
            this.f15460a = uVar;
            this.f15461b = i8;
            this.f15462c = bArr;
            this.f15463d = i9;
        }

        @Override // okhttp3.a0
        public long a() {
            return this.f15461b;
        }

        @Override // okhttp3.a0
        public u b() {
            return this.f15460a;
        }

        @Override // okhttp3.a0
        public void f(v7.d dVar) throws IOException {
            dVar.x(this.f15462c, this.f15463d, this.f15461b);
        }
    }

    public static a0 c(u uVar, v7.f fVar) {
        return new a(uVar, fVar);
    }

    public static a0 d(u uVar, byte[] bArr) {
        return e(uVar, bArr, 0, bArr.length);
    }

    public static a0 e(u uVar, byte[] bArr, int i8, int i9) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        l7.c.e(bArr.length, i8, i9);
        return new b(uVar, i9, bArr, i8);
    }

    public long a() throws IOException {
        return -1L;
    }

    public abstract u b();

    public abstract void f(v7.d dVar) throws IOException;
}
