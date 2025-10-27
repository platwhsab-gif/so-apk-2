package o2;

import android.net.Uri;
import android.util.Base64;
import java.io.IOException;
import java.net.URLDecoder;
import v0.m2;

/* loaded from: classes.dex */
public final class j extends g {

    /* renamed from: e, reason: collision with root package name */
    private p f15208e;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f15209f;

    /* renamed from: g, reason: collision with root package name */
    private int f15210g;

    /* renamed from: h, reason: collision with root package name */
    private int f15211h;

    public j() {
        super(false);
    }

    @Override // o2.l
    public Uri U0() {
        p pVar = this.f15208e;
        if (pVar != null) {
            return pVar.f15246a;
        }
        return null;
    }

    @Override // o2.l
    public void close() {
        if (this.f15209f != null) {
            this.f15209f = null;
            p();
        }
        this.f15208e = null;
    }

    @Override // o2.l
    public long j(p pVar) throws IOException {
        q(pVar);
        this.f15208e = pVar;
        Uri uri = pVar.f15246a;
        String scheme = uri.getScheme();
        p2.a.b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrQ0 = p2.m0.Q0(uri.getSchemeSpecificPart(), ",");
        if (strArrQ0.length != 2) {
            throw m2.b("Unexpected URI format: " + uri, null);
        }
        String str = strArrQ0[1];
        if (strArrQ0[0].contains(";base64")) {
            try {
                this.f15209f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e8) {
                throw m2.b("Error while parsing Base64 encoded string: " + str, e8);
            }
        } else {
            this.f15209f = p2.m0.m0(URLDecoder.decode(str, s2.d.f16428a.name()));
        }
        long j8 = pVar.f15252g;
        byte[] bArr = this.f15209f;
        if (j8 > bArr.length) {
            this.f15209f = null;
            throw new m(2008);
        }
        int i8 = (int) j8;
        this.f15210g = i8;
        int length = bArr.length - i8;
        this.f15211h = length;
        long j9 = pVar.f15253h;
        if (j9 != -1) {
            this.f15211h = (int) Math.min(length, j9);
        }
        r(pVar);
        long j10 = pVar.f15253h;
        return j10 != -1 ? j10 : this.f15211h;
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        int i10 = this.f15211h;
        if (i10 == 0) {
            return -1;
        }
        int iMin = Math.min(i9, i10);
        System.arraycopy(p2.m0.j(this.f15209f), this.f15210g, bArr, i8, iMin);
        this.f15210g += iMin;
        this.f15211h -= iMin;
        o(iMin);
        return iMin;
    }
}
