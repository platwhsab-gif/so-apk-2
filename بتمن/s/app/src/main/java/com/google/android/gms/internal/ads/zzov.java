package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzov extends zzrs implements zzpc {

    /* renamed from: g, reason: collision with root package name */
    private String f9696g;

    /* renamed from: h, reason: collision with root package name */
    private List<zzon> f9697h;

    /* renamed from: i, reason: collision with root package name */
    private String f9698i;

    /* renamed from: j, reason: collision with root package name */
    private zzpw f9699j;

    /* renamed from: k, reason: collision with root package name */
    private String f9700k;

    /* renamed from: l, reason: collision with root package name */
    private String f9701l;

    /* renamed from: m, reason: collision with root package name */
    private double f9702m;

    /* renamed from: n, reason: collision with root package name */
    private String f9703n;

    /* renamed from: o, reason: collision with root package name */
    private String f9704o;

    /* renamed from: p, reason: collision with root package name */
    private zzoj f9705p;

    /* renamed from: q, reason: collision with root package name */
    private zzlo f9706q;

    /* renamed from: r, reason: collision with root package name */
    private View f9707r;

    /* renamed from: s, reason: collision with root package name */
    private IObjectWrapper f9708s;

    /* renamed from: t, reason: collision with root package name */
    private String f9709t;

    /* renamed from: u, reason: collision with root package name */
    private Bundle f9710u;

    /* renamed from: v, reason: collision with root package name */
    private Object f9711v = new Object();

    /* renamed from: w, reason: collision with root package name */
    private zzoz f9712w;

    public zzov(String str, List<zzon> list, String str2, zzpw zzpwVar, String str3, String str4, double d8, String str5, String str6, zzoj zzojVar, zzlo zzloVar, View view, IObjectWrapper iObjectWrapper, String str7, Bundle bundle) {
        this.f9696g = str;
        this.f9697h = list;
        this.f9698i = str2;
        this.f9699j = zzpwVar;
        this.f9700k = str3;
        this.f9701l = str4;
        this.f9702m = d8;
        this.f9703n = str5;
        this.f9704o = str6;
        this.f9705p = zzojVar;
        this.f9706q = zzloVar;
        this.f9707r = view;
        this.f9708s = iObjectWrapper;
        this.f9709t = str7;
        this.f9710u = bundle;
    }

    static /* synthetic */ zzoz m7(zzov zzovVar, zzoz zzozVar) {
        zzovVar.f9712w = null;
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final View K1() {
        return this.f9707r;
    }

    @Override // com.google.android.gms.internal.ads.zzrr, com.google.android.gms.internal.ads.zzpc
    public final List a() {
        return this.f9697h;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String b() {
        return this.f9696g;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final IObjectWrapper c() {
        return this.f9708s;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String d() {
        return this.f9700k;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final void d0() {
        this.f9712w.d0();
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final zzoj d4() {
        return this.f9705p;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final void destroy() {
        zzakk.f8052h.post(new lh(this));
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String f() {
        return this.f9698i;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String g() {
        return this.f9709t;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final Bundle getExtras() {
        return this.f9710u;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final zzlo getVideoController() {
        return this.f9706q;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final zzps h() {
        return this.f9705p;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final void h7(zzoz zzozVar) {
        synchronized (this.f9711v) {
            this.f9712w = zzozVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final void j(Bundle bundle) {
        synchronized (this.f9711v) {
            zzoz zzozVar = this.f9712w;
            if (zzozVar == null) {
                zzane.a("#001 Attempt to perform click before app native ad initialized.");
            } else {
                zzozVar.j(bundle);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String k() {
        return this.f9704o;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final zzpw m() {
        return this.f9699j;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final double o() {
        return this.f9702m;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final boolean p(Bundle bundle) {
        synchronized (this.f9711v) {
            zzoz zzozVar = this.f9712w;
            if (zzozVar == null) {
                zzane.a("#002 Attempt to record impression before native ad initialized.");
                return false;
            }
            return zzozVar.p(bundle);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final IObjectWrapper r() {
        return ObjectWrapper.Z(this.f9712w);
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final void s(Bundle bundle) {
        synchronized (this.f9711v) {
            zzoz zzozVar = this.f9712w;
            if (zzozVar == null) {
                zzane.a("#003 Attempt to report touch event before native ad initialized.");
            } else {
                zzozVar.s(bundle);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String t() {
        return this.f9701l;
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final String u() {
        return this.f9703n;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final String u3() {
        return "6";
    }

    @Override // com.google.android.gms.internal.ads.zzrr
    public final void w0(zzro zzroVar) {
        this.f9712w.w0(zzroVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final String y() {
        return "";
    }
}
