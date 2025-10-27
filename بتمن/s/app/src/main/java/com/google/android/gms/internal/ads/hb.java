package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class hb implements nb {

    /* renamed from: a, reason: collision with root package name */
    private nb[] f6699a;

    hb(nb... nbVarArr) {
        this.f6699a = nbVarArr;
    }

    @Override // com.google.android.gms.internal.ads.nb
    public final boolean a(Class<?> cls) {
        for (nb nbVar : this.f6699a) {
            if (nbVar.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.nb
    public final mb b(Class<?> cls) {
        for (nb nbVar : this.f6699a) {
            if (nbVar.a(cls)) {
                return nbVar.b(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
