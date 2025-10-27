package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzoo extends zzql implements zzpc {

    /* renamed from: g, reason: collision with root package name */
    private String f9658g;

    /* renamed from: h, reason: collision with root package name */
    private List<zzon> f9659h;

    /* renamed from: i, reason: collision with root package name */
    private String f9660i;

    /* renamed from: j, reason: collision with root package name */
    private zzpw f9661j;

    /* renamed from: k, reason: collision with root package name */
    private String f9662k;

    /* renamed from: l, reason: collision with root package name */
    private double f9663l;

    /* renamed from: m, reason: collision with root package name */
    private String f9664m;

    /* renamed from: n, reason: collision with root package name */
    private String f9665n;

    /* renamed from: o, reason: collision with root package name */
    private zzoj f9666o;

    /* renamed from: p, reason: collision with root package name */
    private Bundle f9667p;

    /* renamed from: q, reason: collision with root package name */
    private zzlo f9668q;

    /* renamed from: r, reason: collision with root package name */
    private View f9669r;

    /* renamed from: s, reason: collision with root package name */
    private IObjectWrapper f9670s;

    /* renamed from: t, reason: collision with root package name */
    private String f9671t;

    /* renamed from: u, reason: collision with root package name */
    private Object f9672u = new Object();

    /* renamed from: v, reason: collision with root package name */
    private zzoz f9673v;

    public zzoo(String str, List<zzon> list, String str2, zzpw zzpwVar, String str3, double d8, String str4, String str5, zzoj zzojVar, Bundle bundle, zzlo zzloVar, View view, IObjectWrapper iObjectWrapper, String str6) {
        this.f9658g = str;
        this.f9659h = list;
        this.f9660i = str2;
        this.f9661j = zzpwVar;
        this.f9662k = str3;
        this.f9663l = d8;
        this.f9664m = str4;
        this.f9665n = str5;
        this.f9666o = zzojVar;
        this.f9667p = bundle;
        this.f9668q = zzloVar;
        this.f9669r = view;
        this.f9670s = iObjectWrapper;
        this.f9671t = str6;
    }

    static /* synthetic */ zzoz m7(zzoo zzooVar, zzoz zzozVar) {
        zzooVar.f9673v = null;
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final View K1() {
        return this.f9669r;
    }

    @Override // com.google.android.gms.internal.ads.zzqk, com.google.android.gms.internal.ads.zzpc
    public final List a() {
        return this.f9659h;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final String b() {
        return this.f9658g;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final IObjectWrapper c() {
        return this.f9670s;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final String d() {
        return this.f9662k;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final zzoj d4() {
        return this.f9666o;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final void destroy() {
        zzakk.f8052h.post(new hh(this));
        this.f9658g = null;
        this.f9659h = null;
        this.f9660i = null;
        this.f9661j = null;
        this.f9662k = null;
        this.f9663l = 0.0d;
        this.f9664m = null;
        this.f9665n = null;
        this.f9666o = null;
        this.f9667p = null;
        this.f9672u = null;
        this.f9668q = null;
        this.f9669r = null;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final String f() {
        return this.f9660i;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final String g() {
        return this.f9671t;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final Bundle getExtras() {
        return this.f9667p;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final zzlo getVideoController() {
        return this.f9668q;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final zzps h() {
        return this.f9666o;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final void h7(zzoz zzozVar) {
        synchronized (this.f9672u) {
            this.f9673v = zzozVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final void j(Bundle bundle) {
        synchronized (this.f9672u) {
            zzoz zzozVar = this.f9673v;
            if (zzozVar == null) {
                zzane.a("#001 Attempt to perform click before app native ad initialized.");
            } else {
                zzozVar.j(bundle);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final String k() {
        return this.f9665n;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final zzpw m() {
        return this.f9661j;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final double o() {
        return this.f9663l;
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final boolean p(Bundle bundle) {
        synchronized (this.f9672u) {
            zzoz zzozVar = this.f9673v;
            if (zzozVar == null) {
                zzane.a("#002 Attempt to record impression before native ad initialized.");
                return false;
            }
            return zzozVar.p(bundle);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final IObjectWrapper r() {
        return ObjectWrapper.Z(this.f9673v);
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final void s(Bundle bundle) {
        synchronized (this.f9672u) {
            zzoz zzozVar = this.f9673v;
            if (zzozVar == null) {
                zzane.a("#003 Attempt to report touch event before native ad initialized.");
            } else {
                zzozVar.s(bundle);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqk
    public final String u() {
        return this.f9664m;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final String u3() {
        return "2";
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final String y() {
        return "";
    }
}
