package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzaqg implements Iterable<zzaqe> {

    /* renamed from: g, reason: collision with root package name */
    private final List<zzaqe> f8273g = new ArrayList();

    public static boolean c(zzapw zzapwVar) {
        zzaqe zzaqeVarD = d(zzapwVar);
        if (zzaqeVarD == null) {
            return false;
        }
        zzaqeVarD.f8271e.b();
        return true;
    }

    static zzaqe d(zzapw zzapwVar) {
        Iterator<zzaqe> it = zzbv.A().iterator();
        while (it.hasNext()) {
            zzaqe next = it.next();
            if (next.f8270d == zzapwVar) {
                return next;
            }
        }
        return null;
    }

    public final void a(zzaqe zzaqeVar) {
        this.f8273g.add(zzaqeVar);
    }

    public final void b(zzaqe zzaqeVar) {
        this.f8273g.remove(zzaqeVar);
    }

    public final int e() {
        return this.f8273g.size();
    }

    @Override // java.lang.Iterable
    public final Iterator<zzaqe> iterator() {
        return this.f8273g.iterator();
    }
}
