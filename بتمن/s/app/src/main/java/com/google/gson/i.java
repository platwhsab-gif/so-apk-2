package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class i extends l implements Iterable<l> {

    /* renamed from: g, reason: collision with root package name */
    private final List<l> f10628g = new ArrayList();

    @Override // com.google.gson.l
    public String d() {
        if (this.f10628g.size() == 1) {
            return this.f10628g.get(0).d();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof i) && ((i) obj).f10628g.equals(this.f10628g));
    }

    public int hashCode() {
        return this.f10628g.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<l> iterator() {
        return this.f10628g.iterator();
    }

    public void k(l lVar) {
        if (lVar == null) {
            lVar = n.f10751a;
        }
        this.f10628g.add(lVar);
    }
}
