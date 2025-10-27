package com.google.android.gms.internal.ads;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Arrays;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzos extends zzqt implements zzpb {

    /* renamed from: g, reason: collision with root package name */
    private final zzoj f9688g;

    /* renamed from: h, reason: collision with root package name */
    private final String f9689h;

    /* renamed from: i, reason: collision with root package name */
    private final m.g<String, zzon> f9690i;

    /* renamed from: j, reason: collision with root package name */
    private final m.g<String, String> f9691j;

    /* renamed from: k, reason: collision with root package name */
    private zzlo f9692k;

    /* renamed from: l, reason: collision with root package name */
    private View f9693l;

    /* renamed from: m, reason: collision with root package name */
    private final Object f9694m = new Object();

    /* renamed from: n, reason: collision with root package name */
    private zzoz f9695n;

    public zzos(String str, m.g<String, zzon> gVar, m.g<String, String> gVar2, zzoj zzojVar, zzlo zzloVar, View view) {
        this.f9689h = str;
        this.f9690i = gVar;
        this.f9691j = gVar2;
        this.f9688g = zzojVar;
        this.f9692k = zzloVar;
        this.f9693l = view;
    }

    static /* synthetic */ zzoz o7(zzos zzosVar, zzoz zzozVar) {
        zzosVar.f9695n = null;
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final View K1() {
        return this.f9693l;
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final boolean X2(IObjectWrapper iObjectWrapper) {
        if (this.f9695n == null) {
            zzane.a("Attempt to call renderVideoInMediaView before ad initialized.");
            return false;
        }
        if (this.f9693l == null) {
            return false;
        }
        jh jhVar = new jh(this);
        this.f9695n.N0((FrameLayout) ObjectWrapper.T(iObjectWrapper), jhVar);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final zzoj d4() {
        return this.f9688g;
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final void d5(String str) {
        synchronized (this.f9694m) {
            zzoz zzozVar = this.f9695n;
            if (zzozVar == null) {
                zzane.a("#001 Attempt to perform click before app native ad initialized.");
            } else {
                zzozVar.J0(null, str, null, null, null);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final void destroy() {
        zzakk.f8052h.post(new kh(this));
        this.f9692k = null;
        this.f9693l = null;
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final void e() {
        synchronized (this.f9694m) {
            zzoz zzozVar = this.f9695n;
            if (zzozVar == null) {
                zzane.a("#002 Attempt to record impression before native ad initialized.");
            } else {
                zzozVar.I0(null, null);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final IObjectWrapper g5() {
        return ObjectWrapper.Z(this.f9695n.getContext().getApplicationContext());
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final zzpw g7(String str) {
        return this.f9690i.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final zzlo getVideoController() {
        return this.f9692k;
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final void h7(zzoz zzozVar) {
        synchronized (this.f9694m) {
            this.f9695n = zzozVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final IObjectWrapper r() {
        return ObjectWrapper.Z(this.f9695n);
    }

    @Override // com.google.android.gms.internal.ads.zzpb
    public final String u3() {
        return "3";
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final List<String> u4() {
        String[] strArr = new String[this.f9690i.size() + this.f9691j.size()];
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < this.f9690i.size()) {
            strArr[i10] = this.f9690i.i(i9);
            i9++;
            i10++;
        }
        while (i8 < this.f9691j.size()) {
            strArr[i10] = this.f9691j.i(i8);
            i8++;
            i10++;
        }
        return Arrays.asList(strArr);
    }

    @Override // com.google.android.gms.internal.ads.zzqs
    public final String w6(String str) {
        return this.f9691j.get(str);
    }

    @Override // com.google.android.gms.internal.ads.zzqs, com.google.android.gms.internal.ads.zzpb
    public final String y() {
        return this.f9689h;
    }
}
