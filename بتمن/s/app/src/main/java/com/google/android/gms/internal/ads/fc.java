package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class fc implements Iterator {

    /* renamed from: g, reason: collision with root package name */
    private int f6620g;

    /* renamed from: h, reason: collision with root package name */
    private Iterator f6621h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ dc f6622i;

    private fc(dc dcVar) {
        this.f6622i = dcVar;
        this.f6620g = dcVar.f6558h.size();
    }

    /* synthetic */ fc(dc dcVar, ec ecVar) {
        this(dcVar);
    }

    private final Iterator a() {
        if (this.f6621h == null) {
            this.f6621h = this.f6622i.f6562l.entrySet().iterator();
        }
        return this.f6621h;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i8 = this.f6620g;
        return (i8 > 0 && i8 <= this.f6622i.f6558h.size()) || a().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Object next;
        if (a().hasNext()) {
            next = a().next();
        } else {
            List list = this.f6622i.f6558h;
            int i8 = this.f6620g - 1;
            this.f6620g = i8;
            next = list.get(i8);
        }
        return (Map.Entry) next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
