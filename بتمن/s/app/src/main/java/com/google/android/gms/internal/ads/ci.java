package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
final class ci {

    /* renamed from: a, reason: collision with root package name */
    private final List<cj> f6530a = new ArrayList();

    ci() {
    }

    final void b(dj djVar) {
        Handler handler = zzakk.f8052h;
        Iterator<cj> it = this.f6530a.iterator();
        while (it.hasNext()) {
            handler.post(new bj(this, it.next(), djVar));
        }
        this.f6530a.clear();
    }
}
