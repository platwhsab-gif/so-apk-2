package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class cb extends ab {

    /* renamed from: c, reason: collision with root package name */
    private static final Class<?> f6519c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private cb() {
        super();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <L> List<L> f(Object obj, long j8, int i8) {
        zzbcc zzbccVar;
        List<L> listG = g(obj, j8);
        if (listG.isEmpty()) {
            List<L> zzbccVar2 = listG instanceof zzbcd ? new zzbcc(i8) : new ArrayList<>(i8);
            vc.g(obj, j8, zzbccVar2);
            return zzbccVar2;
        }
        if (f6519c.isAssignableFrom(listG.getClass())) {
            ArrayList arrayList = new ArrayList(listG.size() + i8);
            arrayList.addAll(listG);
            zzbccVar = arrayList;
        } else {
            if (!(listG instanceof zzbeh)) {
                return listG;
            }
            zzbcc zzbccVar3 = new zzbcc(listG.size() + i8);
            zzbccVar3.addAll((zzbeh) listG);
            zzbccVar = zzbccVar3;
        }
        vc.g(obj, j8, zzbccVar);
        return zzbccVar;
    }

    private static <E> List<E> g(Object obj, long j8) {
        return (List) vc.I(obj, j8);
    }

    @Override // com.google.android.gms.internal.ads.ab
    final <L> List<L> a(Object obj, long j8) {
        return f(obj, j8, 10);
    }

    @Override // com.google.android.gms.internal.ads.ab
    final <E> void b(Object obj, Object obj2, long j8) {
        List listG = g(obj2, j8);
        List listF = f(obj, j8, listG.size());
        int size = listF.size();
        int size2 = listG.size();
        if (size > 0 && size2 > 0) {
            listF.addAll(listG);
        }
        if (size > 0) {
            listG = listF;
        }
        vc.g(obj, j8, listG);
    }

    @Override // com.google.android.gms.internal.ads.ab
    final void e(Object obj, long j8) {
        Object objUnmodifiableList;
        List list = (List) vc.I(obj, j8);
        if (list instanceof zzbcd) {
            objUnmodifiableList = ((zzbcd) list).K();
        } else if (f6519c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        vc.g(obj, j8, objUnmodifiableList);
    }
}
