package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzoq extends zzqp implements zzpc {

    /* renamed from: g, reason: collision with root package name */
    private String f9674g;

    /* renamed from: h, reason: collision with root package name */
    private List<zzon> f9675h;

    /* renamed from: i, reason: collision with root package name */
    private String f9676i;

    /* renamed from: j, reason: collision with root package name */
    private zzpw f9677j;

    /* renamed from: k, reason: collision with root package name */
    private String f9678k;

    /* renamed from: l, reason: collision with root package name */
    private String f9679l;

    /* renamed from: m, reason: collision with root package name */
    private zzoj f9680m;

    /* renamed from: n, reason: collision with root package name */
    private Bundle f9681n;

    /* renamed from: o, reason: collision with root package name */
    private zzlo f9682o;

    /* renamed from: p, reason: collision with root package name */
    private View f9683p;

    /* renamed from: q, reason: collision with root package name */
    private IObjectWrapper f9684q;

    /* renamed from: r, reason: collision with root package name */
    private String f9685r;

    /* renamed from: s, reason: collision with root package name */
    private Object f9686s = new Object();

    /* renamed from: t, reason: collision with root package name */
    private zzoz f9687t;

    public zzoq(String str, List<zzon> list, String str2, zzpw zzpwVar, String str3, String str4, zzoj zzojVar, Bundle bundle, zzlo zzloVar, View view, IObjectWrapper iObjectWrapper, String str5) {
        this.f9674g = str;
        this.f9675h = list;
        this.f9676i = str2;
        this.f9677j = zzpwVar;
        this.f9678k = str3;
        this.f9679l = str4;
        this.f9680m = zzojVar;
        this.f9681n = bundle;
        this.f9682o = zzloVar;
        this.f9683p = view;
        this.f9684q = iObjectWrapper;
        this.f9685r = str5;
    }

    static /* synthetic */ zzoz m7(zzoq zzoqVar, zzoz zzozVar) {
        zzoqVar.f9687t = null;
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final View K1() {
        return this.f9683p;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzpw W0() {
        return this.f9677j;
    }

    @Override // com.google.android.gms.internal.ads.zzqo, com.google.android.gms.internal.ads.zzpc
    public final List a() {
        return this.f9675h;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String b() {
        return this.f9674g;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final IObjectWrapper c() {
        return this.f9684q;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String d() {
        return this.f9678k;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final zzoj d4() {
        return this.f9680m;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void destroy() {
        zzakk.f8052h.post(new ih(this));
        this.f9674g = null;
        this.f9675h = null;
        this.f9676i = null;
        this.f9677j = null;
        this.f9678k = null;
        this.f9679l = null;
        this.f9680m = null;
        this.f9681n = null;
        this.f9686s = null;
        this.f9682o = null;
        this.f9683p = null;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String f() {
        return this.f9676i;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String g() {
        return this.f9685r;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final Bundle getExtras() {
        return this.f9681n;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzlo getVideoController() {
        return this.f9682o;
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final zzps h() {
        return this.f9680m;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final void h7(zzoz zzozVar) {
        synchronized (this.f9686s) {
            this.f9687t = zzozVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void j(Bundle bundle) {
        synchronized (this.f9686s) {
            zzoz zzozVar = this.f9687t;
            if (zzozVar == null) {
                zzane.a("#001 Attempt to perform click before app native ad initialized.");
            } else {
                zzozVar.j(bundle);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final boolean p(Bundle bundle) {
        synchronized (this.f9686s) {
            zzoz zzozVar = this.f9687t;
            if (zzozVar == null) {
                zzane.a("#002 Attempt to record impression before native ad initialized.");
                return false;
            }
            return zzozVar.p(bundle);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final IObjectWrapper r() {
        return ObjectWrapper.Z(this.f9687t);
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final void s(Bundle bundle) {
        synchronized (this.f9686s) {
            zzoz zzozVar = this.f9687t;
            if (zzozVar == null) {
                zzane.a("#003 Attempt to report touch event before native ad initialized.");
            } else {
                zzozVar.s(bundle);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqo
    public final String t() {
        return this.f9679l;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final String u3() {
        return "1";
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final String y() {
        return "";
    }
}
