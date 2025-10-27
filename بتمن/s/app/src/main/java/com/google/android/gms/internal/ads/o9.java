package com.google.android.gms.internal.ads;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
final class o9 {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<p9, List<Throwable>> f6963a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<Throwable> f6964b = new ReferenceQueue<>();

    o9() {
    }

    public final List<Throwable> a(Throwable th, boolean z8) {
        while (true) {
            Reference<? extends Throwable> referencePoll = this.f6964b.poll();
            if (referencePoll == null) {
                return this.f6963a.get(new p9(th, null));
            }
            this.f6963a.remove(referencePoll);
        }
    }
}
