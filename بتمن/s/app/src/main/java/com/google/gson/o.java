package com.google.gson;

import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class o extends l {

    /* renamed from: a, reason: collision with root package name */
    private final f3.g<String, l> f10752a = new f3.g<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof o) && ((o) obj).f10752a.equals(this.f10752a));
    }

    public int hashCode() {
        return this.f10752a.hashCode();
    }

    public void k(String str, l lVar) {
        f3.g<String, l> gVar = this.f10752a;
        if (lVar == null) {
            lVar = n.f10751a;
        }
        gVar.put(str, lVar);
    }

    public Set<Map.Entry<String, l>> l() {
        return this.f10752a.entrySet();
    }
}
