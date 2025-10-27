package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* loaded from: classes.dex */
final class gc extends mc {

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ dc f6659h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private gc(dc dcVar) {
        super(dcVar, null);
        this.f6659h = dcVar;
    }

    /* synthetic */ gc(dc dcVar, ec ecVar) {
        this(dcVar);
    }

    @Override // com.google.android.gms.internal.ads.mc, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new fc(this.f6659h, null);
    }
}
