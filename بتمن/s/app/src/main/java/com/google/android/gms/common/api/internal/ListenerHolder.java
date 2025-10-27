package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executor;

@KeepForSdk
/* loaded from: classes.dex */
public final class ListenerHolder<L> {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f5621a;

    /* renamed from: b, reason: collision with root package name */
    private volatile L f5622b;

    /* renamed from: c, reason: collision with root package name */
    private volatile ListenerKey<L> f5623c;

    @KeepForSdk
    public static final class ListenerKey<L> {

        /* renamed from: a, reason: collision with root package name */
        private final L f5624a;

        /* renamed from: b, reason: collision with root package name */
        private final String f5625b;

        @KeepForSdk
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ListenerKey)) {
                return false;
            }
            ListenerKey listenerKey = (ListenerKey) obj;
            return this.f5624a == listenerKey.f5624a && this.f5625b.equals(listenerKey.f5625b);
        }

        @KeepForSdk
        public int hashCode() {
            return (System.identityHashCode(this.f5624a) * 31) + this.f5625b.hashCode();
        }
    }

    @KeepForSdk
    public interface Notifier<L> {
        @KeepForSdk
        void a(L l8);

        @KeepForSdk
        void b();
    }

    @KeepForSdk
    public void a() {
        this.f5622b = null;
        this.f5623c = null;
    }

    @KeepForSdk
    public ListenerKey<L> b() {
        return this.f5623c;
    }

    @KeepForSdk
    public void c(final Notifier<? super L> notifier) {
        Preconditions.l(notifier, "Notifier must not be null");
        this.f5621a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.zacb
            @Override // java.lang.Runnable
            public final void run() {
                this.f5828g.d(notifier);
            }
        });
    }

    final void d(Notifier<? super L> notifier) {
        L l8 = this.f5622b;
        if (l8 == null) {
            notifier.b();
            return;
        }
        try {
            notifier.a(l8);
        } catch (RuntimeException e8) {
            notifier.b();
            throw e8;
        }
    }
}
