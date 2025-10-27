package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class lc implements Iterator {

    /* renamed from: g, reason: collision with root package name */
    private int f6867g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6868h;

    /* renamed from: i, reason: collision with root package name */
    private Iterator f6869i;

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ dc f6870j;

    private lc(dc dcVar) {
        this.f6870j = dcVar;
        this.f6867g = -1;
    }

    /* synthetic */ lc(dc dcVar, ec ecVar) {
        this(dcVar);
    }

    private final Iterator a() {
        if (this.f6869i == null) {
            this.f6869i = this.f6870j.f6559i.entrySet().iterator();
        }
        return this.f6869i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6867g + 1 < this.f6870j.f6558h.size() || (!this.f6870j.f6559i.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f6868h = true;
        int i8 = this.f6867g + 1;
        this.f6867g = i8;
        return (Map.Entry) (i8 < this.f6870j.f6558h.size() ? this.f6870j.f6558h.get(this.f6867g) : a().next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6868h) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f6868h = false;
        this.f6870j.j();
        if (this.f6867g >= this.f6870j.f6558h.size()) {
            a().remove();
            return;
        }
        dc dcVar = this.f6870j;
        int i8 = this.f6867g;
        this.f6867g = i8 - 1;
        dcVar.p(i8);
    }
}
