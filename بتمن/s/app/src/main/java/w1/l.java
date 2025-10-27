package w1;

import java.io.IOException;
import java.util.Arrays;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public abstract class l extends f {

    /* renamed from: j, reason: collision with root package name */
    private byte[] f18298j;

    /* renamed from: k, reason: collision with root package name */
    private volatile boolean f18299k;

    public l(o2.l lVar, o2.p pVar, int i8, r1 r1Var, int i9, Object obj, byte[] bArr) {
        l lVar2;
        byte[] bArr2;
        super(lVar, pVar, i8, r1Var, i9, obj, -9223372036854775807L, -9223372036854775807L);
        if (bArr == null) {
            bArr2 = m0.f15864f;
            lVar2 = this;
        } else {
            lVar2 = this;
            bArr2 = bArr;
        }
        lVar2.f18298j = bArr2;
    }

    private void i(int i8) {
        byte[] bArr = this.f18298j;
        if (bArr.length < i8 + 16384) {
            this.f18298j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // o2.i0.e
    public final void a() throws IOException {
        try {
            this.f18264i.j(this.f18257b);
            int i8 = 0;
            int i9 = 0;
            while (i8 != -1 && !this.f18299k) {
                i(i9);
                i8 = this.f18264i.read(this.f18298j, i9, 16384);
                if (i8 != -1) {
                    i9 += i8;
                }
            }
            if (!this.f18299k) {
                g(this.f18298j, i9);
            }
        } finally {
            o2.o.a(this.f18264i);
        }
    }

    @Override // o2.i0.e
    public final void c() {
        this.f18299k = true;
    }

    protected abstract void g(byte[] bArr, int i8) throws IOException;

    public byte[] h() {
        return this.f18298j;
    }
}
