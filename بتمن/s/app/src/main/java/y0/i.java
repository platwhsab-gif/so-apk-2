package y0;

import v0.r1;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f18998a;

    /* renamed from: b, reason: collision with root package name */
    public final r1 f18999b;

    /* renamed from: c, reason: collision with root package name */
    public final r1 f19000c;

    /* renamed from: d, reason: collision with root package name */
    public final int f19001d;

    /* renamed from: e, reason: collision with root package name */
    public final int f19002e;

    public i(String str, r1 r1Var, r1 r1Var2, int i8, int i9) {
        p2.a.a(i8 == 0 || i9 == 0);
        this.f18998a = p2.a.d(str);
        this.f18999b = (r1) p2.a.e(r1Var);
        this.f19000c = (r1) p2.a.e(r1Var2);
        this.f19001d = i8;
        this.f19002e = i9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f19001d == iVar.f19001d && this.f19002e == iVar.f19002e && this.f18998a.equals(iVar.f18998a) && this.f18999b.equals(iVar.f18999b) && this.f19000c.equals(iVar.f19000c);
    }

    public int hashCode() {
        return ((((((((527 + this.f19001d) * 31) + this.f19002e) * 31) + this.f18998a.hashCode()) * 31) + this.f18999b.hashCode()) * 31) + this.f19000c.hashCode();
    }
}
