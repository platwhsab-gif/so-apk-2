package com.google.android.gms.internal.ads;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzoj extends zzpt {

    /* renamed from: p, reason: collision with root package name */
    private static final int f9634p;

    /* renamed from: q, reason: collision with root package name */
    private static final int f9635q;

    /* renamed from: r, reason: collision with root package name */
    private static final int f9636r;

    /* renamed from: s, reason: collision with root package name */
    private static final int f9637s;

    /* renamed from: g, reason: collision with root package name */
    private final String f9638g;

    /* renamed from: h, reason: collision with root package name */
    private final List<zzon> f9639h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private final List<zzpw> f9640i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private final int f9641j;

    /* renamed from: k, reason: collision with root package name */
    private final int f9642k;

    /* renamed from: l, reason: collision with root package name */
    private final int f9643l;

    /* renamed from: m, reason: collision with root package name */
    private final int f9644m;

    /* renamed from: n, reason: collision with root package name */
    private final int f9645n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f9646o;

    static {
        int iRgb = Color.rgb(12, 174, 206);
        f9634p = iRgb;
        int iRgb2 = Color.rgb(204, 204, 204);
        f9635q = iRgb2;
        f9636r = iRgb2;
        f9637s = iRgb;
    }

    public zzoj(String str, List<zzon> list, Integer num, Integer num2, Integer num3, int i8, int i9, boolean z8) {
        this.f9638g = str;
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                zzon zzonVar = list.get(i10);
                this.f9639h.add(zzonVar);
                this.f9640i.add(zzonVar);
            }
        }
        this.f9641j = num != null ? num.intValue() : f9636r;
        this.f9642k = num2 != null ? num2.intValue() : f9637s;
        this.f9643l = num3 != null ? num3.intValue() : 12;
        this.f9644m = i8;
        this.f9645n = i9;
        this.f9646o = z8;
    }

    @Override // com.google.android.gms.internal.ads.zzps
    public final List<zzpw> F1() {
        return this.f9640i;
    }

    @Override // com.google.android.gms.internal.ads.zzps
    public final String H1() {
        return this.f9638g;
    }

    public final int m7() {
        return this.f9641j;
    }

    public final int n7() {
        return this.f9642k;
    }

    public final int o7() {
        return this.f9643l;
    }

    public final List<zzon> p7() {
        return this.f9639h;
    }

    public final int q7() {
        return this.f9644m;
    }

    public final int r7() {
        return this.f9645n;
    }

    public final boolean s7() {
        return this.f9646o;
    }
}
