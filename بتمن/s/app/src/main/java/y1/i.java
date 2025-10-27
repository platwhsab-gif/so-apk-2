package y1;

import android.net.Uri;
import p2.k0;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final long f19072a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19073b;

    /* renamed from: c, reason: collision with root package name */
    private final String f19074c;

    /* renamed from: d, reason: collision with root package name */
    private int f19075d;

    public i(String str, long j8, long j9) {
        this.f19074c = str == null ? "" : str;
        this.f19072a = j8;
        this.f19073b = j9;
    }

    public i a(i iVar, String str) {
        String strC = c(str);
        if (iVar != null && strC.equals(iVar.c(str))) {
            long j8 = this.f19073b;
            if (j8 != -1) {
                long j9 = this.f19072a;
                if (j9 + j8 == iVar.f19072a) {
                    long j10 = iVar.f19073b;
                    return new i(strC, j9, j10 != -1 ? j8 + j10 : -1L);
                }
            }
            long j11 = iVar.f19073b;
            if (j11 != -1) {
                long j12 = iVar.f19072a;
                if (j12 + j11 == this.f19072a) {
                    return new i(strC, j12, j8 != -1 ? j11 + j8 : -1L);
                }
            }
        }
        return null;
    }

    public Uri b(String str) {
        return k0.e(str, this.f19074c);
    }

    public String c(String str) {
        return k0.d(str, this.f19074c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f19072a == iVar.f19072a && this.f19073b == iVar.f19073b && this.f19074c.equals(iVar.f19074c);
    }

    public int hashCode() {
        if (this.f19075d == 0) {
            this.f19075d = ((((527 + ((int) this.f19072a)) * 31) + ((int) this.f19073b)) * 31) + this.f19074c.hashCode();
        }
        return this.f19075d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f19074c + ", start=" + this.f19072a + ", length=" + this.f19073b + ")";
    }
}
