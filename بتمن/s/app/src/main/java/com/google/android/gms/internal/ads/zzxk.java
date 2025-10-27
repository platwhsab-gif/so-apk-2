package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzxk implements zzww {

    /* renamed from: a, reason: collision with root package name */
    private final zzaef f9987a;

    /* renamed from: b, reason: collision with root package name */
    private final zzxn f9988b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f9989c;

    /* renamed from: e, reason: collision with root package name */
    private final zzwy f9991e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f9992f;

    /* renamed from: g, reason: collision with root package name */
    private final long f9993g;

    /* renamed from: h, reason: collision with root package name */
    private final long f9994h;

    /* renamed from: i, reason: collision with root package name */
    private final zznx f9995i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f9996j;

    /* renamed from: k, reason: collision with root package name */
    private final String f9997k;

    /* renamed from: m, reason: collision with root package name */
    private zzxb f9999m;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f10001o;

    /* renamed from: d, reason: collision with root package name */
    private final Object f9990d = new Object();

    /* renamed from: l, reason: collision with root package name */
    private boolean f9998l = false;

    /* renamed from: n, reason: collision with root package name */
    private List<zzxe> f10000n = new ArrayList();

    public zzxk(Context context, zzaef zzaefVar, zzxn zzxnVar, zzwy zzwyVar, boolean z8, boolean z9, String str, long j8, long j9, zznx zznxVar, boolean z10) {
        this.f9989c = context;
        this.f9987a = zzaefVar;
        this.f9988b = zzxnVar;
        this.f9991e = zzwyVar;
        this.f9992f = z8;
        this.f9996j = z9;
        this.f9997k = str;
        this.f9993g = j8;
        this.f9994h = j9;
        this.f9995i = zznxVar;
        this.f10001o = z10;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:50:0x016d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // com.google.android.gms.internal.ads.zzww
    public final com.google.android.gms.internal.ads.zzxe a(java.util.List<com.google.android.gms.internal.ads.zzwx> r34) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzxk.a(java.util.List):com.google.android.gms.internal.ads.zzxe");
    }

    @Override // com.google.android.gms.internal.ads.zzww
    public final List<zzxe> b() {
        return this.f10000n;
    }

    @Override // com.google.android.gms.internal.ads.zzww
    public final void cancel() {
        synchronized (this.f9990d) {
            this.f9998l = true;
            zzxb zzxbVar = this.f9999m;
            if (zzxbVar != null) {
                zzxbVar.c();
            }
        }
    }
}
