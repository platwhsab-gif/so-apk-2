package com.google.android.gms.internal.firebase_messaging;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
final class d {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<e, List<Throwable>> f10115a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<Throwable> f10116b = new ReferenceQueue<>();

    d() {
    }

    public final List<Throwable> a(Throwable th, boolean z8) {
        while (true) {
            Reference<? extends Throwable> referencePoll = this.f10116b.poll();
            if (referencePoll == null) {
                break;
            }
            this.f10115a.remove(referencePoll);
        }
        List<Throwable> list = this.f10115a.get(new e(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.f10115a.putIfAbsent(new e(th, this.f10116b), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
