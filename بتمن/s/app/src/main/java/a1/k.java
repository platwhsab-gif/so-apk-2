package a1;

import a1.e0;
import java.io.EOFException;
import java.io.IOException;
import v0.r1;

/* loaded from: classes.dex */
public final class k implements e0 {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f181a = new byte[4096];

    @Override // a1.e0
    public void a(p2.a0 a0Var, int i8, int i9) {
        a0Var.P(i8);
    }

    @Override // a1.e0
    public void b(r1 r1Var) {
    }

    @Override // a1.e0
    public /* synthetic */ int c(o2.i iVar, int i8, boolean z8) {
        return d0.a(this, iVar, i8, z8);
    }

    @Override // a1.e0
    public /* synthetic */ void d(p2.a0 a0Var, int i8) {
        d0.b(this, a0Var, i8);
    }

    @Override // a1.e0
    public int e(o2.i iVar, int i8, boolean z8, int i9) throws IOException {
        int i10 = iVar.read(this.f181a, 0, Math.min(this.f181a.length, i8));
        if (i10 != -1) {
            return i10;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // a1.e0
    public void f(long j8, int i8, int i9, int i10, e0.a aVar) {
    }
}
