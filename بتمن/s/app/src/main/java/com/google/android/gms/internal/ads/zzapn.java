package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

@zzadh
/* loaded from: classes.dex */
public final class zzapn {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8206a;

    /* renamed from: b, reason: collision with root package name */
    private final zzapw f8207b;

    /* renamed from: c, reason: collision with root package name */
    private final ViewGroup f8208c;

    /* renamed from: d, reason: collision with root package name */
    private zzapi f8209d;

    @VisibleForTesting
    private zzapn(Context context, ViewGroup viewGroup, zzapw zzapwVar, zzapi zzapiVar) {
        this.f8206a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f8208c = viewGroup;
        this.f8207b = zzapwVar;
        this.f8209d = null;
    }

    public zzapn(Context context, ViewGroup viewGroup, zzaqw zzaqwVar) {
        this(context, viewGroup, zzaqwVar, null);
    }

    public final void a() {
        Preconditions.f("onDestroy must be called from the UI thread.");
        zzapi zzapiVar = this.f8209d;
        if (zzapiVar != null) {
            zzapiVar.j();
            this.f8208c.removeView(this.f8209d);
            this.f8209d = null;
        }
    }

    public final void b() {
        Preconditions.f("onPause must be called from the UI thread.");
        zzapi zzapiVar = this.f8209d;
        if (zzapiVar != null) {
            zzapiVar.k();
        }
    }

    public final void c(int i8, int i9, int i10, int i11, int i12, boolean z8, zzapv zzapvVar) {
        if (this.f8209d != null) {
            return;
        }
        zznq.a(this.f8207b.c0().c(), this.f8207b.v0(), "vpr2");
        Context context = this.f8206a;
        zzapw zzapwVar = this.f8207b;
        zzapi zzapiVar = new zzapi(context, zzapwVar, i12, z8, zzapwVar.c0().c(), zzapvVar);
        this.f8209d = zzapiVar;
        this.f8208c.addView(zzapiVar, 0, new ViewGroup.LayoutParams(-1, -1));
        this.f8209d.t(i8, i9, i10, i11);
        this.f8207b.w0(false);
    }

    public final void d(int i8, int i9, int i10, int i11) {
        Preconditions.f("The underlay may only be modified from the UI thread.");
        zzapi zzapiVar = this.f8209d;
        if (zzapiVar != null) {
            zzapiVar.t(i8, i9, i10, i11);
        }
    }

    public final zzapi e() {
        Preconditions.f("getAdVideoUnderlay must be called from the UI thread.");
        return this.f8209d;
    }
}
