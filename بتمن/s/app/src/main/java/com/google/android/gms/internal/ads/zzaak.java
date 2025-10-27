package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzaak extends zzaal implements com.google.android.gms.ads.internal.gmsg.zzv<zzaqw> {

    /* renamed from: c, reason: collision with root package name */
    private final zzaqw f7451c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f7452d;

    /* renamed from: e, reason: collision with root package name */
    private final WindowManager f7453e;

    /* renamed from: f, reason: collision with root package name */
    private final zzmw f7454f;

    /* renamed from: g, reason: collision with root package name */
    private DisplayMetrics f7455g;

    /* renamed from: h, reason: collision with root package name */
    private float f7456h;

    /* renamed from: i, reason: collision with root package name */
    private int f7457i;

    /* renamed from: j, reason: collision with root package name */
    private int f7458j;

    /* renamed from: k, reason: collision with root package name */
    private int f7459k;

    /* renamed from: l, reason: collision with root package name */
    private int f7460l;

    /* renamed from: m, reason: collision with root package name */
    private int f7461m;

    /* renamed from: n, reason: collision with root package name */
    private int f7462n;

    /* renamed from: o, reason: collision with root package name */
    private int f7463o;

    public zzaak(zzaqw zzaqwVar, Context context, zzmw zzmwVar) {
        super(zzaqwVar);
        this.f7457i = -1;
        this.f7458j = -1;
        this.f7460l = -1;
        this.f7461m = -1;
        this.f7462n = -1;
        this.f7463o = -1;
        this.f7451c = zzaqwVar;
        this.f7452d = context;
        this.f7454f = zzmwVar;
        this.f7453e = (WindowManager) context.getSystemService("window");
    }

    public final void g(int i8, int i9) {
        int i10 = this.f7452d instanceof Activity ? zzbv.f().c0((Activity) this.f7452d)[0] : 0;
        if (this.f7451c.I0() == null || !this.f7451c.I0().f()) {
            zzkb.b();
            this.f7462n = zzamu.j(this.f7452d, this.f7451c.getWidth());
            zzkb.b();
            this.f7463o = zzamu.j(this.f7452d, this.f7451c.getHeight());
        }
        f(i8, i9 - i10, this.f7462n, this.f7463o);
        this.f7451c.y4().b(i8, i9);
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        int iK;
        this.f7455g = new DisplayMetrics();
        Display defaultDisplay = this.f7453e.getDefaultDisplay();
        defaultDisplay.getMetrics(this.f7455g);
        this.f7456h = this.f7455g.density;
        this.f7459k = defaultDisplay.getRotation();
        zzkb.b();
        DisplayMetrics displayMetrics = this.f7455g;
        this.f7457i = zzamu.k(displayMetrics, displayMetrics.widthPixels);
        zzkb.b();
        DisplayMetrics displayMetrics2 = this.f7455g;
        this.f7458j = zzamu.k(displayMetrics2, displayMetrics2.heightPixels);
        Activity activityC = this.f7451c.C();
        if (activityC == null || activityC.getWindow() == null) {
            this.f7460l = this.f7457i;
            iK = this.f7458j;
        } else {
            zzbv.f();
            int[] iArrZ = zzakk.Z(activityC);
            zzkb.b();
            this.f7460l = zzamu.k(this.f7455g, iArrZ[0]);
            zzkb.b();
            iK = zzamu.k(this.f7455g, iArrZ[1]);
        }
        this.f7461m = iK;
        if (this.f7451c.I0().f()) {
            this.f7462n = this.f7457i;
            this.f7463o = this.f7458j;
        } else {
            this.f7451c.measure(0, 0);
        }
        a(this.f7457i, this.f7458j, this.f7460l, this.f7461m, this.f7456h, this.f7459k);
        this.f7451c.P("onDeviceFeaturesReceived", new zzaah(new zzaaj().g(this.f7454f.b()).f(this.f7454f.c()).h(this.f7454f.e()).i(this.f7454f.d()).j(true)).a());
        int[] iArr = new int[2];
        this.f7451c.getLocationOnScreen(iArr);
        zzkb.b();
        int iJ = zzamu.j(this.f7452d, iArr[0]);
        zzkb.b();
        g(iJ, zzamu.j(this.f7452d, iArr[1]));
        if (zzane.b(2)) {
            zzane.h("Dispatching Ready Event.");
        }
        d(this.f7451c.Z().f8152g);
    }
}
