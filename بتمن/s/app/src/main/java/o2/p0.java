package o2;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class p0 implements l {

    /* renamed from: a, reason: collision with root package name */
    private final l f15267a;

    /* renamed from: b, reason: collision with root package name */
    private long f15268b;

    /* renamed from: c, reason: collision with root package name */
    private Uri f15269c = Uri.EMPTY;

    /* renamed from: d, reason: collision with root package name */
    private Map<String, List<String>> f15270d = Collections.emptyMap();

    public p0(l lVar) {
        this.f15267a = (l) p2.a.e(lVar);
    }

    @Override // o2.l
    public Uri U0() {
        return this.f15267a.U0();
    }

    @Override // o2.l
    public void c(q0 q0Var) {
        p2.a.e(q0Var);
        this.f15267a.c(q0Var);
    }

    @Override // o2.l
    public void close() throws IOException {
        this.f15267a.close();
    }

    @Override // o2.l
    public Map<String, List<String>> i() {
        return this.f15267a.i();
    }

    @Override // o2.l
    public long j(p pVar) throws IOException {
        this.f15269c = pVar.f15246a;
        this.f15270d = Collections.emptyMap();
        long j8 = this.f15267a.j(pVar);
        this.f15269c = (Uri) p2.a.e(U0());
        this.f15270d = i();
        return j8;
    }

    public long o() {
        return this.f15268b;
    }

    public Uri p() {
        return this.f15269c;
    }

    public Map<String, List<String>> q() {
        return this.f15270d;
    }

    public void r() {
        this.f15268b = 0L;
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        int i10 = this.f15267a.read(bArr, i8, i9);
        if (i10 != -1) {
            this.f15268b += i10;
        }
        return i10;
    }
}
