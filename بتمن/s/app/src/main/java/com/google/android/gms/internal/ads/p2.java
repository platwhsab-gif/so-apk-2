package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Iterator;

/* loaded from: classes.dex */
final class p2 extends q2 {

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ Bundle f6985d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ zzakd f6986e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    p2(zzakd zzakdVar, Bundle bundle) {
        super(null);
        this.f6986e = zzakdVar;
        this.f6985d = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        Iterator it = this.f6986e.f8032c.iterator();
        while (it.hasNext()) {
            ((zzakh) it.next()).a(this.f6985d);
        }
    }
}
