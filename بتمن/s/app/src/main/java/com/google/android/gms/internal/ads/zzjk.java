package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzjk {

    /* renamed from: a, reason: collision with root package name */
    private long f9297a;

    /* renamed from: b, reason: collision with root package name */
    private Bundle f9298b;

    /* renamed from: c, reason: collision with root package name */
    private int f9299c;

    /* renamed from: d, reason: collision with root package name */
    private List<String> f9300d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9301e;

    /* renamed from: f, reason: collision with root package name */
    private int f9302f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9303g;

    /* renamed from: h, reason: collision with root package name */
    private String f9304h;

    /* renamed from: i, reason: collision with root package name */
    private zzmq f9305i;

    /* renamed from: j, reason: collision with root package name */
    private Location f9306j;

    /* renamed from: k, reason: collision with root package name */
    private String f9307k;

    /* renamed from: l, reason: collision with root package name */
    private Bundle f9308l;

    /* renamed from: m, reason: collision with root package name */
    private Bundle f9309m;

    /* renamed from: n, reason: collision with root package name */
    private List<String> f9310n;

    /* renamed from: o, reason: collision with root package name */
    private String f9311o;

    /* renamed from: p, reason: collision with root package name */
    private String f9312p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9313q;

    public zzjk() {
        this.f9297a = -1L;
        this.f9298b = new Bundle();
        this.f9299c = -1;
        this.f9300d = new ArrayList();
        this.f9301e = false;
        this.f9302f = -1;
        this.f9303g = false;
        this.f9304h = null;
        this.f9305i = null;
        this.f9306j = null;
        this.f9307k = null;
        this.f9308l = new Bundle();
        this.f9309m = new Bundle();
        this.f9310n = new ArrayList();
        this.f9311o = null;
        this.f9312p = null;
        this.f9313q = false;
    }

    public zzjk(zzjj zzjjVar) {
        this.f9297a = zzjjVar.f9280h;
        this.f9298b = zzjjVar.f9281i;
        this.f9299c = zzjjVar.f9282j;
        this.f9300d = zzjjVar.f9283k;
        this.f9301e = zzjjVar.f9284l;
        this.f9302f = zzjjVar.f9285m;
        this.f9303g = zzjjVar.f9286n;
        this.f9304h = zzjjVar.f9287o;
        this.f9305i = zzjjVar.f9288p;
        this.f9306j = zzjjVar.f9289q;
        this.f9307k = zzjjVar.f9290r;
        this.f9308l = zzjjVar.f9291s;
        this.f9309m = zzjjVar.f9292t;
        this.f9310n = zzjjVar.f9293u;
        this.f9311o = zzjjVar.f9294v;
        this.f9312p = zzjjVar.f9295w;
    }

    public final zzjk a(Location location) {
        this.f9306j = null;
        return this;
    }

    public final zzjj b() {
        return new zzjj(7, this.f9297a, this.f9298b, this.f9299c, this.f9300d, this.f9301e, this.f9302f, this.f9303g, this.f9304h, this.f9305i, this.f9306j, this.f9307k, this.f9308l, this.f9309m, this.f9310n, this.f9311o, this.f9312p, false);
    }
}
