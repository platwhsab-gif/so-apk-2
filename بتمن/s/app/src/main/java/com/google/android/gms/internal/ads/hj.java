package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.LinkedList;

@zzadh
/* loaded from: classes.dex */
final class hj {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedList<ij> f6706a;

    /* renamed from: b, reason: collision with root package name */
    private zzjj f6707b;

    /* renamed from: c, reason: collision with root package name */
    private final String f6708c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6709d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6710e;

    hj(zzjj zzjjVar, String str, int i8) {
        Preconditions.k(zzjjVar);
        Preconditions.k(str);
        this.f6706a = new LinkedList<>();
        this.f6707b = zzjjVar;
        this.f6708c = str;
        this.f6709d = i8;
    }

    final String a() {
        return this.f6708c;
    }

    final int b() {
        return this.f6709d;
    }

    final int c() {
        return this.f6706a.size();
    }

    final void e(zzss zzssVar, zzjj zzjjVar) {
        this.f6706a.add(new ij(this, zzssVar, zzjjVar));
    }

    final boolean g(zzss zzssVar) {
        ij ijVar = new ij(this, zzssVar);
        this.f6706a.add(ijVar);
        return ijVar.a();
    }

    final ij h(zzjj zzjjVar) {
        if (zzjjVar != null) {
            this.f6707b = zzjjVar;
        }
        return this.f6706a.remove();
    }

    final zzjj i() {
        return this.f6707b;
    }

    final int j() {
        Iterator<ij> it = this.f6706a.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            if (it.next().f6744e) {
                i8++;
            }
        }
        return i8;
    }

    final int k() {
        Iterator<ij> it = this.f6706a.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            if (it.next().a()) {
                i8++;
            }
        }
        return i8;
    }

    final void l() {
        this.f6710e = true;
    }

    final boolean m() {
        return this.f6710e;
    }
}
