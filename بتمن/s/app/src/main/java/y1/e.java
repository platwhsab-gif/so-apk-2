package y1;

import p2.m0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f19054a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19055b;

    /* renamed from: c, reason: collision with root package name */
    public final String f19056c;

    public e(String str, String str2, String str3) {
        this.f19054a = str;
        this.f19055b = str2;
        this.f19056c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return m0.c(this.f19054a, eVar.f19054a) && m0.c(this.f19055b, eVar.f19055b) && m0.c(this.f19056c, eVar.f19056c);
    }

    public int hashCode() {
        int iHashCode = this.f19054a.hashCode() * 31;
        String str = this.f19055b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19056c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
