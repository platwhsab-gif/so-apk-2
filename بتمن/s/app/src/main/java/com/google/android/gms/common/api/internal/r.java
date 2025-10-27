package com.google.android.gms.common.api.internal;

/* loaded from: classes.dex */
abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private final zabf f5727a;

    protected r(zabf zabfVar) {
        this.f5727a = zabfVar;
    }

    protected abstract void a();

    public final void b(zabi zabiVar) {
        zabiVar.f5795g.lock();
        try {
            if (zabiVar.f5805q == this.f5727a) {
                a();
            }
        } finally {
            zabiVar.f5795g.unlock();
        }
    }
}
