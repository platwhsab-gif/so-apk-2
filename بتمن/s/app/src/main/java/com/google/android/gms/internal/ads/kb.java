package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class kb implements jb {
    kb() {
    }

    @Override // com.google.android.gms.internal.ads.jb
    public final Object a(Object obj) {
        return zzbco.g().h();
    }

    @Override // com.google.android.gms.internal.ads.jb
    public final Object b(Object obj) {
        ((zzbco) obj).f();
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.jb
    public final boolean c(Object obj) {
        return !((zzbco) obj).c();
    }

    @Override // com.google.android.gms.internal.ads.jb
    public final Map<?, ?> d(Object obj) {
        return (zzbco) obj;
    }

    @Override // com.google.android.gms.internal.ads.jb
    public final Map<?, ?> e(Object obj) {
        return (zzbco) obj;
    }

    @Override // com.google.android.gms.internal.ads.jb
    public final int f(int i8, Object obj, Object obj2) {
        zzbco zzbcoVar = (zzbco) obj;
        if (zzbcoVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzbcoVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.ads.jb
    public final ib<?, ?> g(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.ads.jb
    public final Object h(Object obj, Object obj2) {
        zzbco zzbcoVarH = (zzbco) obj;
        zzbco zzbcoVar = (zzbco) obj2;
        if (!zzbcoVar.isEmpty()) {
            if (!zzbcoVarH.c()) {
                zzbcoVarH = zzbcoVarH.h();
            }
            zzbcoVarH.d(zzbcoVar);
        }
        return zzbcoVarH;
    }
}
