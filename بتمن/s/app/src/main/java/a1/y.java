package a1;

import com.google.android.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;
import r1.b;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final p2.a0 f207a = new p2.a0(10);

    public Metadata a(m mVar, b.a aVar) throws IOException {
        Metadata metadataE = null;
        int i8 = 0;
        while (true) {
            try {
                mVar.n(this.f207a.d(), 0, 10);
                this.f207a.O(0);
                if (this.f207a.F() != 4801587) {
                    break;
                }
                this.f207a.P(3);
                int iB = this.f207a.B();
                int i9 = iB + 10;
                if (metadataE == null) {
                    byte[] bArr = new byte[i9];
                    System.arraycopy(this.f207a.d(), 0, bArr, 0, 10);
                    mVar.n(bArr, 10, iB);
                    metadataE = new r1.b(aVar).e(bArr, i9);
                } else {
                    mVar.f(iB);
                }
                i8 += i9;
            } catch (EOFException unused) {
            }
        }
        mVar.k();
        mVar.f(i8);
        return metadataE;
    }
}
