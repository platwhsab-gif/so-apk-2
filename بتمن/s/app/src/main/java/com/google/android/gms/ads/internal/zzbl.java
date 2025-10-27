package com.google.android.gms.ads.internal;

import android.os.Bundle;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzjj;
import java.lang.ref.WeakReference;

@zzadh
/* loaded from: classes.dex */
public final class zzbl {

    /* renamed from: a, reason: collision with root package name */
    private final zzbn f5269a;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f5270b;

    /* renamed from: c, reason: collision with root package name */
    private zzjj f5271c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5272d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5273e;

    /* renamed from: f, reason: collision with root package name */
    private long f5274f;

    public zzbl(zza zzaVar) {
        this(zzaVar, new zzbn(zzakk.f8052h));
    }

    @VisibleForTesting
    private zzbl(zza zzaVar, zzbn zzbnVar) {
        this.f5272d = false;
        this.f5273e = false;
        this.f5274f = 0L;
        this.f5269a = zzbnVar;
        this.f5270b = new z(this, new WeakReference(zzaVar));
    }

    static /* synthetic */ boolean e(zzbl zzblVar, boolean z8) {
        zzblVar.f5272d = false;
        return false;
    }

    public final void a() {
        this.f5272d = false;
        this.f5269a.b(this.f5270b);
    }

    public final void b() {
        this.f5273e = true;
        if (this.f5272d) {
            this.f5269a.b(this.f5270b);
        }
    }

    public final void c() {
        this.f5273e = false;
        if (this.f5272d) {
            this.f5272d = false;
            d(this.f5271c, this.f5274f);
        }
    }

    public final void d(zzjj zzjjVar, long j8) {
        if (this.f5272d) {
            zzane.i("An ad refresh is already scheduled.");
            return;
        }
        this.f5271c = zzjjVar;
        this.f5272d = true;
        this.f5274f = j8;
        if (this.f5273e) {
            return;
        }
        StringBuilder sb = new StringBuilder(65);
        sb.append("Scheduling ad refresh ");
        sb.append(j8);
        sb.append(" milliseconds from now.");
        zzane.h(sb.toString());
        this.f5269a.a(this.f5270b, j8);
    }

    public final void g() {
        Bundle bundle;
        this.f5273e = false;
        this.f5272d = false;
        zzjj zzjjVar = this.f5271c;
        if (zzjjVar != null && (bundle = zzjjVar.f9281i) != null) {
            bundle.remove("_ad");
        }
        d(this.f5271c, 0L);
    }

    public final boolean h() {
        return this.f5272d;
    }

    public final void i(zzjj zzjjVar) {
        this.f5271c = zzjjVar;
    }

    public final void j(zzjj zzjjVar) {
        d(zzjjVar, 60000L);
    }
}
