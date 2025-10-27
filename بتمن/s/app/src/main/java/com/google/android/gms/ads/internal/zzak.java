package com.google.android.gms.ads.internal;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzang;
import com.google.android.gms.internal.ads.zzjn;
import com.google.android.gms.internal.ads.zzkh;
import com.google.android.gms.internal.ads.zzkk;
import com.google.android.gms.internal.ads.zzko;
import com.google.android.gms.internal.ads.zzlg;
import com.google.android.gms.internal.ads.zzpl;
import com.google.android.gms.internal.ads.zzqw;
import com.google.android.gms.internal.ads.zzqz;
import com.google.android.gms.internal.ads.zzrc;
import com.google.android.gms.internal.ads.zzrf;
import com.google.android.gms.internal.ads.zzri;
import com.google.android.gms.internal.ads.zzrl;
import com.google.android.gms.internal.ads.zzxn;

@zzadh
/* loaded from: classes.dex */
public final class zzak extends zzko {

    /* renamed from: g, reason: collision with root package name */
    private zzkh f5227g;

    /* renamed from: h, reason: collision with root package name */
    private zzqw f5228h;

    /* renamed from: i, reason: collision with root package name */
    private zzrl f5229i;

    /* renamed from: j, reason: collision with root package name */
    private zzqz f5230j;

    /* renamed from: m, reason: collision with root package name */
    private zzri f5233m;

    /* renamed from: n, reason: collision with root package name */
    private zzjn f5234n;

    /* renamed from: o, reason: collision with root package name */
    private PublisherAdViewOptions f5235o;

    /* renamed from: p, reason: collision with root package name */
    private zzpl f5236p;

    /* renamed from: q, reason: collision with root package name */
    private zzlg f5237q;

    /* renamed from: r, reason: collision with root package name */
    private final Context f5238r;

    /* renamed from: s, reason: collision with root package name */
    private final zzxn f5239s;

    /* renamed from: t, reason: collision with root package name */
    private final String f5240t;

    /* renamed from: u, reason: collision with root package name */
    private final zzang f5241u;

    /* renamed from: v, reason: collision with root package name */
    private final zzw f5242v;

    /* renamed from: l, reason: collision with root package name */
    private m.g<String, zzrf> f5232l = new m.g<>();

    /* renamed from: k, reason: collision with root package name */
    private m.g<String, zzrc> f5231k = new m.g<>();

    public zzak(Context context, String str, zzxn zzxnVar, zzang zzangVar, zzw zzwVar) {
        this.f5238r = context;
        this.f5240t = str;
        this.f5239s = zzxnVar;
        this.f5241u = zzangVar;
        this.f5242v = zzwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void B4(zzlg zzlgVar) {
        this.f5237q = zzlgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final zzkk C1() {
        return new zzah(this.f5238r, this.f5240t, this.f5239s, this.f5241u, this.f5227g, this.f5228h, this.f5229i, this.f5230j, this.f5232l, this.f5231k, this.f5236p, this.f5237q, this.f5242v, this.f5233m, this.f5234n, this.f5235o);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void C3(String str, zzrf zzrfVar, zzrc zzrcVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Custom template ID for native custom template ad is empty. Please provide a valid template id.");
        }
        this.f5232l.put(str, zzrfVar);
        this.f5231k.put(str, zzrcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void C5(zzqw zzqwVar) {
        this.f5228h = zzqwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void F2(PublisherAdViewOptions publisherAdViewOptions) {
        this.f5235o = publisherAdViewOptions;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void F6(zzri zzriVar, zzjn zzjnVar) {
        this.f5233m = zzriVar;
        this.f5234n = zzjnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void e1(zzkh zzkhVar) {
        this.f5227g = zzkhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void e5(zzpl zzplVar) {
        this.f5236p = zzplVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void q6(zzqz zzqzVar) {
        this.f5230j = zzqzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzkn
    public final void s6(zzrl zzrlVar) {
        this.f5229i = zzrlVar;
    }
}
